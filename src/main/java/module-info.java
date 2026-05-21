module com.example.cadastro {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.cadastro to javafx.fxml;
    exports com.example.cadastro;

    opens com.example.cadastro.controller to javafx.fxml;
    exports com.example.cadastro.controller;
}