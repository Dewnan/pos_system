package me.dewnan.pos.gui.inventoryTab;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import me.dewnan.pos.db.DatabaseHandler;
import me.dewnan.pos.model.Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FetchProductsData {
    public static ObservableList<Product> getAllProducts() {
        ObservableList<Product> productList = FXCollections.observableArrayList();
        String getProductQuery = "SELECT * FROM products";

        // Connecting to the db and execute the query
        try (Connection conn = DatabaseHandler.connect()){
            if (conn == null) {
                throw new AssertionError();
            }
            try {
                PreparedStatement query = conn.prepareStatement(getProductQuery);
                ResultSet result = query.executeQuery();

                // Adding each Product details to a list
                while (result.next()) {
                    productList.add(new Product(
                            result.getInt("id"),
                            result.getString("name"),
                            result.getDouble("price"),
                            result.getInt("quantity")));
                    System.out.println("Product Name From DB: "+result.getString("name")); // Debug Print
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return productList;
    }
}
