module com.javafx.weather {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.javafx.weather to javafx.fxml;
    exports com.javafx.weather;
}
