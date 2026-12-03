package paytabs_banking_system.transaction;

import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {

    private String transactionId;
    private String cardNumber;
    private String type;
    private double amount;
    private String status;
    private LocalDateTime timestamp;

    public Transaction(String cardNumber, String type,
                       double amount, String status) {

        this.transactionId = UUID.randomUUID().toString();
        this.cardNumber = cardNumber;
        this.type = type;
        this.amount = amount;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
