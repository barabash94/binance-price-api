package com.bara.BinanceApi.web;

import com.bara.BinanceApi.model.BinanceMapping;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.bara.BinanceApi.service.PriceService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.math.BigDecimal;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Component
public class BinanceWebSocketHandler extends TextWebSocketHandler {


        private final BinanceWebSocketClient binanceWebSocketClient;
        private final ObjectMapper objectMapper;
        private final PriceService priceService;


        @Autowired
        public BinanceWebSocketHandler(BinanceWebSocketClient binanceWebSocketClient, PriceService priceService) {
            this.binanceWebSocketClient = binanceWebSocketClient;
            this.priceService = priceService;
            this.objectMapper = new ObjectMapper();
        }

        @Override
        public void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
            JsonNode jsonNode = objectMapper.readTree(message.getPayload());
            if (jsonNode.has("p") && jsonNode.has("s")) {
                String price = jsonNode.get("p").asText();
                String symbol = BinanceMapping.getSymbol(jsonNode.get("s").asText());
                priceService.updateCachePrice(new BigDecimal(price),symbol);
                log.info("Received Price: " + price + ", Symbol: " + symbol);
            }
        }


        @PostConstruct
        public void startWebSocket() {
            List<String> cryptocurrencyPairs = Arrays.asList("btcusdt","ethusdt","solusdt");

            for (String symbol : cryptocurrencyPairs) {
                URI uri = URI.create("wss://stream.binance.com:9443/ws/" + symbol + "@trade");
                binanceWebSocketClient.execute(this, String.valueOf(uri)).thenAccept(session -> {
                    log.info("WebSocket connection established for " + symbol);
                }).exceptionally(throwable -> {
                    throwable.printStackTrace();
                    return null;
                });
            }
        }
    }






