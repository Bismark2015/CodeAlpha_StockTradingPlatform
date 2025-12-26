package com.stocktrader.model;

import java.util.HashMap;

import java.util.Map;

public class Portfolio {
    private double balance;
    private Map<String, Integer> holdings;
    
    public Portfolio(double initialBalance) {
        this.balance = initialBalance;
        this.holdings = new HashMap<>();
    }
    
    public boolean buyStock(String symbol, int quantity, double price) {
        double cost = quantity * price;
        if (cost <= balance) {
            balance -= cost;
            holdings.put(symbol, holdings.getOrDefault(symbol, 0) + quantity);
            return true;
        }
        return false;
    }
    
    public boolean sellStock(String symbol, int quantity, double price) {
        if (holdings.containsKey(symbol) && holdings.get(symbol) >= quantity) {
            double earnings = quantity * price;
            balance += earnings;
            holdings.put(symbol, holdings.get(symbol) - quantity);
            
            // Remove if zero shares
            if (holdings.get(symbol) == 0) {
                holdings.remove(symbol);
            }
            return true;
        }
        return false;
    }
    
    // Getters
    public double getBalance() { return balance; }
    public Map<String, Integer> getHoldings() { return holdings; }
    
    // For file loading
    public void setHoldings(Map<String, Integer> holdings) {
        this.holdings = holdings;
    }
}