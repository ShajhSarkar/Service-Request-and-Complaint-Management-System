// File: src/com/service/dao/WashingMachineDAO.java
package com.service.dao;

import com.service.db.DatabaseConnection;
import com.service.models.WashingMachine;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WashingMachineDAO {
    
    // CREATE - Add new washing machine
    public int addWashingMachine(WashingMachine machine) throws SQLException {
        String sql = "INSERT INTO washing_machines (model, brand, capacity, serial_number) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, machine.getModel());
            pstmt.setString(2, machine.getBrand());
            pstmt.setDouble(3, machine.getCapacity());
            pstmt.setString(4, machine.getSerialNumber());
            
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return -1;
        }
    }
    
    // READ - Get all washing machines
    public List<WashingMachine> getAllMachines() throws SQLException {
        List<WashingMachine> machines = new ArrayList<>();
        String sql = "SELECT * FROM washing_machines";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                machines.add(createMachineFromResultSet(rs));
            }
        }
        return machines;
    }
    
    // READ - Get machines for a specific customer
    public List<WashingMachine> getCustomerMachines(int custId) throws SQLException {
        List<WashingMachine> machines = new ArrayList<>();
        String sql = """
            SELECT w.* FROM washing_machines w
            JOIN customer_machines cm ON w.machine_id = cm.machine_id
            WHERE cm.cust_id = ?
            """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, custId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                machines.add(createMachineFromResultSet(rs));
            }
        }
        return machines;
    }
    
    // CREATE - Link customer to machine
    public void linkCustomerToMachine(int custId, int machineId, String purchaseDate, String warrantyDate) throws SQLException {
        String sql = "INSERT INTO customer_machines (cust_id, machine_id, purchase_date, warranty_until) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, custId);
            pstmt.setInt(2, machineId);
            pstmt.setString(3, purchaseDate);
            pstmt.setString(4, warrantyDate);
            pstmt.executeUpdate();
        }
    }
    
    // Helper method to create WashingMachine from ResultSet
    private WashingMachine createMachineFromResultSet(ResultSet rs) throws SQLException {
        WashingMachine machine = new WashingMachine();
        machine.setMachineId(rs.getInt("machine_id"));
        machine.setModel(rs.getString("model"));
        machine.setBrand(rs.getString("brand"));
        machine.setCapacity(rs.getDouble("capacity"));
        machine.setSerialNumber(rs.getString("serial_number"));
        return machine;
    }
}