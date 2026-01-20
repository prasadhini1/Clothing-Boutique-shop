/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package database;


import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    
    // This method opens a tunnel to your MySQL database
    public static Connection getConnection() {
        Connection con = null;
        try {
            // 1. Load the MySQL Driver so Java knows how to talk to the DB
            Class.forName("com.mysql.jdbc.Driver");
            
            // 2. Connect to the 'style_stop_68' database using username 'root' (default for XAMPP)
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/style_stop_68", "root", "");
            
        } catch (Exception e) {
            // If connection fails, print the error to the console
            System.out.println("Connection Error: " + e.getMessage());
        }
        return con; // Return the active connection
    }
}
