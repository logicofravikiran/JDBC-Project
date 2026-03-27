package com.example;

// import java.beans.Statement;
import java.sql.*;

public class JDBC_DAO {
    public static void main(String[] args) throws Exception {
        CustomerDAO dao = new CustomerDAO();
        Customer c1 = dao.getCustomer(6);

        System.out.println("Id:- " + c1.customer_id);
        System.out.println("Name:- " + c1.first_name + "_" + c1.last_name);
        System.out.println("Country:- " + c1.first_name);
        System.out.println("score:- " + c1.score);
    }
}

class Customer {
    int customer_id;
    String first_name;
    String last_name;
    String country;
    int score;
    String cust_phone;
}

class CustomerDAO {
    public Customer getCustomer(int customer_id) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/db_sql_tutorial";
        String user = "root";
        String password = "R@vi824748";
        String query = "SELECT * FROM customers WHERE customer_id = " + customer_id;
        Connection con = DriverManager.getConnection(url, user, password);
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        // while (rs.next()) {
        // System.out.println(rs.getString("first_name"));
        // }
        rs.next();
        Customer c = new Customer();
        c.customer_id = rs.getInt("customer_id");
        c.first_name = rs.getString("first_name");
        c.last_name = rs.getString("last_name");
        c.country = rs.getString("country");
        c.score = rs.getInt("score");
        c.cust_phone = rs.getString("cust_phone");
        stmt.close();
        rs.close();
        return c;

    }
}
