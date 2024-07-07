package com.bara.BinanceApi.service;

import com.bara.BinanceApi.model.CurrencyExchangeResponse;
import com.bara.BinanceApi.model.PriceEntity;
import com.bara.BinanceApi.repository.PriceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PriceServiceTest {

    @InjectMocks
    private PriceService priceService;


    @Test
    void should_update_price_in_cache() {
        // Given
        String symbol = "BTCUSDT";
        BigDecimal price = new BigDecimal("30000.00");

        // When
        priceService.updateCachePrice(price, symbol);

        // Then
        assertEquals(price, priceService.getPriceFromCache(symbol));
    }

    @Test
    void should_get_all_latest_prices_from_cache() {
        // Given
        String symbol1 = "BTCUSDT";
        BigDecimal price1 = new BigDecimal("30000.00");
        String symbol2 = "ETHUSDT";
        BigDecimal price2 = new BigDecimal("2000.00");

        // When
        priceService.updateCachePrice(price1, symbol1);
        priceService.updateCachePrice(price2, symbol2);
        Map<String, BigDecimal> allPrices = priceService.getAllLatestPricesFromCache();

        // Then
        assertEquals(2, allPrices.size());
        assertEquals(price1, allPrices.get(symbol1));
        assertEquals(price2, allPrices.get(symbol2));
    }

    @Test
    void should_get_price_from_cache_base_on_symbol() {
        // Given
        String symbol = "BTCUSDT";
        BigDecimal price = new BigDecimal("30000.00");
        priceService.updateCachePrice(price, symbol);

        // When
        BigDecimal retrievedPrice = priceService.getPriceFromCache(symbol);

        // Then
        assertNotNull(retrievedPrice);
        assertEquals(price, retrievedPrice);
    }


}




