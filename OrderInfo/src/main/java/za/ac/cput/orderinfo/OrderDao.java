/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.cput.orderinfo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author geoch
 */
public class OrderDao {

    static final String DATABASE_URL = "jdbc:derby://localhost:1527/Northwind";
    static final String usernameDB = "administrator";
    static final String passwordDB = "password";

    public static boolean updateOrder(Order o) {
        Connection connection = null;
        PreparedStatement ps = null;
        boolean success = true;
        int ok;

        String update = "UPDATE ORDERS "
                + "SET CUSTOMERID = ?, EMPLOYEEID = ?, ORDERDATE = ?, REQUIREDDATE = ?, SHIPPEDDATE = ?, SHIPVIA = ?, FREIGHT = ?, SHIPNAME = ?, SHIPADDRESS = ?, SHIPCITY = ? "
                + "WHERE ORDERID = ?";
        try {
            connection = DriverManager.getConnection(DATABASE_URL, usernameDB, passwordDB);
            ps = connection.prepareStatement(update);
            ps.setString(1, o.getCustomerID());
            ps.setString(2, o.getEmployeeID());
            ps.setString(3, o.getOrderDate());
            ps.setString(4, o.getRequiredDate());
            ps.setString(5, o.getShippedDate());
            ps.setString(6, o.getShipVia());
            ps.setString(7, o.getFreight());
            ps.setString(8, o.getShipName());
            ps.setString(9, o.getShipAddress());
            ps.setString(10, o.getShipCity());
            ps.setString(11, o.getOrderID());
            ok = ps.executeUpdate();

            if (ok > 0) {
                JOptionPane.showMessageDialog(null, "You have successfully updated the order");
            } else {
                JOptionPane.showMessageDialog(null, "Could not update the order");
                success = false;
            }

        } catch (SQLException sqlException) {
            JOptionPane.showMessageDialog(null, sqlException);
            success = false;
        }
        return success;
    }
    
    public static boolean deleteOrder(Order o) {
        Connection connection = null;
        PreparedStatement ps = null;
        boolean success = true;
        int ok;

        String delete = "DELETE FROM ORDERS WHERE ORDERID = ?";
        try {
            connection = DriverManager.getConnection(DATABASE_URL, usernameDB, passwordDB);
            ps = connection.prepareStatement(delete);
            ps.setString(1, o.getOrderID());
            ok = ps.executeUpdate();

            if (ok > 0) {
                JOptionPane.showMessageDialog(null, "You have successfully deleted the order");
            } else {
                JOptionPane.showMessageDialog(null, "Could not delete the order");
                success = false;
            }

        } catch (SQLException sqlException) {
            JOptionPane.showMessageDialog(null, sqlException);
            success = false;
        }
        return success;
    }

    public static boolean getOrder(Order o) {
        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        boolean success = true;

        String sql = "SELECT * FROM ORDERS WHERE ORDERID = ?";

        try {
            connection = DriverManager.getConnection(DATABASE_URL, usernameDB, passwordDB);
            ps = connection.prepareStatement(sql);
            ps.setString(1, o.getOrderID());
            rs = ps.executeQuery();

            if (rs.next()) {
                    o.setCustomerID(rs.getString(2));
                    o.setEmployeeID(rs.getString(3));
                    o.setOrderDate(rs.getString(4));
                    o.setRequiredDate(rs.getString(5));
                    o.setShippedDate(rs.getString(6));
                    o.setShipVia(rs.getString(7));
                    o.setFreight(rs.getString(8));
                    o.setShipName(rs.getString(9));
                    o.setShipAddress(rs.getString(10));
                    o.setShipCity(rs.getString(11));
            } else {
                success = false;
                JOptionPane.showMessageDialog(null, "Order ID does not exist", "Invalid input", JOptionPane.ERROR_MESSAGE );
            }
        } catch (SQLException sqlException) {
            JOptionPane.showMessageDialog(null, sqlException);
            success = false;
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException statementException) {
                JOptionPane.showMessageDialog(null, "Error: " + statementException);
                success = false;
            }
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException connectionException) {
                JOptionPane.showMessageDialog(null, "Error: " + connectionException);
                success = false;
            }
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException rsException) {
                JOptionPane.showMessageDialog(null, "Error: " + rsException);
                success = false;
            }
        }
        return success;
    }

}
