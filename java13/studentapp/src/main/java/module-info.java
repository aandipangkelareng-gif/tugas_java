module org.example.studentapp {

    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.studentapp to javafx.fxml;
    opens org.example.studentapp.controller to javafx.fxml;
    opens org.example.studentapp.model to javafx.fxml;

    exports org.example.studentapp;
    exports org.example.studentapp.controller;
}
