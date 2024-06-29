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

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PriceServiceTest {

    private PriceRepository priceRepository = mock(PriceRepository.class);

    @InjectMocks
    private PriceService priceService;


    @Test
    public void givenPriceExists_whenGetLatestPrice_thenReturnLatestPrice() {
        // given
        PriceEntity latestPrice = new PriceEntity();
        latestPrice.setValue(BigDecimal.valueOf(60000));
        latestPrice.setCreatedAt(LocalDateTime.now());
        latestPrice.setSymbol("BCTUSDT");

        given(priceRepository.findTopByOrderByCreatedAtDesc()).willReturn(latestPrice);

        // when
        BigDecimal result = priceService.getLatestPrice("BCTUSDT");

        // then
        assertThat(result).isEqualTo(BigDecimal.valueOf(60000));
    }


    @Test
    void givenPricesForSymbols_whenGetCurrencyPair_thenReturnCurrencyExchangeResponse() {
        // given
        PriceEntity priceEntity1 = new PriceEntity();
        priceEntity1.setSymbol("BTCUSDT");
        priceEntity1.setValue(new BigDecimal("30000"));

        PriceEntity priceEntity2 = new PriceEntity();
        priceEntity2.setSymbol("ETHUSDT");
        priceEntity2.setValue(new BigDecimal("2000"));

        given(priceRepository.findTopBySymbolOrderByCreatedAtDesc("BTCUSDT")).willReturn(priceEntity1);
        given(priceRepository.findTopBySymbolOrderByCreatedAtDesc("ETHUSDT")).willReturn(priceEntity2);

        // when
        CurrencyExchangeResponse response = priceService.getCurrencyPair("BTCUSDT", "ETHUSDT");

        // then
        assertThat(response.getSymbol1()).isEqualTo("BTCUSDT");
        assertThat(response.getPrice1()).isEqualTo(new BigDecimal("30000"));
        assertThat(response.getSymbol2()).isEqualTo("ETHUSDT");
        assertThat(response.getPrice2()).isEqualTo(new BigDecimal("2000"));
    }
}



