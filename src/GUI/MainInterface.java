package GUI;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainInterface extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        //load fxml file and set up stage
        Parent root = FXMLLoader.load(getClass().getResource("GUIFXML.fxml")); //loading FXML file for user interface
        primaryStage.setTitle("Measurement Data Analysis");
        primaryStage.setScene(new Scene(root));
        primaryStage.show(); //displaying application window
    }

    public static void main(String[] args) {
        //launches the application
        launch(args);
    }
}