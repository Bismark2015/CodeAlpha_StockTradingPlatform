package com.stocktrader;

import com.stocktrader.service.TradingService;

import com.stocktrader.service.AdminService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TradingService tradingService = new TradingService();
        AdminService adminService = new AdminService(tradingService);
        
        System.out.println("WELCOME TO STOCK TRADING PLATFORM");
        System.out.println("=====================================");
        
        while (true) {
            System.out.println("== MAIN MENU ==");
            System.out.println("1. View Market");
            System.out.println("2. View Portfolio");
            System.out.println("3. Buy Stock");
            System.out.println("4. Sell Stock");
            System.out.println("5. Transaction History");
            System.out.println("6. Update Market Prices");
            System.out.println("7. Admin Panel");
            System.out.println("8. Save & Exit");
            System.out.print("\nChoose option (1-8): ");
            
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }
            
            switch (choice) {
                case 1:
                    tradingService.displayMarket();
                    break;
                case 2:
                    tradingService.displayPortfolio();
                    break;
                case 3:
                    System.out.print("Enter stock symbol: ");
                    String buySymbol = scanner.nextLine().toUpperCase();
                    System.out.print("Enter quantity: ");
                    try {
                        int buyQty = Integer.parseInt(scanner.nextLine());
                        tradingService.buyStock(buySymbol, buyQty);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Invalid quantity!");
                    }
                    break;
                case 4:
                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = scanner.nextLine().toUpperCase();
                    System.out.print("Enter quantity: ");
                    try {
                        int sellQty = Integer.parseInt(scanner.nextLine());
                        tradingService.sellStock(sellSymbol, sellQty);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid quantity!");
                    }
                    break;
                case 5:
                    tradingService.displayTransactionHistory();
                    break;
                case 6:
                    tradingService.updateMarketPrices();
                    System.out.println("Market prices updated!");
                    break;
                case 7:
                    adminService.adminMenu(scanner);
                    break;
                case 8:
                    tradingService.saveData();
                    System.out.println(" Data saved!");
                    System.out.println("Thank you for trading! Goodbye! 👋");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}