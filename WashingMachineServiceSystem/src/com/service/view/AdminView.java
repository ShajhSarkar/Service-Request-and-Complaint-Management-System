// File: src/com/service/view/AdminView.java
package com.service.view;

import com.service.dao.*;
import com.service.models.*;
import java.util.List;
import java.util.Scanner;

public class AdminView {
    private Scanner scanner;
    private ComplaintTypeDAO typeDAO;
    private ComplaintDAO complaintDAO;
    
    public AdminView() {
        this.scanner = new Scanner(System.in);
        this.typeDAO = new ComplaintTypeDAO();
        this.complaintDAO = new ComplaintDAO();
    }
    
    public void showLoginMenu() {
        System.out.println("\n===== ADMIN LOGIN =====");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        // Hardcoded admin credentials
        if (username.equals("admin") && password.equals("admin123")) {
            System.out.println("Login successful!");
            showAdminMenu();
        } else {
            System.out.println("Invalid credentials!");
        }
    }
    
    private void showAdminMenu() {
        while (true) {
            System.out.println("\n----- ADMIN MENU -----");
            System.out.println("1. View All Complaints");
            System.out.println("2. Add Complaint Type");
            System.out.println("3. Update Complaint Status");
            System.out.println("4. Logout");
            System.out.print("Select option: ");
            
            int choice = Integer.parseInt(scanner.nextLine());
            
            try {
                switch (choice) {
                    case 1:
                        viewAllComplaints();
                        break;
                    case 2:
                        addComplaintType();
                        break;
                    case 3:
                        updateComplaintStatus();
                        break;
                    case 4:
                        return;
                    default:
                        System.out.println("Invalid option!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    
    private void viewAllComplaints() throws Exception {
        System.out.println("\n--- ALL COMPLAINTS ---");
        
        List<Object[]> complaints = complaintDAO.getAllComplaintsWithDetails();
        if (complaints.isEmpty()) {
            System.out.println("No complaints found.");
            return;
        }
        
        for (Object[] complaint : complaints) {
            System.out.println("\n═══════════════════════════════════════");
            System.out.println("Complaint ID: " + complaint[0]);
            System.out.println("Customer: " + complaint[1]);
            System.out.println("Email: " + complaint[2]);
            System.out.println("Machine: " + complaint[3] + " " + complaint[4]);
            System.out.println("Problem: " + complaint[5]);
            System.out.println("Status: " + complaint[6]);
            System.out.println("Date: " + complaint[7]);
            System.out.println("═══════════════════════════════════════");
        }
    }
    
    private void addComplaintType() throws Exception {
        System.out.println("\n--- ADD COMPLAINT TYPE ---");
        System.out.print("Problem description: ");
        String problem = scanner.nextLine();
        System.out.print("Category (Mechanical/Electrical/Other): ");
        String category = scanner.nextLine();
        
        ComplaintType type = new ComplaintType(problem, category);
        typeDAO.addComplaintType(type);
        System.out.println("Complaint type added successfully!");
    }
    
    private void updateComplaintStatus() throws Exception {
        System.out.println("\n--- UPDATE COMPLAINT STATUS ---");
        
        List<Object[]> complaints = complaintDAO.getAllComplaintsWithDetails();
        if (complaints.isEmpty()) {
            System.out.println("No complaints found.");
            return;
        }
        
        for (Object[] complaint : complaints) {
            System.out.println("ID: " + complaint[0] + " - Customer: " + complaint[1] + 
                             " - Status: " + complaint[6]);
        }
        
        System.out.print("\nEnter Complaint ID to update: ");
        int complaintId = Integer.parseInt(scanner.nextLine());
        
        System.out.println("Select new status:");
        System.out.println("1. Pending");
        System.out.println("2. Assigned");
        System.out.println("3. In Progress");
        System.out.println("4. Resolved");
        System.out.print("Choice: ");
        int choice = Integer.parseInt(scanner.nextLine());
        
        String status = "";
        switch (choice) {
            case 1: status = "Pending"; break;
            case 2: status = "Assigned"; break;
            case 3: status = "In Progress"; break;
            case 4: status = "Resolved"; break;
            default: 
                System.out.println("Invalid choice!");
                return;
        }
        
        complaintDAO.updateComplaintStatus(complaintId, status);
        System.out.println("Complaint status updated successfully!");
    }
}