package com.bara.BinanceApi.jobs;


import com.bara.BinanceApi.repository.PriceRepository;
import com.bara.BinanceApi.service.PriceService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.mockito.Mockito.*;


class MarketDataUpdaterTest {

    private final PriceService priceServiceMock = mock(PriceService.class);

    private final PriceRepository priceRepositoryMock = mock(PriceRepository.class);

    private final MarketDataUpdater marketDataUpdater = new MarketDataUpdater(priceRepositoryMock, priceServiceMock);


    @Test
    void should_save_price_data() {
        // Given
        Map<String, BigDecimal> latestCachePrices = new HashMap<>();
        latestCachePrices.put("BTCUSDT", new BigDecimal("60000.00"));

        when(priceServiceMock.getAllLatestPricesFromCache()).thenReturn(latestCachePrices);

        // When
        marketDataUpdater.savePriceData();

        // Then
        verify(priceServiceMock, times(1)).getAllLatestPricesFromCache();
        verify(priceRepositoryMock, times(1)).saveAll(anyList());
    }
}


