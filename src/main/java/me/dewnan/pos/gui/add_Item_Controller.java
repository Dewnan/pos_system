package me.dewnan.pos.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import me.dewnan.pos.model.ProductManager;

public class add_Item_Controller {

    @FXML private TextField id_Field;
    @FXML private TextField name_Field;
    @FXML private TextField price_Field;
    @FXML private TextField quantity_Field;

    @FXML
    private void handle_Add(ActionEvent event){

        String name = name_Field.getText();
        String price_string = price_Field.getText();
        String quantity_String = quantity_Field.getText();

        if (name.isEmpty() || price_string.isEmpty() || quantity_String.isEmpty()) {
            show_Alert("Error","Fill in all the Information");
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
                show_Alert("Error", "Error in String to int convertor.");
            }
            ProductManager pm = new ProductManager();
            pm.addProduct(name,price,quantity);
            show_Alert("Success", name + " added Complete.");
        }

    }

    @FXML
    private void handle_Cancel_Button(ActionEvent event){
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    public void show_Alert(String title, String messege){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(messege);
        alert.showAndWait();
    }
}
