package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    
    // Database Configuration - Update these if your MySQL setup is different!
    private static final String URL = "jdbc:mysql://localhost:3306/GenomicAnalyzerDB?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    
    // Default username for local MySQL (like XAMPP or WAMP) is usually 'root'
    private static final String USER = "root"; 
    
    // REPLACE "YOUR_PASSWORD" WITH YOUR ACTUAL MYSQL WORKBENCH PASSWORD
    private static final String PASSWORD = "electronic@4546"; 

    // A static method so we can call it anywhere without creating an object
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // ADVANCED SAFETY CHECK: Explicitly load the driver. 
            // This prevents silent failures if the pom.xml dependency gets deleted.
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // This line officially attempts to log into your MySQL server
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connection to MySQL successful!");
            
        } catch (ClassNotFoundException e) {
            // If the MySQL driver is missing from pom.xml, it gets caught right here!
            System.out.println("CRITICAL ERROR: MySQL Driver not found! Your pom.xml is missing the mysql-connector-j dependency.");
            e.printStackTrace();
        } catch (SQLException e) {
            // If it fails (wrong password, server off), Java catches the error here
            System.out.println("Database connection failed. Please check your server and credentials.");
            e.printStackTrace(); 
        }
        return connection;
    }
}