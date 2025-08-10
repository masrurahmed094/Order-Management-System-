// File: com/yourproject/ordermanagement/model/PrimaryOrderDetails.java
package com.yourproject.ordermanagement.model;

public class PrimaryOrderDetails {
    private String itemCode;
    private int itemQuantity;
    private double amount;

    public String getItemCode() { return itemCode; }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }
    public int getItemQuantity() { return itemQuantity; }
    public void setItemQuantity(int itemQuantity) { this.itemQuantity = itemQuantity; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}