package services

import (
	"crypto/sha256"
	"encoding/hex"

	"paytabs-go-engine/models"
	"paytabs-go-engine/storage"
)

// HashPin converts a PIN into a SHA-256 hash.
func HashPin(pin string) string {
	hash := sha256.Sum256([]byte(pin))
	return hex.EncodeToString(hash[:])
}

// AddCard stores a new card.
func AddCard(card models.Card) {
	storage.Mu.Lock()
	defer storage.Mu.Unlock()

	storage.Cards[card.CardNumber] = &card
}

// ValidateCard checks card existence, status and PIN.
func ValidateCard(cardNumber, pin string) bool {
	storage.Mu.RLock()
	defer storage.Mu.RUnlock()

	card, exists := storage.Cards[cardNumber]

	if !exists {
		return false
	}

	if card.Status != "ACTIVE" {
		return false
	}

	return card.PinHash == HashPin(pin)
}
