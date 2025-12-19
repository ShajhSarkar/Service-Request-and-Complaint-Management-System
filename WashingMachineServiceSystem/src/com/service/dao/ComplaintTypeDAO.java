// File: src/com/service/dao/ComplaintTypeDAO.java
package com.service.dao;

import com.service.db.DatabaseConnection;
import com.service.models.ComplaintType;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComplaintTypeDAO {
    
    // CREATE - Add new complaint type
    public void addComplaintType(ComplaintType type) throws SQLException {
        String sql = "INSERT INTO complaint_types (problem_desc, category) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, type.getProblemDesc());
            pstmt.setString(2, type.getCategory());
            pstmt.executeUpdate();
        }
    }
    
    // READ - Get all complaint types
    public List<ComplaintType> getAllComplaintTypes() throws SQLException {
        List<ComplaintType> types = new ArrayList<>();
        String sql = "SELECT * FROM complaint_types";
        
        try (Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                ComplaintType type = new ComplaintType();
                type.setTypeId(rs.getInt("type_id"));
                type.setProblemDesc(rs.getString("problem_desc"));
                type.setCategory(rs.getString("category"));
                types.add(type);
            }
        }
        return types;
    }
}