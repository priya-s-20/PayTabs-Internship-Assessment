package paytabs_banking_system.controller;

import paytabs_banking_system.service.TransactionService;
import paytabs_banking_system.repository.CardRepository;
import paytabs_banking_system.model.Card;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
public class TransactionRoutingController {

    private final TransactionService transactionService;
    private final CardRepository cardRepository;

    public TransactionRoutingController(
            TransactionService transactionService,
            CardRepository cardRepository) {
        this.transactionService = transactionService;
        this.cardRepository = cardRepository;
    }

    @PostMapping("/transaction")
    public ResponseEntity<String> routeTransaction(
            @RequestParam String cardNumber,
            @RequestParam String pin,
            @RequestParam String type,
            @RequestParam double amount,
            Authentication authentication) {

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        Card customerCard =
                cardRepository.findCardForUsername(authentication.getName());

        if (!isAdmin && (customerCard == null ||
                !customerCard.getCardNumber().equals(cardNumber))) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Access denied.");
        }

        if (!cardNumber.startsWith("4")) {
            return ResponseEntity.ok("Card range not supported");
        }

        return ResponseEntity.ok(
                transactionService.processTransaction(
                        cardNumber, pin, type, amount));
    }
}