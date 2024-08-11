package com.bara.BinanceApi.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "prices")
public class PriceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column
    private String symbol;

    @Column
    private BigDecimal price;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column
    private String source;

    public PriceEntity() {
    }

    public PriceEntity(String symbol, BigDecimal price) {
        this.symbol = symbol;
        this.price = price;
        this.createdAt = LocalDateTime.now();
        this.source = "BINANCE";
    }
}


