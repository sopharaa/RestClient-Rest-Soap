package com.example.book.vo;

import com.example.book.constant.Currency;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.math.BigDecimal;
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@Data
public class BookRequestVo {
    @NotBlank(message = "Book name is required")
    private String name;
    private String description;
    @NotNull(message = "Currency must be existing")
    private Currency currency;
    @Positive(message = "price must be greater than 0")
    private BigDecimal price;

    @Positive(message = "minimum fees must be greater than 0")
    @NotNull(message = "minimum fees cannot be null" )
    private BigDecimal minFee;
    @Positive(message = "lead fees must be greater than 0")
    @NotNull(message = "fees cannot be null" )
    private BigDecimal leadFee;
}
