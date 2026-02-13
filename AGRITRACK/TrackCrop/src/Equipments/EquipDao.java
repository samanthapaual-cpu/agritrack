package Equipments;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipDao {

    private final Connection conn;

    public EquipDao() throws ClassNotFoundException, SQLException {
        // Adjust DB URL, username, password
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cropmanagement", "root", "2006");
    }

    public boolean insertEquipment(EquipModel eq) throws SQLException {
        String sql = "INSERT INTO equipment (name, quantity, status, user_id) VALUES (?, ?, ?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, eq.getName());
            ps.setInt(2, eq.getQuantity());
            ps.setString(3, eq.getStatus());
            ps.setInt(4, eq.getUserId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateEquipment(EquipModel eq) throws SQLException {
        String sql = "UPDATE equipment SET name=?, quantity=?, status=? WHERE id=? AND user_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, eq.getName());
            ps.setInt(2, eq.getQuantity());
            ps.setString(3, eq.getStatus());
            ps.setInt(4, eq.getId());
            ps.setInt(5, eq.getUserId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteEquipment(int id, int userId) throws SQLException {
        String sql = "DELETE FROM equipment WHERE id=? AND user_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<EquipModel> getAllEquipment(int userId) throws SQLException {
        List<EquipModel> list = new ArrayList<>();
        String sql = "SELECT * FROM equipment WHERE user_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
           ps.setInt(1, userId);
           try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                EquipModel eq = new EquipModel(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("quantity"),
                        rs.getString("status"),
                        userId
                );
                list.add(eq);
            }
        }
        return list;
        }

 }
}