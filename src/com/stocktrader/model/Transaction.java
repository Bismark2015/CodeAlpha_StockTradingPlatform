package com.stocktrader.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    public enum Type { BUY, SELL }
    
    private Type type;
    private String symbol;
    private int quantity;
    private double price;
    private LocalDateTime timestamp;
    
    public Transaction(Type type, String symbol, int quantity, double price) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.timestamp = LocalDateTime.now();
    }
    
    public Transaction(String dataLine) {
        // For loading from file: BUY,AAPL,10,170.00,2024-01-15T10:30:00
        String[] parts = dataLine.split(",");
        this.type = Type.valueOf(parts[0]);
        this.symbol = parts[1];
        this.quantity = Integer.parseInt(parts[2]);
        this.price = Double.parseDouble(parts[3]);
        this.timestamp = LocalDateTime.parse(parts[4]);
    }
    
    public String toFileString() {
        return String.format("%s,%s,%d,%.2f,%s", 
            type, symbol, quantity, price, timestamp.toString());
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("[%s] %s %d shares of %s at $%.2f", 
            timestamp.format(formatter), type, quantity, symbol, price);
    }
}