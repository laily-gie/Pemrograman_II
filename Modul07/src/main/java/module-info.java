module com.example.Modul07 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.modul07.controller to javafx.fxml;
    opens com.example.modul07.model to javafx.base;
    opens com.example.modul07 to javafx.fxml;

    exports com.example.modul07;
}