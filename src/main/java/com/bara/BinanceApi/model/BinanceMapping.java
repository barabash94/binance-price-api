package com.bara.BinanceApi.model;

public enum BinanceMapping {


    BTC_USD("BTC-USD", "btcusdt"),
    ETH_USD("ETH-USD", "ethusdt"),
    SOL_USD("SOL-USD", "solusdt");


    BinanceMapping(String normalizedSymbol, String binanceSymbol) {
        this.normalizedSymbol = normalizedSymbol;
        this.binanceSymbol = binanceSymbol;
    }

    private final String normalizedSymbol;
    private final String binanceSymbol;

    public static String getSymbol(String binanceSymbol) {
        for (BinanceMapping mapping : values()) {
            if (mapping.binanceSymbol.equalsIgnoreCase(binanceSymbol)) {
                return mapping.normalizedSymbol;
            }
        }
        return binanceSymbol;
    }

}



