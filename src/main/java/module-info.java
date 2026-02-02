module com.example.loginusuario {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.loginusuario to javafx.fxml;
    exports com.example.loginusuario;
}