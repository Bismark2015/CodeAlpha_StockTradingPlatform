package com.stocktrader.model;

public class Stock {
    private String symbol;
    private String name;
    private double price;
    
    public Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }
    
    public String getSymbol() { return symbol; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    @Override
    public String toString() {
        return String.format("%-6s %-20s $%.2f", symbol, name, price);
    }
}