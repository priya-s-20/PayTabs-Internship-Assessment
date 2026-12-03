package paytabs_banking_system.repository;

import paytabs_banking_system.model.Card;
import paytabs_banking_system.security.PinHasher;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class CardRepository {

    private final Map<String, Card> cards = new ConcurrentHashMap<>();

    public CardRepository() {

        cards.put("4111111111111111",
                new Card(
                        "4111111111111111",
                        "Priya",
                        PinHasher.hashPin("1234"),
                        10000.00,
                        "ACTIVE"
                ));

        cards.put("4222222222222222",
                new Card(
                        "4222222222222222",
                        "Arun",
                        PinHasher.hashPin("5678"),
                        5000.00,
                        "ACTIVE"
                ));
    }

    public Card findByCardNumber(String cardNumber) {
        return cards.get(cardNumber);
    }

    public Map<String, Card> findAll() {
        return new ConcurrentHashMap<>(cards);
   }

    public Card findCardForUsername(String username) {

        if ("customer".equals(username)) {
            return findByCardNumber("4111111111111111");
        }

        if ("customer2".equals(username)) {
            return findByCardNumber("4222222222222222");
        }

        return null;
    }
}
