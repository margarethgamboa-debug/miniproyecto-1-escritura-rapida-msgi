package escrituraRapida;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Main application class for IShowSpeed (Escritura Rápida).
 * Handles the primary stage configuration and FXML loading.
 */
public class IShowSpeedApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Cargamos el archivo FXML
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/escrituraRapida/IShowSpeedView.fxml"));
        Parent root = fxmlLoader.load();

        // Configuramos la escena con el tamaño recomendado
        Scene scene = new Scene(root, 800, 550);

        // Usamos 'stage' que es el nombre del parámetro recibido
        stage.setResizable(false);
        stage.centerOnScreen();
        stage.setTitle("IShowSpeed");
        stage.setScene(scene);
        stage.show();
    }

}