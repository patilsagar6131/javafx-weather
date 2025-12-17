package com.javafx.weather.controller;

import com.javafx.weather.model.WeatherViewModel;
import com.javafx.weather.service.WeatherResponse;
import com.javafx.weather.service.WeatherService;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class WeatherAppController {
    private WeatherService service;
    @FXML
    private TextField cityTextField;

    @FXML
    private Label degLabel;

    @FXML
    private Label descriptionLabel;

    @FXML
    private Label feelsLikeLabel;

    @FXML
    private Label groundLabel;

    @FXML
    private Label humidityLabel;

    @FXML
    private Label latLabel;

    @FXML
    private Label longLabel;

    @FXML
    private Label maxTempLabel;

    @FXML
    private Label minTempLabel;

    @FXML
    private Button refreshBtn;

    @FXML
    private Label seaLabel;

    @FXML
    private AnchorPane searchCity;

    @FXML
    private Label sunriseLabel;

    @FXML
    private Label sunsetLabel;

    @FXML
    private Label tempLabel;

    @FXML
    private Label visibilityLabel;

    @FXML
    private Label windLabel;

    @FXML
    void cityInput(KeyEvent event) {

    }

    @FXML
    protected void cityTextEntered(ActionEvent event) {
        String city = cityTextField.getText();
        if (cityTextField.getText() == null || city.isBlank()) {
            // handle with proper validarion error using alert

            return;
        }
        service = new WeatherService();
        WeatherResponse weatherResponse = service.fetchWeather(city).join();
        System.out.println(weatherResponse);
        WeatherViewModel vm = new WeatherViewModel(weatherResponse);
        cityTextField.setText(vm.getCity());
        degLabel.setText(vm.getDeg());
        descriptionLabel.setText(vm.getDescription());
        feelsLikeLabel.setText(vm.getFeelsLike());
        groundLabel.setText(vm.getGoundLevel());
        seaLabel.setText(vm.getSeaLevel());
        humidityLabel.setText(vm.getHumidity());
        latLabel.setText(vm.getLatitude());
        longLabel.setText(vm.getLongitude());
        maxTempLabel.setText(vm.getMaxTemp());
        minTempLabel.setText(vm.getMinTemp());
        sunriseLabel.setText(vm.getSunrise());
        sunsetLabel.setText(vm.getSunset());
        tempLabel.setText(vm.getTemperature());
        visibilityLabel.setText(vm.getVisibility());
        windLabel.setText(vm.getWind());
    }

    @FXML
    void handleRefreshButton(MouseEvent event) {
        service = new WeatherService();
        WeatherResponse weatherResponse = service.fetchWeather(city).join();
        System.out.println(weatherResponse);
        WeatherViewModel vm = new WeatherViewModel(weatherResponse);
        cityTextField.setText(vm.getCity());
        degLabel.setText(vm.getDeg());
        descriptionLabel.setText(vm.getDescription());
        feelsLikeLabel.setText(vm.getFeelsLike());
        groundLabel.setText(vm.getGoundLevel());
        seaLabel.setText(vm.getSeaLevel());
        humidityLabel.setText(vm.getHumidity());
        latLabel.setText(vm.getLatitude());
        longLabel.setText(vm.getLongitude());
        maxTempLabel.setText(vm.getMaxTemp());
        minTempLabel.setText(vm.getMinTemp());
        sunriseLabel.setText(vm.getSunrise());
        sunsetLabel.setText(vm.getSunset());
        tempLabel.setText(vm.getTemperature());
        visibilityLabel.setText(vm.getVisibility());
        windLabel.setText(vm.getWind());
    }

}
