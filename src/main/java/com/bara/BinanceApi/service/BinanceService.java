//package com.bara.BinanceApi.service;
//
//import com.bara.BinanceApi.model.ResponseModel;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.cache.annotation.Cacheable;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//
//@Service
//public class BinanceService {
//
//    private final RestTemplate restTemplate;
//    private final String binanceApiUrl;
//
//
//    public BinanceService(RestTemplate restTemplate, @Value("${binance.api.url}") String binanceApiUrl) {
//        this.restTemplate = restTemplate;
//        this.binanceApiUrl = binanceApiUrl;
//    }
//
//
//
//    @Cacheable(value = "prices", key = "#symbol")
//    public ResponseModel getCurrentPrice(String symbol) {
//
//            String binanceSymbol = symbol.toUpperCase() + "USDT";
//            String url = binanceApiUrl + "/api/v3/ticker/price?symbol=" + binanceSymbol;
//            ResponseModel response = restTemplate.getForObject(url, ResponseModel.class);
//            assert response != null;
//            return response;
//
//    }
//
//}





