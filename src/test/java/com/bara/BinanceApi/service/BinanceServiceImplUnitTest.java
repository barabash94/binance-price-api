package com.bara.BinanceApi.service;

import com.bara.BinanceApi.model.ResponseModel;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestTemplate;

import static org.assertj.core.api.BDDAssertions.then;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

class BinanceServiceImplUnitTest {


    private RestTemplate restTemplate = mock(RestTemplate.class);


    private String binanceApiUrl = "https://api.binance.com";


    private BinanceService binanceServiceImpl = new BinanceService(restTemplate, binanceApiUrl);


    @Test
    public void givenSymbol_whenGetCurrentPrice_thenReturnPrice() {
        // Given
        String symbol = "BTC";
        String binanceSymbol = symbol.toUpperCase() + "USDT";
        String url = binanceApiUrl + "/api/v3/ticker/price?symbol=" + binanceSymbol;

        ResponseModel mockResponse = new ResponseModel();
        mockResponse.setSymbol(binanceSymbol);
        mockResponse.setPrice("60000.00");

        given(restTemplate.getForObject(url, ResponseModel.class)).willReturn(mockResponse);

        // When
        ResponseModel result = binanceServiceImpl.getCurrentPrice(symbol);

        // Then
        then(result.getPrice()).isEqualTo("60000.00");
        then(result.getSymbol()).isEqualTo(binanceSymbol);

    }
}

