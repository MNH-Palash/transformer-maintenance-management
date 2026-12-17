package com.palash.tmlm.dao;

import com.palash.tmlm.db.Database;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LoadReadingDao {
    public void add(long transformerId, Date readingDate, double loadKw,
                    Double voltage, String notes) throws SQLException {
        String sql = "INSERT INTO load_readings(transformer_id,reading_date,load_kw,voltage_v,notes) VALUES(?,?,?,?,?)";
        try (Connection c = Database.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, transformerId);
            p.setDate(2, readingDate);
            p.setDouble(3, loadKw);
            if (voltage == null) p.setNull(4, java.sql.Types.DECIMAL);
            else p.setDouble(4, voltage);
            p.setString(5, notes);
            p.executeUpdate();
        }
    }
}
