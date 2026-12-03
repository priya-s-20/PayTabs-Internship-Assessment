package paytabs_banking_system.service;

import paytabs_banking_system.model.Card;
import paytabs_banking_system.repository.CardRepository;
import paytabs_banking_system.security.PinHasher;
import org.springframework.stereotype.Service;

@Service
public class CardService {

    private final CardRepository cardRepository;

    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public Card getCard(String cardNumber) {
        return cardRepository.findByCardNumber(cardNumber);
    }

    public boolean validateCard(String cardNumber, String pin) {

        Card card = cardRepository.findByCardNumber(cardNumber);

        if (card == null) {
            return false;
        }

        if (!"ACTIVE".equals(card.getStatus())) {
            return false;
        }

        String enteredPinHash = PinHasher.hashPin(pin);

        return enteredPinHash.equals(card.getPinHash());
    }
}

