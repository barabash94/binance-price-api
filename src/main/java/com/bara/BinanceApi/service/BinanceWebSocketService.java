package com.bara.BinanceApi.service;

import com.bara.BinanceApi.web.BinanceWebSocketClient;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.net.URI;

@Component
public class BinanceWebSocketService {

    private final BinanceWebSocketClient binanceWebSocketClient;
    private final ObjectMapper objectMapper;
    private final PriceService priceService;

    @Autowired
    public BinanceWebSocketService(BinanceWebSocketClient binanceWebSocketClient, PriceService priceService) {
        this.binanceWebSocketClient = binanceWebSocketClient;
        this.objectMapper = new ObjectMapper();
        this.priceService = priceService;
    }

    @PostConstruct
    public void start() {
        WebSocketHandler webSocketHandler = new TextWebSocketHandler() {
            @Override
            public void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
                JsonNode jsonNode = objectMapper.readTree(message.getPayload());
                if (jsonNode.has("p")&& jsonNode.has("s")) {  // Check if the price field is present
                    String price = jsonNode.get("p").asText();
                    String symbol = jsonNode.get("s").asText();
                    priceService.updatePrice(price,symbol);

                    System.out.println("Price: " + price + "Symbol"+ symbol);

                    
                }
            }
        };

        // Subscribe to the trade stream for BTC/USDT
        URI uri = URI.create("wss://stream.binance.com:9443/ws/btcusdt@trade");
        binanceWebSocketClient.execute(webSocketHandler, String.valueOf(uri)).thenAccept(session -> {
            System.out.println("WebSocket connection established");
        }).exceptionally(throwable -> {
            throwable.printStackTrace();
            return null;
        });
    }
}

