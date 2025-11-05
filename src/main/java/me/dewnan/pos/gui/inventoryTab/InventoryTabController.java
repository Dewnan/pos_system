package me.dewnan.pos.gui.inventoryTab;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import me.dewnan.pos.gui.AppController;
import me.dewnan.pos.model.Product;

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
}
