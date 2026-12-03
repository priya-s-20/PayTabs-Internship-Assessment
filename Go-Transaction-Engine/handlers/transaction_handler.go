package handlers

import (
	"encoding/json"
	"net/http"

	"paytabs-go-engine/services"
	"paytabs-go-engine/storage"
)

type TransactionRequest struct {
	CardNumber string  `json:"cardNumber"`
	PIN        string  `json:"pin"`
	Type       string  `json:"type"`
	Amount     float64 `json:"amount"`
}

type APIResponse struct {
	Status       string `json:"status"`
	ResponseCode string `json:"responseCode"`
	Message      string `json:"message"`
	Data         any    `json:"data,omitempty"`
}

func RegisterRoutes(mux *http.ServeMux) {
	mux.HandleFunc("POST /api/transaction", processTransaction)
	mux.HandleFunc("GET /api/card/balance/{cardNumber}", getBalance)
	mux.HandleFunc("GET /api/card/transactions/{cardNumber}", getTransactions)
}

func processTransaction(w http.ResponseWriter, r *http.Request) {
	var request TransactionRequest

	w.Header().Set("Content-Type", "application/json")

	err := json.NewDecoder(r.Body).Decode(&request)
	if err != nil {
		http.Error(w, "Invalid JSON request", http.StatusBadRequest)
		return
	}

	transaction, err := services.ProcessTransaction(
		request.CardNumber,
		request.PIN,
		request.Type,
		request.Amount,
	)

	if err != nil {
		code := "05"
		if transaction.Status == "FAILED" {
			if err.Error()[:2] == "06" {
				code = "06"
			} else if err.Error()[:2] == "99" {
				code = "99"
			}
		}

		w.WriteHeader(http.StatusBadRequest)
		json.NewEncoder(w).Encode(APIResponse{
			Status:       "FAILED",
			ResponseCode: code,
			Message:      err.Error(),
			Data:         transaction,
		})
		return
	}

	json.NewEncoder(w).Encode(APIResponse{
		Status:       "SUCCESS",
		ResponseCode: "00",
		Message:      "Transaction processed successfully",
		Data:         transaction,
	})
}

func getBalance(w http.ResponseWriter, r *http.Request) {
	cardNumber := r.PathValue("cardNumber")

	storage.Mu.RLock()
	defer storage.Mu.RUnlock()

	card, exists := storage.Cards[cardNumber]

	w.Header().Set("Content-Type", "application/json")

	if !exists {
		w.WriteHeader(http.StatusNotFound)
		json.NewEncoder(w).Encode(APIResponse{
			Status:  "FAILED",
			Message: "Invalid card",
		})
		return
	}

	json.NewEncoder(w).Encode(map[string]any{
		"cardNumber": card.CardNumber,
		"balance":    card.Balance,
		"status":     card.Status,
	})
}

func getTransactions(w http.ResponseWriter, r *http.Request) {
	cardNumber := r.PathValue("cardNumber")

	storage.Mu.RLock()
	defer storage.Mu.RUnlock()

	_, exists := storage.Cards[cardNumber]

	w.Header().Set("Content-Type", "application/json")

	if !exists {
		w.WriteHeader(http.StatusNotFound)
		json.NewEncoder(w).Encode(APIResponse{
			Status:  "FAILED",
			Message: "Invalid card",
		})
		return
	}

	var history []any

	for _, transaction := range storage.Transactions {
		if transaction.CardNumber == cardNumber {
			history = append(history, transaction)
		}
	}

	json.NewEncoder(w).Encode(history)
}
