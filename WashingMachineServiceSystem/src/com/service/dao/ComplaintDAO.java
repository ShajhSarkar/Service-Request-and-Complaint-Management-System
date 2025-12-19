// File: src/com/service/dao/ComplaintDAO.java
package com.service.dao;

import com.service.db.DatabaseConnection;
import com.service.models.Complaint;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComplaintDAO {
    
    // CREATE - Register new complaint
    public int addComplaint(Complaint complaint) throws SQLException {
        String sql = "INSERT INTO complaints (cust_id, machine_id, type_id, description, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, complaint.getCustId());
            pstmt.setInt(2, complaint.getMachineId());
            pstmt.setInt(3, complaint.getTypeId());
            pstmt.setString(4, complaint.getDescription());
            pstmt.setString(5, complaint.getStatus());
            
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return -1;
        }
    }
    
    // READ - Get complaints for a customer
    public List<Complaint> getCustomerComplaints(int custId) throws SQLException {
        List<Complaint> complaints = new ArrayList<>();
        String sql = "SELECT * FROM complaints WHERE cust_id = ? ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, custId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                complaints.add(createComplaintFromResultSet(rs));
            }
        }
        return complaints;
    }
    
    // READ - Get all complaints with details (JOIN)
    public List<Object[]> getAllComplaintsWithDetails() throws SQLException {
        List<Object[]> complaints = new ArrayList<>();
        String sql = """
            SELECT c.complaint_id, cu.name as customer_name, cu.email,
                   w.brand, w.model, ct.problem_desc,
                   c.status, c.created_at
            FROM complaints c
            JOIN customers cu ON c.cust_id = cu.cust_id
            JOIN washing_machines w ON c.machine_id = w.machine_id
            JOIN complaint_types ct ON c.type_id = ct.type_id
            ORDER BY c.created_at DESC
            """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Object[] complaintData = new Object[8];
                complaintData[0] = rs.getInt("complaint_id");
                complaintData[1] = rs.getString("customer_name");
                complaintData[2] = rs.getString("email");
                complaintData[3] = rs.getString("brand");
                complaintData[4] = rs.getString("model");
                complaintData[5] = rs.getString("problem_desc");
                complaintData[6] = rs.getString("status");
                complaintData[7] = rs.getTimestamp("created_at");
                complaints.add(complaintData);
            }
        }
        return complaints;
    }
    
    // UPDATE - Update complaint status
    public void updateComplaintStatus(int complaintId, String status) throws SQLException {
        String sql = "UPDATE complaints SET status = ? WHERE complaint_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            pstmt.setInt(2, complaintId);
            pstmt.executeUpdate();
        }
    }
    
    // Helper method to create Complaint from ResultSet
    private Complaint createComplaintFromResultSet(ResultSet rs) throws SQLException {
        Complaint complaint = new Complaint();
        complaint.setComplaintId(rs.getInt("complaint_id"));
        complaint.setCustId(rs.getInt("cust_id"));
        complaint.setMachineId(rs.getInt("machine_id"));
        complaint.setTypeId(rs.getInt("type_id"));
        complaint.setDescription(rs.getString("description"));
        complaint.setStatus(rs.getString("status"));
        complaint.setCreatedAt(rs.getTimestamp("created_at"));
        return complaint;
    }
}