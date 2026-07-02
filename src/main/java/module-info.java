module PortionFX {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires java.sql;

    opens com.portion.controllers to javafx.fxml;
    opens com.portion to javafx.fxml;
    opens com.portion.services to javafx.fxml;
    exports com.portion;
    exports com.portion.controllers;
    exports com.portion.services;
}
