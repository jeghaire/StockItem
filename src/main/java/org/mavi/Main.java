package org.mavi;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        StockItem stockItem = new StockItem("Tin milk, 40 fl oz", 40, 12);
        System.out.println(stockItem);

        LocalDate expiryDate = LocalDate.of(2018, 10, 1);

        StockItem item = new StockItem("Baked beans 415g", 0.65, 15, expiryDate);
        System.out.println(item);


        // Create object
        StockItem bob = new StockItem("Baked Beans 415g", 15, 65);

        System.out.println("done");

        // Print report
        System.out.println(bob);

        // Test price change
        bob.setPrice(70);
        System.out.println("\nAfter price change:");
        System.out.println(bob);

        // Test delivery
        bob.doDelivery(10);
        System.out.println("\nAfter delivery of 10:");
        System.out.println(bob);

        // Test sale
        bob.doSale(5);
        System.out.println("\nAfter sale of 5:");
        System.out.println(bob);

        // Test failed sale
        bob.doSale(100);
        System.out.println("\nAfter failed sale attempt:");
        System.out.println(bob);

        // Test accessors
        System.out.println("\nUsing getters:");
        System.out.println("Description: " + bob.getDescription());
        System.out.println("Stock Level: " + bob.getStockLevel());
    }
}