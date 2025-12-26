package com.stocktrader.util;

import java.util.Random;

public class StockPriceGenerator {
    private static final Random random = new Random();
    
    public static double generateNewPrice(double currentPrice) {
        // Generate random change between -5% to +5%
        double changePercent = (random.nextDouble() * 10) - 5; // -5 to +5
        double changeAmount = currentPrice * (changePercent / 100);
        double newPrice = currentPrice + changeAmount;
        
        // Ensure price doesn't go below $1
        newPrice = Math.max(newPrice, 1.0);
        
        // Round to 2 decimal places
        return Math.round(newPrice * 100.0) / 100.0;
    }
}