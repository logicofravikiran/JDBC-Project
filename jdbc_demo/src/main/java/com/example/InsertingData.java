package com.example;

import java.sql.*;

public class InsertingData {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/db_sql_tutorial";
        String userName = "root";
        String pass = "R@vi824748";
        String query = "INSERT INTO customers \n" + //
                "VALUES(18,\"Ravikiran\",\"Shinde\",\"INDIA\",10000,7219191919)";

        Class.forName("com.mysql.cj.jdbc.Driver"); // 2. Load and register the driver

        Connection con = DriverManager.getConnection(url, userName, pass); // 3. Creation and establishment of
                                                                           // connection
        Statement stmt = con.createStatement(); // 4. Create a Statement
        int count = stmt.executeUpdate(query);
        System.out.println(count + " row/s affected");

        stmt.close();
        con.close(); // 7. Close the connection
    }
}
