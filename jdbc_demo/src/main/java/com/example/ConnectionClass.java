package com.example;

import java.sql.*; // import the packages

public class ConnectionClass {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/db_sql_tutorial";
        String userName = "root";
        String pass = "R@vi824748";
        String query = "SELECT * FROM customers";

        Class.forName("com.mysql.cj.jdbc.Driver"); // 2. Load and register the driver

        Connection con = DriverManager.getConnection(url, userName, pass); // 3. Creation and establishment of
                                                                           // connection
        Statement stmt = con.createStatement(); // 4. Create a Statement
        ResultSet rs = stmt.executeQuery(query); // 5. Execution of query

        while (rs.next()) {
            String userData = rs.getInt(1) + ":" + rs.getString(2) + "_" + rs.getString(3) + " - " + rs.getString(4)
                    + " --->" + rs.getInt(5);
            System.out.println(userData); // 6. Process the result
        }

        stmt.close();
        con.close(); // 7. Close the connection
    }
}
