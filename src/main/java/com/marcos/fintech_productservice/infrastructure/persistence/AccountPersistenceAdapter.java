package com.marcos.fintech_productservice.infrastructure.persistence;
import com.marcos.fintech_productservice.domain.model.Account;
import com.marcos.fintech_productservice.domain.port.AccountRepositoryPort;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
@Component
public class AccountPersistenceAdapter implements AccountRepositoryPort {
    private final AccountJpaRepository repository;
    public AccountPersistenceAdapter(AccountJpaRepository repository) { this.repository = repository; }
    public Account save(Account account) { return repository.save(account); }
    public Optional<Account> findById(Long id) { return repository.findById(id); }
    public Optional<Account> findByAccountNumber(String number) { return repository.findByAccountNumber(number); }
    public List<Account> findByUserId(Long userId) { return repository.findByUserId(userId); }
    public List<Account> findAll() { return repository.findAll(); }
}
