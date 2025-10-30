package com.example;

import java.sql.*;

public class PartA_EmployeeFetch {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/java_jdbc";
        String user = "root";
        String password = ""; // leave empty if no MySQL password, otherwise put yours

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // Create a statement
            Statement stmt = con.createStatement();

            // Execute query
            ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");

            System.out.println("---- Employee Table ----");
            while (rs.next()) {
                int id = rs.getInt("EmpID");
                String name = rs.getString("Name");
                double salary = rs.getDouble("Salary");
                System.out.println(id + " | " + name + " | " + salary);
            }

            // Close connection
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
