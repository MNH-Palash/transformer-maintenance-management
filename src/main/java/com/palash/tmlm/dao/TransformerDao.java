package com.palash.tmlm.dao;

import com.palash.tmlm.db.Database;
import com.palash.tmlm.model.Transformer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransformerDao {
    public void add(String code, String location, double capacity, String manufacturer,
                    Date installationDate, String status) throws SQLException {
        String sql = "INSERT INTO transformers(asset_code,location,capacity_kva,manufacturer,installation_date,status) VALUES(?,?,?,?,?,?)";
        try (Connection c = Database.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, code);
            p.setString(2, location);
            p.setDouble(3, capacity);
            p.setString(4, manufacturer);
            p.setDate(5, installationDate);
            p.setString(6, status);
            p.executeUpdate();
        }
    }

    public List<Transformer> findAll() throws SQLException {
        String sql = "SELECT * FROM transformers ORDER BY id DESC";
        List<Transformer> rows = new ArrayList<>();
        try (Connection c = Database.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {
            while (r.next()) {
                Date d = r.getDate("installation_date");
                rows.add(new Transformer(
                    r.getLong("id"), r.getString("asset_code"), r.getString("location"),
                    r.getBigDecimal("capacity_kva"), r.getString("manufacturer"),
                    d == null ? null : d.toLocalDate(), r.getString("status")));
            }
        }
        return rows;
    }
}
