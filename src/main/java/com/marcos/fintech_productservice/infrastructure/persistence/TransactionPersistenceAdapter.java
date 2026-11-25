package com.marcos.fintech_productservice.infrastructure.persistence;
import com.marcos.fintech_productservice.domain.model.Transaction;
import com.marcos.fintech_productservice.domain.port.TransactionRepositoryPort;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
@Component
public class TransactionPersistenceAdapter implements TransactionRepositoryPort {
    private final TransactionJpaRepository repository;
    public TransactionPersistenceAdapter(TransactionJpaRepository repository) { this.repository = repository; }
    public Transaction save(Transaction transaction) { return repository.save(transaction); }
    public Optional<Transaction> findById(Long id) { return repository.findById(id); }
    public List<Transaction> findAll() { return repository.findAll(); }
    public List<Transaction> findByAccountId(Long id) { return repository.findByAccountId(id); }
}
