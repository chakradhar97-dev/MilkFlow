package com.chakradhar.milkflow.model;

public class Customer {

    private String name;
    private String mobile;
    private String address;
    private String milkType;
    private String quantity;

    public Customer() {
    }

    public Customer(String name, String mobile, String address, String milkType, String quantity) {
        this.name = name;
        this.mobile = mobile;
        this.address = address;
        this.milkType = milkType;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public String getMobile() {
        return mobile;
    }

    public String getAddress() {
        return address;
    }

    public String getMilkType() {
        return milkType;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setMilkType(String milkType) {
        this.milkType = milkType;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }
}