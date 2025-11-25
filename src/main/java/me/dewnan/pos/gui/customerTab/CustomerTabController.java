package me.dewnan.pos.gui.customerTab;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import me.dewnan.pos.gui.AppController;
import me.dewnan.pos.model.Customer;
import me.dewnan.pos.model.CustomerManager;

public class CustomerTabController {

    // Customer Table Control Area.
    @FXML private TableView <Customer> customersTable;
    @FXML private TableColumn <Customer, Integer> custNicCol;
    @FXML private TableColumn <Customer, String> custNameCol;
    @FXML private TableColumn <Customer, String> custAddressCol;
    @FXML private TableColumn <Customer, Integer> custContactCol;

    ObservableList<Customer> customerList;

    public void customerTableInitialize(){
        System.out.println("Refresh Function Triggered. \n");
        custNicCol.setCellValueFactory(new PropertyValueFactory<>("nic"));
        custNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        custAddressCol.setCellValueFactory(new PropertyValueFactory<>("address"));
        custContactCol.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));

        customerList = FetchCustomerData.getAllCustomers();

        // Display all the Customers at once.
        customersTable.setItems(customerList);
        // Live update the table with search field changes.
        customerSearchField.textProperty().addListener((obs, oldText, newText) -> searchCustomer());
    }

    // TODO: Implement search function for customer here.
    @FXML private TextField customerSearchField;

    public void searchCustomer(){
        System.out.println("Search Function Triggered. \n");
        // TODO Fix this method, below line will infinitely trigger the search method.
        String seatchText = customerSearchField.getText().toLowerCase();

        ObservableList<Customer> filterdList = FXCollections.observableArrayList(); // to store filtered customer data

        for (Customer currentCustomer : customerList) {
            if (String.valueOf(currentCustomer.getNic()).contains(seatchText) ||
                    currentCustomer.getName().toLowerCase().contains(seatchText) ||
                    String.valueOf(currentCustomer.getContactNumber()).contains(seatchText)) {
                filterdList.add(currentCustomer);
            }
        }
        customersTable.setItems(filterdList);
    }

    @FXML
    private void open_add_Customer_Window() {
        AppController.openWindow("/add_Customer_Popup.fxml", "Add Customer");
    }


    // Handle input fields in popup and add data to DB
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

        // Chekc for Empty Fields
        if (name.isEmpty() || nic_String.isEmpty() || address.isEmpty() || contact_String.isEmpty()) {
            AppController.show_Alert("Error","Inserted data is not valid or Empty Fields.","Fill in all the Information");
        } else {
            // Debug info (remove later)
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
                AppController.show_Alert("Error", "Error Occur in data type conversion", String.valueOf(e));
            }
            CustomerManager cm = new CustomerManager();
            cm.addCustomer(name, nic,address, contact);
            AppController.show_Alert("Success", "Data Added to the Database.",name + " added Complete.");
        }
    }

    @FXML
    private void handle_Cancel_Button(ActionEvent event){
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }


}