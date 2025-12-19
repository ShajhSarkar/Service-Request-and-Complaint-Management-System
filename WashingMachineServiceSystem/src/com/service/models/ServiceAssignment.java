// File: src/com/service/models/ServiceAssignment.java
package com.service.models;

import java.sql.Timestamp;

public class ServiceAssignment {
    private int serviceId;
    private int complaintId;
    private int techId;
    private Timestamp assignedDate;
    private Timestamp completedDate;
    private double serviceCharge;
    private String notes;
    
    // Constructors
    public ServiceAssignment() {}
    
    public ServiceAssignment(int complaintId, int techId, double serviceCharge, String notes) {
        this.complaintId = complaintId;
        this.techId = techId;
        this.serviceCharge = serviceCharge;
        this.notes = notes;
    }
    
    // Getters and Setters
    public int getServiceId() { return serviceId; }
    public void setServiceId(int serviceId) { this.serviceId = serviceId; }
    
    public int getComplaintId() { return complaintId; }
    public void setComplaintId(int complaintId) { this.complaintId = complaintId; }
    
    public int getTechId() { return techId; }
    public void setTechId(int techId) { this.techId = techId; }
    
    public Timestamp getAssignedDate() { return assignedDate; }
    public void setAssignedDate(Timestamp assignedDate) { this.assignedDate = assignedDate; }
    
    public Timestamp getCompletedDate() { return completedDate; }
    public void setCompletedDate(Timestamp completedDate) { this.completedDate = completedDate; }
    
    public double getServiceCharge() { return serviceCharge; }
    public void setServiceCharge(double serviceCharge) { this.serviceCharge = serviceCharge; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    
    @Override
    public String toString() {
        return "ServiceAssignment [ID=" + serviceId + ", ComplaintID=" + complaintId + ", TechID=" + techId + "]";
    }
}