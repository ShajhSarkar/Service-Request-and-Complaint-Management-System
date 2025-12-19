// File: src/com/service/models/ComplaintType.java
package com.service.models;

public class ComplaintType {
    private int typeId;
    private String problemDesc;
    private String category;
    
    // Constructors
    public ComplaintType() {}
    
    public ComplaintType(String problemDesc, String category) {
        this.problemDesc = problemDesc;
        this.category = category;
    }
    
    // Getters and Setters
    public int getTypeId() { return typeId; }
    public void setTypeId(int typeId) { this.typeId = typeId; }
    
    public String getProblemDesc() { return problemDesc; }
    public void setProblemDesc(String problemDesc) { this.problemDesc = problemDesc; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    @Override
    public String toString() {
        return problemDesc + " [" + category + "]";
    }
}