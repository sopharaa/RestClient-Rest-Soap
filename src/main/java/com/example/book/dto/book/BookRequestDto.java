package com.example.book.dto.book;

import com.example.book.constant.Currency;
import lombok.Data;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.math.BigDecimal;
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@Data
public class BookRequestDto {
    private String name;
    private String description;
    private Currency currency;
    private BigDecimal price;
    private BigDecimal minFee;
    private BigDecimal leadFee;
}
