// File: src/com/service/models/Technician.java
package com.service.models;

public class Technician {
    private int techId;
    private String name;
    private String phone;
    private String specialization;
    private int experienceYears;
    
    // Constructors
    public Technician() {}
    
    public Technician(String name, String phone, String specialization, int experienceYears) {
        this.name = name;
        this.phone = phone;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
    }
    
    // Getters and Setters
    public int getTechId() { return techId; }
    public void setTechId(int techId) { this.techId = techId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    
    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }
    
    @Override
    public String toString() {
        return "Technician [ID=" + techId + ", Name=" + name + ", Specialization=" + specialization + "]";
    }
}