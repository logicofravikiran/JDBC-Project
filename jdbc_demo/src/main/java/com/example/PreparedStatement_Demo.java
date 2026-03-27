package com.example;

import java.sql.*;
//Prepared Statement is used to give dynamic input to query and then the desired results

public class PreparedStatement_Demo {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/db_sql_tutorial";
        String userName = "root";
        String pass = "R@vi824748";
        String country = "USA";
        String query = "SELECT * FROM customers WHERE country = ?";

        Class.forName("com.mysql.cj.jdbc.Driver"); // 2. Load and register the driver

        Connection con = DriverManager.getConnection(url, userName, pass); // 3. Creation and establishment of
                                                                           // connection

        PreparedStatement pr = con.prepareStatement(query);
        pr.setString(1, country);

        pr.executeQuery();

        ResultSet rs = pr.executeQuery();

        while (rs.next()) {
            String userData = rs.getInt(1) + ". " + rs.getString(2) + " " + rs.getString(3) + " - "
                    + rs.getString("country");
            System.out.println(userData);
        }
        pr.close();
        con.close(); // 7. Close the connection
    }
}
