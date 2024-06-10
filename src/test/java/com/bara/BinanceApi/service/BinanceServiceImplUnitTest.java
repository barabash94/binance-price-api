package com.bara.BinanceApi.service;

import com.bara.BinanceApi.responseModel.ResponseModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;

import static org.assertj.core.api.BDDAssertions.then;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

class BinanceServiceImplUnitTest {


    private RestTemplate restTemplate = mock(RestTemplate.class);


    private String binanceApiUrl = "https://api.binance.com";


    private BinanceServiceImpl binanceServiceImpl = new BinanceServiceImpl(restTemplate, binanceApiUrl);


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

