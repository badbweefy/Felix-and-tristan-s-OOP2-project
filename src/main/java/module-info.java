module com.example.oop2project {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.oop2project to javafx.fxml;
    exports com.example.oop2project;
    exports com.example.oop2project.controllers;
    opens com.example.oop2project.controllers to javafx.fxml;
    exports com.example.oop2project.model;
    opens com.example.oop2project.model to javafx.fxml;
}