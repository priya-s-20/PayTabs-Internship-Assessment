package storage

import (
	"sync"

	"paytabs-go-engine/models"
)

var (
	Cards        = make(map[string]*models.Card)
	Transactions = make([]models.Transaction, 0)
	Mu           sync.RWMutex
)
