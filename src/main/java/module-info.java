module com.example.javafx_automycka {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.javafx_automycka to javafx.fxml;
    exports com.example.javafx_automycka;
}