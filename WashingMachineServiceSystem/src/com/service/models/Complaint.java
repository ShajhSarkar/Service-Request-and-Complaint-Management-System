// File: src/com/service/models/Complaint.java
package com.service.models;

import java.sql.Timestamp;

public class Complaint {
    private int complaintId;
    private int custId;
    private int machineId;
    private int typeId;
    private String description;
    private String status;
    private Timestamp createdAt;
    
    // Constructors
    public Complaint() {}
    
    public Complaint(int custId, int machineId, int typeId, String description) {
        this.custId = custId;
        this.machineId = machineId;
        this.typeId = typeId;
        this.description = description;
        this.status = "Pending";
    }
    
    // Getters and Setters
    public int getComplaintId() { return complaintId; }
    public void setComplaintId(int complaintId) { this.complaintId = complaintId; }
    
    public int getCustId() { return custId; }
    public void setCustId(int custId) { this.custId = custId; }
    
    public int getMachineId() { return machineId; }
    public void setMachineId(int machineId) { this.machineId = machineId; }
    
    public int getTypeId() { return typeId; }
    public void setTypeId(int typeId) { this.typeId = typeId; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    
    @Override
    public String toString() {
        return "Complaint [ID=" + complaintId + ", Status=" + status + ", Created=" + createdAt + "]";
    }
}