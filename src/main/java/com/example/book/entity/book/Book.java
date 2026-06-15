package com.example.book.entity.book;

import com.example.book.constant.Currency;
import com.example.book.entity.audit.AuditBaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "books")
public class Book extends AuditBaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "currency", nullable = false)
    @Enumerated(EnumType.STRING)
    private Currency currency=Currency.USD;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "min_fee", nullable = false)
    private BigDecimal minFee;

    @Column(name = "lead_fee")
    private BigDecimal leadFee;

    @Column(name = "is_open")
    private Boolean isOpen = Boolean.FALSE;

    @Column(name = "is_public")
    private Boolean isPublic= Boolean.TRUE;
}
