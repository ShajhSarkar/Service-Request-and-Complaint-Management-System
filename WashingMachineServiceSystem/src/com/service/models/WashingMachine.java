// File: src/com/service/models/WashingMachine.java
package com.service.models;

public class WashingMachine {
    private int machineId;
    private String model;
    private String brand;
    private double capacity;
    private String serialNumber;
    
    // Constructors
    public WashingMachine() {}
    
    public WashingMachine(String model, String brand, double capacity, String serialNumber) {
        this.model = model;
        this.brand = brand;
        this.capacity = capacity;
        this.serialNumber = serialNumber;
    }
    
    // Getters and Setters
    public int getMachineId() { return machineId; }
    public void setMachineId(int machineId) { this.machineId = machineId; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    
    public double getCapacity() { return capacity; }
    public void setCapacity(double capacity) { this.capacity = capacity; }
    
    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }
    
    @Override
    public String toString() {
        return "WashingMachine [ID=" + machineId + ", Brand=" + brand + ", Model=" + model + "]";
    }
}