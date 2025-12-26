package com.stocktrader.service;

import com.stocktrader.model.*;
import java.io.*;
import java.util.*;

public class FileService {
    private static final String PORTFOLIO_FILE = "data/portfolio.txt";
    private static final String TRANSACTION_FILE = "data/transactions.txt";
    
    public void savePortfolio(Portfolio portfolio) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PORTFOLIO_FILE))) {
            writer.println("BALANCE:" + portfolio.getBalance());
            for (Map.Entry<String, Integer> entry : portfolio.getHoldings().entrySet()) {
                writer.println(entry.getKey() + ":" + entry.getValue());
            }
            System.out.println(" Portfolio saved to file");
        } catch (IOException e) {
            System.out.println(" Error saving portfolio: " + e.getMessage());
        }
    }
    
    public Portfolio loadPortfolio() {
        try (BufferedReader reader = new BufferedReader(new FileReader(PORTFOLIO_FILE))) {
            String line = reader.readLine();
            if (line != null && line.startsWith("BALANCE:")) {
                double balance = Double.parseDouble(line.split(":")[1]);
                Portfolio portfolio = new Portfolio(balance);
                
                Map<String, Integer> holdings = new HashMap<>();
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(":");
                    if (parts.length == 2) {
                        holdings.put(parts[0], Integer.parseInt(parts[1]));
                    }
                }
                portfolio.setHoldings(holdings);
                return portfolio;
            }
        } catch (IOException e) {
            // File doesn't exist yet - that's okay
        }
        return null;
    }
    
    public void saveTransactions(List<Transaction> transactions) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(TRANSACTION_FILE))) {
            for (Transaction t : transactions) {
                writer.println(t.toFileString());
            }
            System.out.println(" Transactions saved to file");
        } catch (IOException e) {
            System.out.println(" Error saving transactions: " + e.getMessage());
        }
    }
    
    public List<Transaction> loadTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(TRANSACTION_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    transactions.add(new Transaction(line));
                } catch (Exception e) {
                    System.out.println(" Error parsing transaction: " + line);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet - that's okay
        }
        return transactions;
    }
}