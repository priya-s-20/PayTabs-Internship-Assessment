package paytabs_banking_system.service;

import org.springframework.stereotype.Service;

@Service
public class TransactionRouter {

    public boolean isSupportedCard(String cardNumber) {

        if (cardNumber == null || cardNumber.isEmpty()) {
            return false;
        }

        return cardNumber.startsWith("4");
    }

    public String getRoutingMessage(String cardNumber) {

        if (!isSupportedCard(cardNumber)) {
            return "Card range not supported";
        }

        return "Card range supported";
    }
}