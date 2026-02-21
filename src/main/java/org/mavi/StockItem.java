package org.mavi;

import java.time.LocalDate;
import java.util.Date;

public class StockItem {
    private final String description;
    private double price;
    private int level;
    private LocalDate sellByDate;

    public StockItem(String description, double price, int level) {
        this.description = description;
        this.price = price;
        this.level = level;
    }

    public StockItem(String description, double price, int level, LocalDate sellByDate) {
        this.description = description;
        this.price = price;
        this.level = level;
        this.sellByDate = sellByDate;
    }


    // Mutator: setPrice
    public void setPrice(double price) {
        this.price = price;
    }

    // Mutator: record delivery
    public void doDelivery(int amount) {
        if (amount > 0) {
            level += amount;
        }
    }

    // Mutator: record sale
    public void doSale(int amount) {
        if (amount > 0 && amount <= level) {
            level -= amount;
        } else {
            System.out.println("Sale cannot be completed. Not enough stock.");
        }
    }

    // Accessors
    public int getStockLevel() {
        return level;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "**********Stock Report**********\n" +
                "* Item: " + this.description + "\n" +
                "* Price: £" + this.price + "\n" +
                "* Stock Level: " + this.level + "\n" +
                "* Expiry Date: " + this.sellByDate + "\n" +
                "********************************";
    }
}
