package me.dewnan.pos.gui;

import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Modality;
import javafx.stage.Stage;
import me.dewnan.pos.gui.customerTab.CustomerTabController;

public class AppController {

    public static void openWindow(String fxmlFile, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(AppController.class.getResource(fxmlFile));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle(title);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void show_Alert(String title, String context ,String messege){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(context);
        alert.setContentText(messege);
        alert.showAndWait();
    }
}