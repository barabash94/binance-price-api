package com.bara.BinanceApi.service;

import com.bara.BinanceApi.model.CurrencyExchangeResponse;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class PriceService {


    private final Map<String, BigDecimal> latestPrices = new HashMap<>();

    public PriceService() {
    }

    @CachePut(value = "prices", key = "#symbol")
    public void updateCachePrice(BigDecimal price, String symbol) {
        latestPrices.put(symbol, price);
    }

    public Map<String, BigDecimal> getAllLatestPricesFromCache() {
        return latestPrices;
    }

    public BigDecimal getPriceFromCache(String symbol) {
        return latestPrices.entrySet().stream()
                .filter(entry -> entry.getKey().equals(symbol))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse(null);
    }

//
//    public BigDecimal getPriceFromCache(String symbol) {
//        for (Map.Entry<String, BigDecimal> entry : latestPrices.entrySet()) {
//            if (entry.getKey().equals(symbol)) {
//                return entry.getValue();
//            }
//        }
//        return null;
//    }


}
