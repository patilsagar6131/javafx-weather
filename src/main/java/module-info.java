module com.javafx.weather {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;
    requires javafx.graphics;

    opens com.javafx.weather to javafx.fxml;

    exports com.javafx.weather;

}
