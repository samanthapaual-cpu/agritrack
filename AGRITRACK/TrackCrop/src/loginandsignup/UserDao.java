/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandsignup;

import java.sql.*;

public class UserDao {
    
    private final Connection conn;

    public UserDao() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cropmanagement", "root", "2006");
    }

    
    public UserModel registerUser(String fullName, String email, String password) {
    UserModel user = null;
    try {
        String query = "INSERT INTO users (full_name, email, password) VALUES (?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
        pst.setString(1, fullName);
        pst.setString(2, email);
        pst.setString(3, password);
        int affectedRows = pst.executeUpdate();

        if (affectedRows > 0) {
            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) {
                int userId = rs.getInt(1);
                user = new UserModel(userId, fullName, email, password);
            }
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return user;
}

    public int getUserId(String username, String password) {
        int userId = -1;
        try {
            String query = "SELECT id FROM users WHERE username=? AND password=?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, username);
            pst.setString(2, password);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                userId = rs.getInt("id");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return userId;
    }

    public UserModel login(String email, String password) {
    UserModel user = null;
    try {
        String query = "SELECT * FROM users WHERE email=? AND password=?";
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setString(1, email);
        pst.setString(2, password);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            int userId = rs.getInt("user_id"); // or "id" depending on your DB
            String fullName = rs.getString("full_name");
            user = new UserModel(userId, fullName, email, password);
        }

        rs.close();
        pst.close();
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return user;
}

    }


