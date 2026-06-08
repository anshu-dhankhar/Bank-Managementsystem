package ASimulatorSystem;

import java.sql.*;

public class Conn {
    public Connection c;
    public Statement s;

    public Conn() {
        try {
            // 1. Register the JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 2. Create the Connection to your local database named 'bank'
            c = DriverManager.getConnection("jdbc:mysql:///bank", "root", "12345");
            
            // 3. Create the Statement object to execute SQL queries
            s = c.createStatement();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}