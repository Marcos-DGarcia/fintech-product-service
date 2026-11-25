package com.marcos.fintech_productservice.infrastructure.persistence;
import com.marcos.fintech_productservice.domain.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface TransactionJpaRepository extends JpaRepository<Transaction, Long> {
    @Query("select t from Transaction t where t.originAccount.id = :accountId or t.destinationAccount.id = :accountId")
    List<Transaction> findByAccountId(@Param("accountId") Long accountId);
}
