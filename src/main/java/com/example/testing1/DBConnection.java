package com.example.testing1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection connect() {
        try {
            // CRITICAL: Replace "your_password" with the actual master password you set when installing PostgreSQL!
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/studentdb",
                    "postgres",
                    "May1305AKO!"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}