package main

import (
	"fmt"
	"log"
	"net/http"

	"paytabs-go-engine/handlers"
	"paytabs-go-engine/models"
	"paytabs-go-engine/services"
)

func main() {

	// Add sample customer cards.
	services.AddCard(models.Card{
		CardNumber: "4111111111111111",
		CardHolder: "Priya",
		PinHash:    services.HashPin("1234"),
		Balance:    10000,
		Status:     "ACTIVE",
	})

	services.AddCard(models.Card{
		CardNumber: "4222222222222222",
		CardHolder: "Arun",
		PinHash:    services.HashPin("5678"),
		Balance:    5000,
		Status:     "ACTIVE",
	})

	services.AddCard(models.Card{
		CardNumber: "4333333333333333",
		CardHolder: "Test User",
		PinHash:    services.HashPin("9999"),
		Balance:    3000,
		Status:     "BLOCKED",
	})

	// Register API endpoints.
	mux := http.NewServeMux()
	handlers.RegisterRoutes(mux)

	fmt.Println("PayTabs Transaction Processing Engine")
	fmt.Println("Server running at http://localhost:8081")

	log.Fatal(http.ListenAndServe(":8081", mux))
}
