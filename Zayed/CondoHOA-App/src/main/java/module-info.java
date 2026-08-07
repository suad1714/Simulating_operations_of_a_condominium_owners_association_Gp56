module condo.hoaapp {

    requires javafx.controls;
    requires javafx.fxml;

    opens condo.hoaapp to javafx.fxml;

    exports condo.hoaapp;
}