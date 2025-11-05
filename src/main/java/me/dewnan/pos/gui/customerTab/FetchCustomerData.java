package me.dewnan.pos.gui.customerTab;

import me.dewnan.pos.db.DatabaseHandler;
import me.dewnan.pos.model.Customer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FetchCustomerData {
    public static ObservableList<Customer> getAllCustomers(){
        ObservableList<Customer> customerList = FXCollections.observableArrayList();
        String getCustomerQuery = "SELECT * FROM customers";

        // Connect to the db and execute the query
        try (Connection conn = DatabaseHandler.connect()) {
            if (conn == null) {
                throw new AssertionError();
            }
            try (PreparedStatement query = conn.prepareStatement(getCustomerQuery);
                 ResultSet result = query.executeQuery()) {

                // Add each customer data to a list
                while(result.next()) {
                    customerList.add(new Customer(
                            result.getInt("nic"),
                            result.getString("name"),
                            result.getString("address"),
                            result.getInt("contactNumber")));
                    System.out.println("Customer Name from DB: "+result.getString("name")); // Debug Print
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return customerList;
    }
}