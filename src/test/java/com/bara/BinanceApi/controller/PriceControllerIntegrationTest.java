package com.bara.BinanceApi.controller;

import com.bara.BinanceApi.model.CurrencyExchangeResponse;
import com.bara.BinanceApi.model.PriceEntity;
import com.bara.BinanceApi.repository.PriceRepository;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import org.json.JSONException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.skyscreamer.jsonassert.JSONAssert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@AutoConfigureMockMvc
@ExtendWith({SpringExtension.class, WireMockExtension.class})
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PriceControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @MockBean
    private PriceRepository priceRepository;

    @Autowired
    private MockMvc mockMvc;


    @Test
    public void givenSymbols_whenGetCurrencyPriceForPair_thenReturnCurrencyExchangeResponse() throws Exception {
        //Given
        PriceEntity price1 = new PriceEntity();
        price1.setValue(BigDecimal.valueOf(60000));
        price1.setCreatedAt(LocalDateTime.now());
        price1.setSymbol("BTCUSDT");

        PriceEntity price2 = new PriceEntity();
        price2.setValue(BigDecimal.valueOf(2000));
        price2.setCreatedAt(LocalDateTime.now());
        price2.setSymbol("ETHUSDT");

        when(priceRepository.findTopBySymbolOrderByCreatedAtDesc("BTCUSDT")).thenReturn(price1);
        when(priceRepository.findTopBySymbolOrderByCreatedAtDesc("ETHUSDT")).thenReturn(price2);


        var binanceResponse1 = """
                {
                    "value":"60000",
                    "symbol":"BTCUSD",
                    "createdAt":"%s"
                }
                """.formatted(LocalDateTime.now());

        stubFor(get(urlPathEqualTo("/api/price/pair/BTCUSDT/ETHUSDT"))
                .withQueryParam("symbol", equalTo("BTCUSDT"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader(HttpHeaders.CONTENT_TYPE, "application/json")
                        .withBody(binanceResponse1)));

        var binanceResponse2 = """
                {
                    "value":"2000",
                    "symbol":"ETHUSDT",
                    "createdAt":"%s"
                }
                """.formatted(LocalDateTime.now());


        stubFor(get(urlPathEqualTo("/api/price/pair/BTCUSDT/ETHUSDT"))
                .withQueryParam("symbol", equalTo("ETHUSDT"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader(HttpHeaders.CONTENT_TYPE, "application/json")
                        .withBody(binanceResponse2)));

        //When
        ResponseEntity<CurrencyExchangeResponse> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/price/pair/BTCUSDT/ETHUSDT", CurrencyExchangeResponse.class);

        //Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getSymbol1()).isEqualTo("BTCUSDT");
        assertThat(response.getBody().getPrice1()).isEqualByComparingTo(new BigDecimal("60000"));
        assertThat(response.getBody().getSymbol2()).isEqualTo("ETHUSDT");
        assertThat(response.getBody().getPrice2()).isEqualByComparingTo(new BigDecimal("2000"));
    }


    @Test
    void testGetLatestPrice() throws JSONException {
        // Given
        var binanceResponse = """
                {
                    "value":"5000",
                    "symbol":"BTCUSD",
                    "createdAt":"{date}"
                }
                """.replace("{date}", String.valueOf(LocalDateTime.now()));
        WireMock.stubFor(get("/api/price/BTCUSD")
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody(binanceResponse)));

        // When
        ResponseEntity<String> response = restTemplate.getForEntity("/api/price", String.class);

        // Then
        JSONAssert.assertEquals("{}", response.getBody(), false);

    }
}








