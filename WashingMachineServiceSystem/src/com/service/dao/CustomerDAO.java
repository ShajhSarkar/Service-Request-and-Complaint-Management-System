package com.service.dao;

import com.service.db.DatabaseConnection;
import com.service.models.Customer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {
    
    // ========================================
    // CREATE - Add new customer to database
    // ========================================
    public int addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (name, email, phone, address) VALUES (?, ?, ?, ?)";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet generatedKeys = null;
        
        try {
            // 1. Get database connection
            conn = DatabaseConnection.getConnection();
            
            // 2. Create SQL statement WITH RETURN_GENERATED_KEYS
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            // 3. Fill in the ? parameters
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setString(3, customer.getPhone());
            pstmt.setString(4, customer.getAddress());
            
            // 4. Execute the insert
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating customer failed, no rows affected.");
            }
            
            // 5. ⭐⭐⭐ GET THE AUTO-GENERATED ID ⭐⭐⭐
            generatedKeys = pstmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                int generatedId = generatedKeys.getInt(1);
                System.out.println("[DEBUG] Customer created with ID: " + generatedId);
                return generatedId;
            } else {
                throw new SQLException("Creating customer failed, no ID obtained.");
            }
            
        } catch (SQLException e) {
            System.err.println("Error adding customer: " + e.getMessage());
            return -1; // Return -1 on error
        } finally {
            // 6. Clean up resources
            try {
                if (generatedKeys != null) generatedKeys.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing resources: " + e.getMessage());
            }
        }
    }
    
    // ========================================
    // READ - Get customer by phone number
    // ========================================
    public Customer getCustomerByPhone(String phone) {
        String sql = "SELECT * FROM customers WHERE phone = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, phone);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToCustomer(rs);
            }
            return null; // Customer not found
            
        } catch (SQLException e) {
            System.err.println("Error getting customer by phone: " + e.getMessage());
            return null;
        }
    }
    
    // ========================================
    // READ - Get customer by ID
    // ========================================
    public Customer findById(int id) {
        String sql = "SELECT * FROM customers WHERE cust_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToCustomer(rs);
            }
            return null; // Customer not found
            
        } catch (SQLException e) {
            System.err.println("Error finding customer by ID: " + e.getMessage());
            return null;
        }
    }
    
    // ========================================
    // READ - Get all customers
    // ========================================
    public List<Customer> findAll() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                customers.add(mapResultSetToCustomer(rs));
            }
            return customers;
            
        } catch (SQLException e) {
            System.err.println("Error getting all customers: " + e.getMessage());
            return customers; // Return empty list on error
        }
    }
    
    // ========================================
    // UPDATE - Update customer details
    // ========================================
    public void update(Customer customer) {
        String sql = "UPDATE customers SET name = ?, email = ?, phone = ?, address = ? WHERE cust_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setString(3, customer.getPhone());
            pstmt.setString(4, customer.getAddress());
            pstmt.setInt(5, customer.getCustId());
            
            int affectedRows = pstmt.executeUpdate();
            System.out.println("[DEBUG] Updated " + affectedRows + " customer(s)");
            
        } catch (SQLException e) {
            System.err.println("Error updating customer: " + e.getMessage());
        }
    }
    
    // ========================================
    // DELETE - Remove customer
    // ========================================
    public void delete(int id) {
        String sql = "DELETE FROM customers WHERE cust_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();
            System.out.println("[DEBUG] Deleted " + affectedRows + " customer(s)");
            
        } catch (SQLException e) {
            System.err.println("Error deleting customer: " + e.getMessage());
        }
    }
    
    // ========================================
    // HELPER METHOD - Convert ResultSet to Customer object
    // ========================================
    private Customer mapResultSetToCustomer(ResultSet rs) throws SQLException {
        Customer customer = new Customer();
        customer.setCustId(rs.getInt("cust_id"));
        customer.setName(rs.getString("name"));
        customer.setEmail(rs.getString("email"));
        customer.setPhone(rs.getString("phone"));
        customer.setAddress(rs.getString("address"));
        customer.setCreatedAt(rs.getTimestamp("created_at"));
        return customer;
    }
}