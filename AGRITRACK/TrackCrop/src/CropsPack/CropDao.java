package CropsPack;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CropDao {


private static final String URL = "jdbc:mysql://localhost:3306/cropmanagement?useSSL=false&serverTimezone=UTC";
private static final String USER = "root";
private static final String PASS = "2006";

public Connection getConnection() throws SQLException, ClassNotFoundException {
    Class.forName("com.mysql.cj.jdbc.Driver");
    return DriverManager.getConnection(URL, USER, PASS);
}

// Fetch all crops for a given user
public List<CropModel> getAllCrops(int userId) throws SQLException, ClassNotFoundException {
    List<CropModel> crops = new ArrayList<>();
    String query = "SELECT * FROM crops WHERE user_id = ?";
    try (Connection conn = getConnection();
         PreparedStatement pst = conn.prepareStatement(query)) {
        pst.setInt(1, userId);
        try (ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                crops.add(new CropModel(
                    rs.getInt("crop_id"),
                    rs.getInt("user_id"),
                    rs.getString("crop_name"),
                    rs.getString("crop_type"),
                    rs.getInt("quantity"),
                    rs.getDate("date_planted"),
                    rs.getDate("dateHarvest"),
                    rs.getString("status")
                ));
            }
        }
    }
    return crops;
}

// Insert a new crop
public boolean insertCrop(CropModel crop) {
    String query = "INSERT INTO crops (crop_name, crop_type, quantity, date_planted, dateHarvest, status, user_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
    try (Connection conn = getConnection();
         PreparedStatement pst = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

        pst.setString(1, crop.getName());
        pst.setString(2, crop.getType());
        pst.setInt(3, crop.getQuantity());
        pst.setDate(4, crop.getDatePlanted());
        pst.setDate(5, crop.getDateHarvest());
        pst.setString(6, crop.getStatus());
        pst.setInt(7, crop.getUserId());

        int rowsInserted = pst.executeUpdate();
        if (rowsInserted > 0) {
            try (ResultSet rs = pst.getGeneratedKeys()) {
                if (rs.next()) {
                    crop.setId(rs.getInt(1)); // set generated crop_id
                }
            }
            return true;
        }
        return false;
    } catch (SQLException | ClassNotFoundException e) {
        return false;
    }
}

// Update an existing crop
public boolean updateCrop(CropModel crop) {
    String query = "UPDATE crops SET crop_name=?, crop_type=?, quantity=?, date_planted=?, dateHarvest=?, status=? WHERE crop_id=? AND user_id=?";
    try (Connection conn = getConnection();
         PreparedStatement pst = conn.prepareStatement(query)) {

        pst.setString(1, crop.getName());
        pst.setString(2, crop.getType());
        pst.setInt(3, crop.getQuantity());
        pst.setDate(4, crop.getDatePlanted());
        pst.setDate(5, crop.getDateHarvest());
        pst.setString(6, crop.getStatus());
        pst.setInt(7, crop.getId());
        pst.setInt(8, crop.getUserId());

        int rowsUpdated = pst.executeUpdate();
        return rowsUpdated > 0;
    } catch (SQLException | ClassNotFoundException e) {
        return false;
    }
}

// Delete a crop
public boolean deleteCrop(int cropId, int userId) {
    String query = "DELETE FROM crops WHERE crop_id=? AND user_id=?";
    try (Connection conn = getConnection();
         PreparedStatement pst = conn.prepareStatement(query)) {
        pst.setInt(1, cropId);
        pst.setInt(2, userId);
        int rowsDeleted = pst.executeUpdate();
        return rowsDeleted > 0;
    } catch (SQLException | ClassNotFoundException e) {
        return false;
    }
}

}