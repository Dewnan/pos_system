package me.dewnan.pos.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import me.dewnan.pos.db.DatabaseHandler;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/app.fxml"));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("POS System");
        stage.show();
    }

    public static void main(String[] args) {
        DatabaseHandler.initialize();
        launch();
    }
}
