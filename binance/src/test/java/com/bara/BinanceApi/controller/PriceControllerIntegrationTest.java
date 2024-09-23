package com.bara.BinanceApi.controller;


import com.bara.BinanceApi.BinanceApiApplication;
import com.bara.BinanceApi.service.PriceService;
import com.bara.BinanceApi.model.CurrencyExchangeResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;


@SpringBootTest(classes = BinanceApiApplication.class,webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("local")
public class PriceControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private PriceService priceService;


    @Test
    void should_get_latest_price() {

        // Given

        priceService.updateCachePrice(new BigDecimal("60000.00"), "BTC-USD");

        // When
        ResponseEntity<CurrencyExchangeResponse> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/price/BTC-USD",
                CurrencyExchangeResponse.class);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getSymbol()).isEqualTo("BTC-USD");
        assertThat(response.getBody().getPrice()).isEqualByComparingTo(new BigDecimal("60000.00"));
    }

    @Test
    public void should_return_null() {
        // Given
        String symbol = "UNKNOWN-SYMBOL";

        //When
        String url = "http://localhost:" + port + "/api/price/" + symbol;
        ResponseEntity<CurrencyExchangeResponse> response = restTemplate.getForEntity(url, CurrencyExchangeResponse.class);

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertNull(response.getBody());
    }
}






