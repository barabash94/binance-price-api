package com.bara.BinanceApi.service;

import com.bara.BinanceApi.model.PriceEntity;
import com.bara.BinanceApi.repository.PriceRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Service
public class PriceService {


    private final PriceRepository priceRepository;

    @Autowired
    public PriceService(PriceRepository priceRepository) {
        this.priceRepository = priceRepository;
    }

    @Transactional
    public void updatePrice(String price,String symbol) {
        PriceEntity priceEntity = new PriceEntity();
        priceEntity.setValue(price);
        priceEntity.setSymbol(symbol);
        priceEntity.setCreatedAt(LocalDateTime.now());
        priceRepository.save(priceEntity);
    }

    public Object getLatestPrice() {
        PriceEntity latestPrice = priceRepository.findTopByOrderByCreatedAtDesc();
        return latestPrice != null ? latestPrice.getValue() : BigDecimal.ZERO;
    }
}

