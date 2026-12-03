package paytabs_banking_system.controller;

import paytabs_banking_system.repository.TransactionRepository;
import paytabs_banking_system.repository.CardRepository;
import paytabs_banking_system.service.TransactionService;
import paytabs_banking_system.model.Card;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;
    private final CardRepository cardRepository;
    private final TransactionRepository transactionRepository;

    public TransactionController(
            TransactionService transactionService,
            CardRepository cardRepository,
            TransactionRepository transactionRepository) {

        this.transactionService = transactionService;
        this.cardRepository = cardRepository;
        this.transactionRepository = transactionRepository;
    }

    private boolean isAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));
    }

    private boolean ownsCard(
            String cardNumber,
            Authentication authentication) {

        Card assignedCard = cardRepository.findCardForUsername(
                authentication.getName());

        return assignedCard != null
                && assignedCard.getCardNumber().equals(cardNumber);
    }

    @PostMapping("/process")
    public ResponseEntity<String> processTransaction(
            @RequestParam String cardNumber,
            @RequestParam String pin,
            @RequestParam String type,
            @RequestParam double amount,
            Authentication authentication) {

        if (!isAdmin(authentication)
                && !ownsCard(cardNumber, authentication)) {

            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("You are not authorized to use this card.");
        }

        String result = transactionService.processTransaction(
                cardNumber, pin, type, amount);

        return ResponseEntity.ok(result);
    }

    @GetMapping("/balance/{cardNumber}")
    public ResponseEntity<String> getBalance(
            @PathVariable String cardNumber,
            Authentication authentication) {

        if (!isAdmin(authentication)
                && !ownsCard(cardNumber, authentication)) {

            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Access denied.");
        }

        Card card = cardRepository.findByCardNumber(cardNumber);

        if (card == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Invalid card.");
        }

        return ResponseEntity.ok(
                "Current balance: ₹" + card.getBalance());
    }

    @GetMapping("/history/{cardNumber}")
    public ResponseEntity<?> getTransactionHistory(
            @PathVariable String cardNumber,
            Authentication authentication) {

        if (!isAdmin(authentication)
                && !ownsCard(cardNumber, authentication)) {

            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Access denied.");
        }

        if (cardRepository.findByCardNumber(cardNumber) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Invalid card.");
        }

        return ResponseEntity.ok(
                transactionRepository.findByCardNumber(cardNumber));
    }

    @GetMapping("/admin/all")
    public Object getAllTransactions() {
        return transactionRepository.findAll();
    }
}
