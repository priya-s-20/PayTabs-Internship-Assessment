package paytabs_banking_system.repository;

import paytabs_banking_system.transaction.Transaction;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class TransactionRepository {

    private final List<Transaction> transactions =
            new CopyOnWriteArrayList<>();

    public void save(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(transactions);
    }

    public List<Transaction> findByCardNumber(String cardNumber) {
        return transactions.stream()
                .filter(t -> t.getCardNumber().equals(cardNumber))
                .toList();
    }
}

