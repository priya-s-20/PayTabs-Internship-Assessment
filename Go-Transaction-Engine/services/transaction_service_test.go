package services

import (
	"testing"

	"paytabs-go-engine/models"
	"paytabs-go-engine/storage"
)

func setupTestCard(balance float64, status string) {
	storage.Mu.Lock()
	defer storage.Mu.Unlock()

	storage.Cards = make(map[string]*models.Card)
	storage.Transactions = make([]models.Transaction, 0)

	storage.Cards["4111111111111111"] = &models.Card{
		CardNumber: "4111111111111111",
		CardHolder: "Test User",
		PinHash:    HashPin("1234"),
		Balance:    balance,
		Status:     status,
	}
}

func TestSuccessfulTopUp(t *testing.T) {
	setupTestCard(1000, "ACTIVE")

	transaction, err := ProcessTransaction(
		"4111111111111111", "1234", "TOPUP", 500,
	)

	if err != nil {
		t.Fatal("Expected successful top-up, got:", err)
	}

	if transaction.Status != "SUCCESS" {
		t.Fatal("Expected SUCCESS status")
	}

	storage.Mu.RLock()
	balance := storage.Cards["4111111111111111"].Balance
	storage.Mu.RUnlock()

	if balance != 1500 {
		t.Fatalf("Expected balance 1500, got %v", balance)
	}
}

func TestSuccessfulWithdrawal(t *testing.T) {
	setupTestCard(1000, "ACTIVE")

	_, err := ProcessTransaction(
		"4111111111111111", "1234", "WITHDRAW", 300,
	)

	if err != nil {
		t.Fatal("Expected successful withdrawal, got:", err)
	}

	storage.Mu.RLock()
	balance := storage.Cards["4111111111111111"].Balance
	storage.Mu.RUnlock()

	if balance != 700 {
		t.Fatalf("Expected balance 700, got %v", balance)
	}
}

func TestInvalidPIN(t *testing.T) {
	setupTestCard(1000, "ACTIVE")

	transaction, err := ProcessTransaction(
		"4111111111111111", "9999", "TOPUP", 100,
	)

	if err == nil || transaction.Status != "FAILED" {
		t.Fatal("Expected transaction to fail for invalid PIN")
	}
}

func TestBlockedCard(t *testing.T) {
	setupTestCard(1000, "BLOCKED")

	transaction, err := ProcessTransaction(
		"4111111111111111", "1234", "TOPUP", 100,
	)

	if err == nil || transaction.Status != "FAILED" {
		t.Fatal("Expected blocked card transaction to fail")
	}
}

func TestInsufficientBalance(t *testing.T) {
	setupTestCard(100, "ACTIVE")

	transaction, err := ProcessTransaction(
		"4111111111111111", "1234", "WITHDRAW", 500,
	)

	if err == nil || transaction.Status != "FAILED" {
		t.Fatal("Expected insufficient balance transaction to fail")
	}
}

func TestInvalidAmount(t *testing.T) {
	setupTestCard(1000, "ACTIVE")

	transaction, err := ProcessTransaction(
		"4111111111111111", "1234", "TOPUP", 0,
	)

	if err == nil || transaction.Status != "FAILED" {
		t.Fatal("Expected zero amount transaction to fail")
	}
}

func TestInvalidTransactionType(t *testing.T) {
	setupTestCard(1000, "ACTIVE")

	transaction, err := ProcessTransaction(
		"4111111111111111", "1234", "TRANSFER", 100,
	)

	if err == nil || transaction.Status != "FAILED" {
		t.Fatal("Expected invalid transaction type to fail")
	}
}

func TestInvalidCard(t *testing.T) {
	setupTestCard(1000, "ACTIVE")

	transaction, err := ProcessTransaction(
		"4999999999999999", "1234", "TOPUP", 100,
	)

	if err == nil || transaction.Status != "FAILED" {
		t.Fatal("Expected invalid card transaction to fail")
	}
}
