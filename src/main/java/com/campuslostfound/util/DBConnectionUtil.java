package com.campuslostfound.util;

import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Component
public class DBConnectionUtil {
    
    private static final String URL = "jdbc:mysql://localhost:3306/campus_lost_found";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "OptimusPrime@66";
    
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found", e);
        }
    }
}