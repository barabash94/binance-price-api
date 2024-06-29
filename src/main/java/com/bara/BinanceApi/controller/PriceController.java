package com.bara.BinanceApi.controller;


import com.bara.BinanceApi.model.CurrencyExchangeResponse;
import com.bara.BinanceApi.service.PriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api")
public class PriceController {


    private final PriceService priceService;

    @Autowired
    public PriceController(PriceService priceService) {
        this.priceService = priceService;
    }



    @GetMapping("/price/{symbol}")
    public CurrencyExchangeResponse getLatestPrice(@PathVariable String symbol) {
        BigDecimal price = priceService.getPriceFromCache(symbol);
        if (price != null) {
            return new CurrencyExchangeResponse(symbol, price);
        } else {
            return new CurrencyExchangeResponse(symbol, BigDecimal.ZERO);
        }
    }


    @GetMapping("/price/pair/{symbol1}/{symbol2}")
    public CurrencyExchangeResponse getCurrencyPriceForPair(@PathVariable String symbol1, @PathVariable String symbol2) {
        return priceService.getCurrencyPairPrice(symbol1, symbol2);
    }
}

