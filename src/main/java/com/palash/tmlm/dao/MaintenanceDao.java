package com.palash.tmlm.dao;

import com.palash.tmlm.db.Database;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MaintenanceDao {
    public void add(long transformerId, Date maintenanceDate, String type,
                    String description, String performedBy, Date nextDueDate) throws SQLException {
        String sql = "INSERT INTO maintenance_records(transformer_id,maintenance_date,maintenance_type,description,performed_by,next_due_date) VALUES(?,?,?,?,?,?)";
        try (Connection c = Database.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, transformerId);
            p.setDate(2, maintenanceDate);
            p.setString(3, type);
            p.setString(4, description);
            p.setString(5, performedBy);
            p.setDate(6, nextDueDate);
            p.executeUpdate();
        }
    }
}
