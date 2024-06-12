package com.bara.BinanceApi.web;

import jakarta.annotation.Nullable;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.WebSocketHttpHeaders;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.client.WebSocketClient;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;

import java.net.URI;
import java.util.concurrent.CompletableFuture;

@Component
public class BinanceWebSocketClient implements WebSocketClient {

    private final StandardWebSocketClient standardWebSocketClient = new StandardWebSocketClient();

    @Override
    public CompletableFuture<WebSocketSession> execute(WebSocketHandler webSocketHandler, String uriTemplate, Object... uriVariables) {
        String uri = String.format(uriTemplate, uriVariables);
        return execute(webSocketHandler, new WebSocketHttpHeaders(), URI.create(uri));
    }

    public CompletableFuture<WebSocketSession> execute(WebSocketHandler webSocketHandler, @Nullable WebSocketHttpHeaders headers, URI uri) {
        CompletableFuture<WebSocketSession> future = new CompletableFuture<>();
        standardWebSocketClient.doHandshake(webSocketHandler, headers, uri).addCallback(
                future::complete,
                future::completeExceptionally
        );
        return future;
    }
}




