package com.example.coffee;
public class Coffee {

    private static long counter = 1;
    private long id;
    private String customerName;
    private String coffeeType;
    public Coffee() {
        this.id = counter++;
    }
    public long getId() {
        return id;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {

        this.customerName = customerName;
    }
    public String getCoffeeType() {
        return coffeeType;
    }
    public void setCoffeeType(String coffeeType) {

        this.coffeeType = coffeeType;
    }
}