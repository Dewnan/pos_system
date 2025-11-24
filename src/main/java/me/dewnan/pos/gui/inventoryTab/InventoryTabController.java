package me.dewnan.pos.gui.inventoryTab;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import me.dewnan.pos.gui.AppController;
import me.dewnan.pos.model.Product;
import me.dewnan.pos.model.ProductManager;

public class InventoryTabController {

    @FXML private TableView <Product> inventoryTable;
    @FXML private TableColumn <Product, Integer> invProductIdCol;
    @FXML private TableColumn <Product, String> invProductNameCol;
    @FXML private TableColumn <Product, Double> invPriceCol;
    @FXML private TableColumn <Product, Integer> invQuantityCol;

    public void inventoryTableInitialize() {
        invProductIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        invProductNameCol.setCellValueFactory(new PropertyValueFactory<>("prod_name"));
        invPriceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        invQuantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        ObservableList<Product> productList = FetchProductsData.getAllProducts();
        inventoryTable.setItems(productList);
    }

    @FXML
    private void open_add_Product_Window() {
        AppController.openWindow("/add_Product_Popup.fxml", "Add Product");
    }

    @FXML private TextField name_Field;
    @FXML private TextField price_Field;
    @FXML private TextField quantity_Field;

    @FXML
    private void handle_Add(ActionEvent event){

        String name = name_Field.getText();
        String price_string = price_Field.getText();
        String quantity_String = quantity_Field.getText();

        if (name.isEmpty() || price_string.isEmpty() || quantity_String.isEmpty()) {
            AppController.show_Alert("Error", "Missing Fields or Invalid data.","Fill in all the Information");
        } else {
            // Debug info (might remove later)
            System.out.println("----------------------------------------");
            System.out.println("Name: "+name);
            System.out.println("Price: "+ price_string);
            System.out.println("contact: "+quantity_String);
            System.out.println('\n');

            double price = 0;
            int quantity = 0;

            try {
                price = Double.parseDouble(price_string);
                quantity = Integer.parseInt(quantity_String);
            } catch (NumberFormatException e) {
                AppController.show_Alert("Error","Error in String to int convertor." ,"Error in String to int convertor.");
            }
            ProductManager pm = new ProductManager();
            pm.addProduct(name,price,quantity);
            AppController.show_Alert("Success", "Detailes updated.",name + " added Complete.");
        }
    }

    @FXML
    private void handle_Cancel_Button(ActionEvent event){
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

}
