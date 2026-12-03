package paytabs_banking_system.controller;

import paytabs_banking_system.service.CardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @PostMapping("/validate")
    public String validateCard(
            @RequestParam String cardNumber,
            @RequestParam String pin) {

        boolean valid = cardService.validateCard(cardNumber, pin);

        return valid
                ? "Card validation successful!"
                : "Invalid card or PIN.";
    }
}