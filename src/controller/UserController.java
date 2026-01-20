package controller;

import database.DBConnection;
import model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserController {
    
    // This function checks if the username and password exist in the database
    public User authenticate(String username, String password) {
        User user = null; // Start with no user
        try {
            // 1. Get the connection we made earlier
            Connection con = DBConnection.getConnection();
            
            // 2. Prepare a SQL search query
            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            
            // 3. Fill in the '?' with the actual typed username and password
            pst.setString(1, username);
            pst.setString(2, password);
            
            // 4. Run the search
            ResultSet rs = pst.executeQuery();
            
            // 5. If a match is found...
            if (rs.next()) {
                String role = rs.getString("role");
                // Create a new User object with that role
                user = new User(username, role);
            }
            con.close(); // Close the connection
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user; // Return the found user (or null if not found)
    }
    
    // ... keep the existing authenticate method ...

    // NEW: Create User Method (For Manager Only)
    public boolean createUser(String newUsername, String newPassword, String newRole) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, newUsername);
            pst.setString(2, newPassword);
            pst.setString(3, newRole);
            
            int rows = pst.executeUpdate();
            con.close();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}