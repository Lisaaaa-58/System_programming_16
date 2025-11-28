module com.example.obfuskator {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.obfuskator to javafx.fxml;
    exports com.example.obfuskator;
}