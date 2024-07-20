package com.bara.BinanceApi.model;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class CurrencyExchangeResponse {
    private String symbol;
    private BigDecimal price;
    private String source;


    public CurrencyExchangeResponse(String symbol, BigDecimal price) {
        this.symbol = symbol;
        this.price = price;

    }



    public CurrencyExchangeResponse() {
    }
}
