package com.stocktrader.service;

import com.stocktrader.model.*;
import com.stocktrader.util.StockPriceGenerator;
import java.util.*;

public class TradingService {
    private Portfolio portfolio;
    private List<Stock> availableStocks;
    private List<Transaction> transactionHistory;
    private FileService fileService;
    
    public TradingService() {
        this.fileService = new FileService();
        this.availableStocks = new ArrayList<>();
        this.transactionHistory = new ArrayList<>();
        initializeStocks();
        
        // Try to load saved data, else start fresh
        Portfolio loadedPortfolio = fileService.loadPortfolio();
        if (loadedPortfolio != null) {
            this.portfolio = loadedPortfolio;
            System.out.println("Loaded saved portfolio");
        } else {
            this.portfolio = new Portfolio(10000.00);
        }
        
        List<Transaction> loadedTransactions = fileService.loadTransactions();
        if (loadedTransactions != null) {
            this.transactionHistory = loadedTransactions;
            System.out.println("Loaded transaction history");
        }
    }
    
    private void initializeStocks() {
        availableStocks.add(new Stock("AAPL", "Apple Inc.", 170.00));
        availableStocks.add(new Stock("GOOGL", "Alphabet Inc.", 140.00));
        availableStocks.add(new Stock("TSLA", "Tesla Inc.", 180.00));
        availableStocks.add(new Stock("MSFT", "Microsoft", 400.00));
        availableStocks.add(new Stock("AMZN", "Amazon", 175.00));
        availableStocks.add(new Stock("NVDA", "NVIDIA", 600.00));
        availableStocks.add(new Stock("MTN", "MTN GHANA", 550.00));
    }
    
    public void displayMarket() {
        System.out.println("\n📈 LIVE MARKET");
        System.out.println("=".repeat(50));
        System.out.printf("%-6s %-20s %-10s\n", "SYMBOL", "COMPANY", "PRICE");
        System.out.println("-".repeat(50));
        for (Stock stock : availableStocks) {
            System.out.println(stock);
        }
    }
    
    public void displayPortfolio() {
        System.out.println("\n💰 YOUR PORTFOLIO");
        System.out.println("=".repeat(50));
        System.out.printf("Cash Balance: $%.2f\n", portfolio.getBalance());
        
        double totalStockValue = calculateStockValue();
        double totalPortfolioValue = portfolio.getBalance() + totalStockValue;
        
        System.out.printf("Stock Value: $%.2f\n", totalStockValue);
        System.out.printf("Total Portfolio: $%.2f\n", totalPortfolioValue);
        
        System.out.println("\n📊 HOLDINGS:");
        if (portfolio.getHoldings().isEmpty()) {
            System.out.println("No stocks owned.");
        } else {
            for (Map.Entry<String, Integer> entry : portfolio.getHoldings().entrySet()) {
                Stock stock = findStock(entry.getKey());
                if (stock != null) {
                    double value = entry.getValue() * stock.getPrice();
                    System.out.printf("- %s: %d shares @ $%.2f = $%.2f\n", 
                        entry.getKey(), entry.getValue(), stock.getPrice(), value);
                }
            }
        }
    }
    
    public void buyStock(String symbol, int quantity) {
        Stock stock = findStock(symbol);
        if (stock == null) {
            System.out.println("Stock '" + symbol + "' not found!");
            return;
        }
        
        if (quantity <= 0) {
            System.out.println("Quantity must be positive!");
            return;
        }
        
        double cost = quantity * stock.getPrice();
        if (portfolio.buyStock(symbol, quantity, stock.getPrice())) {
            Transaction transaction = new Transaction(Transaction.Type.BUY, symbol, quantity, stock.getPrice());
            transactionHistory.add(transaction);
            System.out.printf("Bought %d shares of %s for $%.2f\n", 
                quantity, symbol, cost);
        } else {
            System.out.printf(" Insufficient funds! Need $%.2f, have $%.2f\n", 
                cost, portfolio.getBalance());
        }
    }
    
    public void sellStock(String symbol, int quantity) {
        Stock stock = findStock(symbol);
        if (stock == null) {
            System.out.println(" Stock '" + symbol + "' not found!");
            return;
        }
        
        if (quantity <= 0) {
            System.out.println("Quantity must be positive!");
            return;
        }
        
        if (portfolio.sellStock(symbol, quantity, stock.getPrice())) {
            Transaction transaction = new Transaction(Transaction.Type.SELL, symbol, quantity, stock.getPrice());
            transactionHistory.add(transaction);
            System.out.printf(" Sold %d shares of %s for $%.2f\n", 
                quantity, symbol, quantity * stock.getPrice());
        } else {
            System.out.println(" You don't own enough shares of " + symbol);
        }
    }
    
    public void displayTransactionHistory() {
        System.out.println("\n TRANSACTION HISTORY");
        System.out.println("=".repeat(60));
        
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : transactionHistory) {
                System.out.println(t);
            }
        }
    }
    
    public void updateMarketPrices() {
        for (Stock stock : availableStocks) {
            double newPrice = StockPriceGenerator.generateNewPrice(stock.getPrice());
            stock.setPrice(newPrice);
        }
    }
    
    public void saveData() {
        fileService.savePortfolio(portfolio);
        fileService.saveTransactions(transactionHistory);
    }
    
    public List<Stock> getAvailableStocks() {
        return availableStocks;
    }
    
    public void addStock(Stock stock) {
        availableStocks.add(stock);
    }
    
    // Helper methods
    private Stock findStock(String symbol) {
        for (Stock stock : availableStocks) {
            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }
        return null;
    }
    
    private double calculateStockValue() {
        double total = 0;
        for (Map.Entry<String, Integer> entry : portfolio.getHoldings().entrySet()) {
            Stock stock = findStock(entry.getKey());
            if (stock != null) {
                total += entry.getValue() * stock.getPrice();
            }
        }
        return total;
    }
}