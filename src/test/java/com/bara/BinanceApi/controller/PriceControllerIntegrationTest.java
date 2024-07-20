package com.bara.BinanceApi.controller;

import com.bara.BinanceApi.model.CurrencyExchangeResponse;
import com.bara.BinanceApi.service.PriceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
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

            priceService.updateCachePrice(new BigDecimal("60000.00"), "BTCUSDT");

            // When
            ResponseEntity<CurrencyExchangeResponse> response = restTemplate.getForEntity(
                    "http://localhost:" + port + "/api/price/BTCUSDT",
                    CurrencyExchangeResponse.class);

            // Then
            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
            assertThat(response.getBody()).isNotNull();
            assertThat(response.getBody().getSymbol()).isEqualTo("BTCUSDT");
            assertThat(response.getBody().getPrice()).isEqualByComparingTo(new BigDecimal("60000.00"));
        }

    @Test
    public void testGetLatestPrice_NotFound() {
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


//    @LocalServerPort
//    private int port;
//
//    @Autowired
//    private PriceService priceService;
//
//    @Autowired
//    private RestTemplate restTemplate;
//
//
//    @Test
//    public void testGetLatestPrice_Success() {
//        // Given
//        String symbol = "BTCUSDT";
//        BigDecimal price = new BigDecimal("66514.00");
//
//
//        // Mock the PriceService directly if needed for the integration test
//        // or use a real database with test data.
//
//        // Use RestTemplate to perform the request
//        String url = "http://localhost:" + port + "/api/price/" + symbol;
//        ResponseEntity<CurrencyExchangeResponse> response = restTemplate.getForEntity(url, CurrencyExchangeResponse.class);
//
//        // Then
//        assertEquals(200, response.getStatusCodeValue());
//        assertEquals(symbol, response.getBody().getSymbol());
////        assertEquals(price.toString(), response.getBody().getPrice().toString());
//    }
//
//    @Test
//    public void testGetLatestPrice_NotFound() {
//        // Given
//        String symbol = "UNKNOWN-SYMBOL";
//
//       //When
//        String url = "http://localhost:" + port + "/api/price/" + symbol;
//        ResponseEntity<CurrencyExchangeResponse> response = restTemplate.getForEntity(url, CurrencyExchangeResponse.class);
//
//        // Then
//        assertEquals(200, response.getStatusCodeValue());
//        assertNull(response.getBody());
//    }
//}







