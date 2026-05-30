module com.example.testing1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.dlsc.formsfx;
    requires java.sql; 

    opens com.example.testing1 to javafx.fxml;
    exports com.example.testing1;
}