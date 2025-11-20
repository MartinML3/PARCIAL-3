package co.edu.poli.parcial.vista;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) {
        try {
            AnchorPane root = FXMLLoader.load(
                    App.class.getResource("/co/edu/poli/parcial/vista/formulario.fxml")
            );

            scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Gestión de Obras de Arte");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error al cargar el formulario FXML: " + e.getMessage());
        }
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource("/co/edu/poli/parcial/vista/" + fxml + ".fxml")
        );
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}
