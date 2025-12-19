// File: src/com/service/models/Customer.java
package com.service.models;

import java.sql.Timestamp;

public class Customer {
    private int custId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private Timestamp createdAt;
    
    // Constructors
    public Customer() {}
    
    public Customer(String name, String email, String phone, String address) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }
    
    // Getters and Setters
    public int getCustId() { return custId; }
    public void setCustId(int custId) { this.custId = custId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    
    @Override
    public String toString() {
        return "Customer [ID=" + custId + ", Name=" + name + ", Email=" + email + "]";
    }
}