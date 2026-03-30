package com.example;

// import java.beans.Statement;
import java.sql.*;

public class JDBC_DAO {
    public static void main(String[] args) throws Exception {
        CustomerDAO dao = new CustomerDAO();
        try {
            Customer c = new Customer();
            c.customer_id = 45;
            c.first_name = "Rohit";
            c.last_name = "Sharma";
            c.country = "INIDA";
            c.score = 264;
            c.cust_phone = "1010293838";
            dao.addCustomer(c);
            Customer c1 = dao.getCustomer(c.customer_id);
            System.out.println("Id:- " + c1.customer_id);
            System.out.println("Name:- " + c1.first_name + "_" + c1.last_name);
            System.out.println("Country:- " + c1.country);
            System.out.println("score:- " + c1.score);
        } catch (Exception e) {
            System.out.println("No such customer");
        }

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

        try {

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
        } catch (Exception ex) {
            // System.out.println(ex);
        }
        return null;

    }

    public void addCustomer(Customer c) {
        try {
            // Customer c = new Customer();
            String url = "jdbc:mysql://localhost:3306/db_sql_tutorial";
            String userName = "root";
            String password = "R@vi824748";
            Class.forName("com.mysql.cj.jdbc.Driver");

            String query = "INSERT INTO customers VALUES (?,?,?,?,?,?)";
            Connection con = DriverManager.getConnection(url, userName, password);

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, c.customer_id);
            pst.setString(2, c.first_name);
            pst.setString(3, c.last_name);
            pst.setString(4, c.country);
            pst.setInt(5, c.score);
            pst.setString(6, c.cust_phone);

            int count = pst.executeUpdate();
            System.out.println(count + "row/s affected");

        } catch (Exception e) {
            System.out.println("aai ghatli");
        }

    }
}
