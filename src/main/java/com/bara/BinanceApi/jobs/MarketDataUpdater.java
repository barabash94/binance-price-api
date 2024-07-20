package com.bara.BinanceApi.jobs;

import com.bara.BinanceApi.model.PriceEntity;
import com.bara.BinanceApi.repository.PriceRepository;
import com.bara.BinanceApi.service.PriceService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class MarketDataUpdater {

    private final PriceRepository priceRepository;
    private final PriceService priceService;

    public MarketDataUpdater(PriceRepository priceRepository, PriceService priceService) {
        this.priceRepository = priceRepository;
        this.priceService = priceService;
    }


    @Scheduled(fixedRate = 120000)
    @Transactional
    public void savePriceData() {
        Map<String, BigDecimal> latestCachePrices = priceService.getAllLatestPricesFromCache();

        List<PriceEntity> entitiesToSave = latestCachePrices.entrySet().stream()
                .map(entry -> {
                    String symbol = entry.getKey();
                    BigDecimal price = entry.getValue();
                    String source = "BINANCE";
                    PriceEntity priceEntity = new PriceEntity(symbol, price,source);
                    priceEntity.setCreatedAt(LocalDateTime.now());
                    return priceEntity;
                })
                .collect(Collectors.toList());

        priceRepository.saveAll(entitiesToSave);
    }
}








