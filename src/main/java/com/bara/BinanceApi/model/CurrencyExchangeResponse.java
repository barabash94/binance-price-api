package com.bara.BinanceApi.model;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class CurrencyExchangeResponse {
    private String symbol1;
    private BigDecimal price1;
    private String symbol2;
    private BigDecimal price2;

    public CurrencyExchangeResponse(String symbol1, BigDecimal price1) {
        this.symbol1 = symbol1;
        this.price1 = price1;
    }

    public CurrencyExchangeResponse(String symbol1, BigDecimal price1, String symbol2, BigDecimal price2) {
        this.symbol1 = symbol1;
        this.price1 = price1;
        this.symbol2 = symbol2;
        this.price2 = price2;
    }

    public CurrencyExchangeResponse() {
    }
}
