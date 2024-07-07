package com.bara.BinanceApi.model;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class CurrencyExchangeResponse {
    private String symbol1;
    private BigDecimal price1;


    public CurrencyExchangeResponse(String symbol1, BigDecimal price1) {
        this.symbol1 = symbol1;
        this.price1 = price1;
    }



    public CurrencyExchangeResponse() {
    }
}
