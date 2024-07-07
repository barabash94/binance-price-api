package com.bara.BinanceApi.controller;


import com.bara.BinanceApi.model.CurrencyExchangeResponse;
import com.bara.BinanceApi.service.PriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<CurrencyExchangeResponse> getLatestPrice(@PathVariable String symbol) {
        BigDecimal price = priceService.getPriceFromCache(symbol);
        if (price != null) {
            return ResponseEntity.ok(new CurrencyExchangeResponse(symbol, price));
        } else {
            return ResponseEntity.ok(null);
        }
    }

}

