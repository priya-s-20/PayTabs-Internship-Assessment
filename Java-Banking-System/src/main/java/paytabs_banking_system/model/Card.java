package paytabs_banking_system.model;

public class Card {

    private String cardNumber;
    private String cardHolder;
    private String pinHash;
    private double balance;
    private String status;

    public Card(String cardNumber, String cardHolder,
                String pinHash, double balance, String status) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.pinHash = pinHash;
        this.balance = balance;
        this.status = status;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardHolder() {
        return cardHolder;
    }

    public String getPinHash() {
        return pinHash;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getStatus() {
        return status;
    }
}
