package me.dewnan.pos.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import me.dewnan.pos.model.CustomerManager;

public class add_Customer_Controller {
    @FXML private TextField name_Field;
    @FXML private TextField nic_Field;
    @FXML private TextField address_Field;
    @FXML private TextField contact_Field;

    @FXML
    private void handle_Add(ActionEvent event){

        String name = name_Field.getText();
        String nic_String = nic_Field.getText();
        String address = address_Field.getText();
        String contact_String = contact_Field.getText();

        if (name.isEmpty() || nic_String.isEmpty() || address.isEmpty() || contact_String.isEmpty()) {
            show_Alert("Error!: ","Fill in all the Information");
        } else {
            // Debug info (might remove later)
            System.out.println("----------------------------------------");
            System.out.println("Name: " + name);
            System.out.println("NIC: "+nic_String);
            System.out.println("Address: "+address);
            System.out.println("contact: "+contact_String);
            System.out.println('\n');

            int nic =0 ;
            int contact = 0;

            try {
                nic = Integer.parseInt(nic_String);
                contact = Integer.parseInt(contact_String);
            } catch (NumberFormatException e) {
                show_Alert("Error", "Error in String to int convertor.");
            }
            CustomerManager cm = new CustomerManager();
            cm.addCustomer(name, nic,address, contact);
            show_Alert("Success", name + " added Complete.");
        }

    }

    public void show_Alert(String title, String messege){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(messege);
        alert.showAndWait();
    }

    @FXML
    private void handle_Cancel_Button(ActionEvent event){
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
