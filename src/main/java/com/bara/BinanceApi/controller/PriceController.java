package com.bara.BinanceApi.controller;


import com.bara.BinanceApi.service.PriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
    @RequestMapping("/api")
    public class PriceController {

        private final PriceService priceService;

        @Autowired
        public PriceController(PriceService priceService) {
            this.priceService = priceService;
        }

        @GetMapping("/price")
        public Object getLatestPrice() {
            return priceService.getLatestPrice();
        }
    }

