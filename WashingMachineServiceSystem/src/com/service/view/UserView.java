// File: src/com/service/view/UserView.java
package com.service.view;

import com.service.dao.*;
import com.service.models.*;
import java.util.List;
import java.util.Scanner;

public class UserView {
    private Scanner scanner;
    private CustomerDAO customerDAO;
    private WashingMachineDAO machineDAO;
    private ComplaintTypeDAO typeDAO;
    private ComplaintDAO complaintDAO;
    
    public UserView() {
        this.scanner = new Scanner(System.in);
        this.customerDAO = new CustomerDAO();
        this.machineDAO = new WashingMachineDAO();
        this.typeDAO = new ComplaintTypeDAO();
        this.complaintDAO = new ComplaintDAO();
    }
    
    public void showLoginMenu() {
        System.out.println("\n===== USER SECTION =====");
        System.out.print("Are you an existing user? (Y/N): ");
        String response = scanner.nextLine().toUpperCase();
        
        try {
            if (response.equals("N")) {
                registerNewUser();
            } else {
                loginExistingUser();
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void registerNewUser() throws Exception {
        System.out.println("\n--- NEW USER REGISTRATION ---");
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        
        Customer customer = new Customer(name, email, phone, address);
        int custId = customerDAO.addCustomer(customer);
        
        System.out.println("Registration successful! Your Customer ID: " + custId);
        showUserMenu(custId);
    }
    
    private void loginExistingUser() throws Exception {
        System.out.print("Enter your phone number: ");
        String phone = scanner.nextLine();
        
        Customer customer = customerDAO.getCustomerByPhone(phone);
        if (customer != null) {
            System.out.println("Welcome back, " + customer.getName() + "!");
            showUserMenu(customer.getCustId());
        } else {
            System.out.println("Customer not found! Please register first.");
        }
    }
    
    private void showUserMenu(int custId) throws Exception {
        while (true) {
            System.out.println("\n----- USER MENU -----");
            System.out.println("1. Register Complaint");
            System.out.println("2. View My Complaints");
            System.out.println("3. Add Washing Machine");
            System.out.println("4. Logout");
            System.out.print("Select option: ");
            
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    registerComplaint(custId);
                    break;
                case 2:
                    viewComplaints(custId);
                    break;
                case 3:
                    addWashingMachine(custId);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
    
    private void addWashingMachine(int custId) throws Exception {
        System.out.println("\n--- ADD WASHING MACHINE ---");
        
        // Show available machines
        List<WashingMachine> availableMachines = machineDAO.getAllMachines();
        System.out.println("Available washing machines:");
        for (WashingMachine machine : availableMachines) {
            System.out.println(machine.getMachineId() + ". " + 
                             machine.getBrand() + " " + 
                             machine.getModel() + " (" + 
                             machine.getCapacity() + "kg)");
        }
        
        System.out.print("\nSelect machine ID to add to your account: ");
        int machineId = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Purchase date (YYYY-MM-DD): ");
        String purchaseDate = scanner.nextLine();
        System.out.print("Warranty until (YYYY-MM-DD): ");
        String warrantyDate = scanner.nextLine();
        
        machineDAO.linkCustomerToMachine(custId, machineId, purchaseDate, warrantyDate);
        System.out.println("Washing machine added to your account!");
    }
    
    private void registerComplaint(int custId) throws Exception {
        System.out.println("\n--- REGISTER COMPLAINT ---");
        
        // Show user's machines
        List<WashingMachine> userMachines = machineDAO.getCustomerMachines(custId);
        if (userMachines.isEmpty()) {
            System.out.println("No washing machines found! Please add one first.");
            return;
        }
        
        System.out.println("Your washing machines:");
        for (WashingMachine machine : userMachines) {
            System.out.println(machine.getMachineId() + ". " + 
                             machine.getBrand() + " " + 
                             machine.getModel());
        }
        
        System.out.print("Select machine ID: ");
        int machineId = Integer.parseInt(scanner.nextLine());
        
        // Show complaint types
        List<ComplaintType> complaintTypes = typeDAO.getAllComplaintTypes();
        System.out.println("\nSelect complaint type:");
        for (ComplaintType type : complaintTypes) {
            System.out.println(type.getTypeId() + ". " + 
                             type.getProblemDesc() + 
                             " [" + type.getCategory() + "]");
        }
        
        System.out.print("Select complaint type ID: ");
        int typeId = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Additional details (optional): ");
        String description = scanner.nextLine();
        
        Complaint complaint = new Complaint(custId, machineId, typeId, description);
        int complaintId = complaintDAO.addComplaint(complaint);
        
        System.out.println("Complaint registered successfully! Complaint ID: " + complaintId);
    }
    
    private void viewComplaints(int custId) throws Exception {
        System.out.println("\n--- YOUR COMPLAINTS ---");
        
        List<Complaint> complaints = complaintDAO.getCustomerComplaints(custId);
        if (complaints.isEmpty()) {
            System.out.println("No complaints found.");
            return;
        }
        
        for (Complaint complaint : complaints) {
            System.out.println("\n═══════════════════════════════════════");
            System.out.println("Complaint ID: " + complaint.getComplaintId());
            System.out.println("Date: " + complaint.getCreatedAt());
            System.out.println("Status: " + complaint.getStatus());
            System.out.println("═══════════════════════════════════════");
        }
    }
}