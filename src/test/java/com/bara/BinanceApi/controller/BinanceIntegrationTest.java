package com.bara.BinanceApi.controller;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import com.bara.BinanceApi.responseModel.ResponseModel;
import com.bara.BinanceApi.service.BinanceServiceImpl;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class BinanceIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BinanceServiceImpl binanceServiceImpl;

//    @BeforeEach
//    public void setUp() {
//        WireMockServer wireMockServer = new WireMockServer();
//        wireMockServer.start();
//        configureFor(wireMockServer.port());
//        stubFor(WireMock.get(urlEqualTo("/api/v3/ticker/price?symbol=BTCUSDT"))
//                .willReturn(aResponse()
//                        .withStatus(200)
//                        .withHeader("Content-Type", "application/json")
//                        .withBody("{\"symbol\":\"BTCUSDT\",\"price\":\"60000.00\"}")));
//    }

    @Test
    public void whenGetPrice_thenReturnsPrice() throws Exception {
        ResponseModel mockResponse = new ResponseModel();
        mockResponse.setSymbol("BTCUSDT");
        mockResponse.setPrice("60000.00");


        given(binanceServiceImpl.getCurrentPrice("BTC")).willReturn(mockResponse);


        mockMvc.perform(get("/price/pairs")
                        .param("symbol", "BTC")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"symbol\":\"BTCUSDT\",\"price\":\"60000.00\"}"));
    }
}