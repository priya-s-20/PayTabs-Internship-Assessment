package paytabs_banking_system.service;

import paytabs_banking_system.model.Card;
import paytabs_banking_system.repository.CardRepository;
import paytabs_banking_system.repository.TransactionRepository;
import paytabs_banking_system.security.PinHasher;
import paytabs_banking_system.transaction.Transaction;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final CardRepository cardRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionRouter transactionRouter;

    public TransactionService(
            CardRepository cardRepository,
            TransactionRepository transactionRepository,
            TransactionRouter transactionRouter
        ) {

        this.cardRepository = cardRepository;
        this.transactionRepository = transactionRepository;
        this.transactionRouter = transactionRouter;
    }

    public String processTransaction(
            String cardNumber, String pin,
            String type, double amount) {

        Card card = cardRepository.findByCardNumber(cardNumber);

        if (!transactionRouter.isSupportedCard(cardNumber)) {
            return saveFailed(
                    cardNumber, type, amount,
            "Card range not supported");
        }
        if (card == null) {
            return saveFailed(cardNumber, type, amount, "Invalid card");
        }

        if (!"ACTIVE".equals(card.getStatus())) {
            return saveFailed(cardNumber, type, amount, "Card is blocked");
        }

        String enteredHash = PinHasher.hashPin(pin);

        if (!enteredHash.equals(card.getPinHash())) {
            return saveFailed(cardNumber, type, amount, "Invalid PIN");
        }

        if (amount <= 0 || !Double.isFinite(amount)) {
            return saveFailed(cardNumber, type, amount, "Invalid amount");
        }

        if ("WITHDRAW".equalsIgnoreCase(type)) {

            if (card.getBalance() < amount) {
                return saveFailed(
                        cardNumber, type, amount,
                        "Insufficient balance");
            }

            card.setBalance(card.getBalance() - amount);

        } else if ("TOPUP".equalsIgnoreCase(type)) {

            card.setBalance(card.getBalance() + amount);

        } else {
            return saveFailed(
                    cardNumber, type, amount,
                    "Invalid transaction type");
        }

        transactionRepository.save(
                new Transaction(cardNumber, type.toUpperCase(),
                        amount, "SUCCESS"));

        return "Transaction successful!";
    }

    private String saveFailed(
            String cardNumber, String type,
            double amount, String reason) {

        transactionRepository.save(
                new Transaction(cardNumber, type, amount,
                        "FAILED: " + reason));

        return reason;
    }
}

