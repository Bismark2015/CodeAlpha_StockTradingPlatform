package com.stocktrader.service;

import com.stocktrader.model.Stock;
import java.util.Scanner;

public class AdminService {
    private TradingService tradingService;
    
    public AdminService(TradingService tradingService) {
        this.tradingService = tradingService;
    }
    
    public void adminMenu(Scanner scanner) {
        System.out.print("\nEnter admin password: ");
        String password = scanner.nextLine();
        
        if (!"admin123".equals(password)) {
            System.out.println("Access denied!");
            return;
        }
        
        while (true) {
            System.out.println("\n ADMIN PANEL");
            System.out.println("1. Add New Stock");
            System.out.println("2. View All Stocks");
            System.out.println("3. Exit Admin");
            System.out.print("Choose: ");
            
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input!");
                continue;
            }
            
            switch (choice) {
                case 1:
                    addStock(scanner);
                    break;
                case 2:
                    viewAllStocks();
                    break;
                case 3:
                    System.out.println("Exiting admin panel...");
                    return;
                default:
                    System.out.println(" Invalid choice!");
            }
        }
    }
    
    private void addStock(Scanner scanner) {
        System.out.print("Enter stock symbol (e.g., AAPL): ");
        String symbol = scanner.nextLine().toUpperCase();
        
        System.out.print("Enter company name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter initial price: ");
        try {
            double price = Double.parseDouble(scanner.nextLine());
            
            Stock newStock = new Stock(symbol, name, price);
            tradingService.addStock(newStock);
            System.out.println("Stock '" + symbol + "' added successfully!");
        } catch (NumberFormatException e) {
            System.out.println(" Invalid price!");
        }
    }
    
    private void viewAllStocks() {
        System.out.println("\nALL AVAILABLE STOCKS");
        System.out.println("=".repeat(50));
        for (Stock stock : tradingService.getAvailableStocks()) {
            System.out.println(stock);
        }
    }
}