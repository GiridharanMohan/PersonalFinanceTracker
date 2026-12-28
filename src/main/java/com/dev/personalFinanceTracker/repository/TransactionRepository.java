package com.dev.personalFinanceTracker.repository;

import com.dev.personalFinanceTracker.model.Transaction;
import com.dev.personalFinanceTracker.model.dto.TransactionResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Page<Transaction> findAllTransactionsByAccountId(Long accountId, Pageable pageable);

    @Query(value =
            "SELECT t.transaction_id, t.account, " +
                    "t.transaction_name, t.transaction_type as transactionType, " +
                    "t.category as transactionCategory, t.amount, t.timestamp " +
            "FROM transactions t " +
            "WHERE t.account = :accountId", nativeQuery = true)
    List<TransactionResponseDto> findAllTransactionsByAccountId(Long accountId);

    void deleteAllByAccountId(Long accountId);

    @Query(value = "SELECT * FROM transactions t " +
            "WHERE t.account = :accountId " +
            "AND t.timestamp LIKE :yearMonth%", nativeQuery = true)
    List<Transaction> findAllTransactionsByAccountIdAndYearMonth(Long accountId, String yearMonth);

    @Query(value = "SELECT t.account FROM transactions t " +
            "WHERE t.transaction_id = :id", nativeQuery = true)
    Optional<Long> findAccountIdByTransactionId(@Param(value = "id") long id);

    @Query(value = "SELECT * FROM transactions t " +
            "WHERE t.account = :accountId AND " +
            "t.timestamp >= :startDate " +
            "AND t.timestamp <= :endDate", nativeQuery = true)
    Page<Transaction> getUserTransactionsByMonthAndYear(Long accountId, LocalDate startDate, LocalDate endDate, Pageable pageable);
}
