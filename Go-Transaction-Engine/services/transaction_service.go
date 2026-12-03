package services

import (
	"fmt"
	"math"
	"strings"
	"time"

	"paytabs-go-engine/models"
	"paytabs-go-engine/storage"
)

// ProcessTransaction validates and processes a banking transaction.
func ProcessTransaction(
	cardNumber string,
	pin string,
	transactionType string,
	amount float64,
) (models.Transaction, error) {

	storage.Mu.Lock()
	defer storage.Mu.Unlock()

	transactionType = strings.ToUpper(transactionType)

	transaction := models.Transaction{
		TransactionID: fmt.Sprintf("TXN-%d", time.Now().UnixNano()),
		CardNumber:    cardNumber,
		Type:          transactionType,
		Amount:        amount,
		Timestamp:     time.Now(),
	}

	card, exists := storage.Cards[cardNumber]

	if !exists {
		return saveFailedTransaction(transaction, "05", "Invalid card")
	}

	if card.Status != "ACTIVE" {
		return saveFailedTransaction(transaction, "05", "Card is blocked")
	}

	if card.PinHash != HashPin(pin) {
		return saveFailedTransaction(transaction, "06", "Invalid PIN")
	}

	if amount <= 0 || math.IsNaN(amount) || math.IsInf(amount, 0) {
		return saveFailedTransaction(transaction, "05", "Invalid amount")
	}

	switch transactionType {

	case "WITHDRAW":
		if card.Balance < amount {
			return saveFailedTransaction(
				transaction, "99", "Insufficient balance",
			)
		}
		card.Balance -= amount

	case "TOPUP":
		card.Balance += amount

	default:
		return saveFailedTransaction(
			transaction, "05", "Invalid transaction type",
		)
	}

	transaction.Status = "SUCCESS"
	storage.Transactions = append(storage.Transactions, transaction)

	return transaction, nil
}

// saveFailedTransaction records unsuccessful transactions.
func saveFailedTransaction(
	transaction models.Transaction,
	code string,
	message string,
) (models.Transaction, error) {

	transaction.Status = "FAILED"
	storage.Transactions = append(storage.Transactions, transaction)

	return transaction, fmt.Errorf("%s: %s", code, message)
}
