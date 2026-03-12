module com.example.escriturarapida {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;


    opens escrituraRapida to javafx.fxml;
    exports escrituraRapida;
}