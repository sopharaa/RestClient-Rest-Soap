package com.example.book.dto.book;

import com.example.book.constant.Currency;
import lombok.Data;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@Data
public class BookResponseDto {
    private Long id;
    private String name;
    private String description;
    private Currency currency;
    private BigDecimal price;
    private BigDecimal minFee;
    private BigDecimal leadFee;
    private Boolean isOpen;
    private Boolean isPublic;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
