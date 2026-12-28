package com.dev.personalFinanceTracker.model.dto;

import com.dev.personalFinanceTracker.model.Category;
import com.dev.personalFinanceTracker.model.TransactionType;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class TransactionResponseDto {

    private Long id;
    private Long accountId;
    private String name;
    private TransactionType type;
    private Category category;
    private BigDecimal amount;
    private LocalDateTime timestamp;

    public TransactionResponseDto(Long id, Long accountId, String name, String type, String category, BigDecimal amount, LocalDateTime timestamp) {
        this.id = id;
        this.accountId = accountId;
        this.name = name;
        this.type = TransactionType.valueOf(type);
        this.category = Category.valueOf(category);
        this.amount = amount;
        this.timestamp = timestamp;
    }
}
