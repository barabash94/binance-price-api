package com.bara.BinanceApi.controller;

import com.bara.BinanceApi.model.CurrencyExchangeResponse;
import com.bara.BinanceApi.service.PriceService;
import com.github.tomakehurst.wiremock.client.WireMock;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.internal.matchers.Null;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.springframework.http.*;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;


@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PriceControllerIntegrationTest {
    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private PriceService priceService;


    @Test
    void should_get_latest_price() {

            // Given

            priceService.updateCachePrice(new BigDecimal("60000.00"), "BTCUSDT");

            // When
            ResponseEntity<CurrencyExchangeResponse> response = restTemplate.getForEntity(
                    "http://localhost:" + port + "/api/price/BTCUSDT",
                    CurrencyExchangeResponse.class);

            // Then
            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
            assertThat(response.getBody()).isNotNull();
            assertThat(response.getBody().getSymbol1()).isEqualTo("BTCUSDT");
            assertThat(response.getBody().getPrice1()).isEqualByComparingTo(new BigDecimal("60000.00"));
        }

        @Test
        void should_get_null_when_no_price(){

        //Given
            priceService.updateCachePrice(null, "BTCUSDT");

            // When
            ResponseEntity<CurrencyExchangeResponse> response = restTemplate.getForEntity(
                    "http://localhost:" + port + "/api/price/BTCUSDT",
                    CurrencyExchangeResponse.class);

            // Then
            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
            assertThat(response.getBody()).isNull();
        }
    }









