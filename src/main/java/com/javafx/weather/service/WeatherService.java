package com.javafx.weather.service;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.javafx.weather.constants.Constants;

public class WeatherService {
    private final String apiKey;
    private final HttpClient client;
    private static final ObjectMapper MAPPER = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    public WeatherService() {

        this.apiKey = System.getenv("WEATHER_API_KEY");

        this.client = HttpClient.newBuilder().version(HttpClient.Version.HTTP_2).connectTimeout(Duration.ofSeconds(5))
                .build();
    }

    public CompletableFuture<String> fetchByCity(String city) {
        Objects.requireNonNull(city, "city can not be blank");
        if (city.isBlank())
            throw new IllegalArgumentException("City cannot be blank");
        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);
        String url = String.format(Constants.CITY_URL, encodedCity, apiKey);
        URI uri;
        try {
            uri = URI.create(url);
        } catch (IllegalArgumentException ie) {
            throw new RuntimeException("Invalid url" + ie.getMessage(), ie);
        }
        System.out.println(uri);
        final HttpRequest request = HttpRequest.newBuilder().uri(uri).GET().build();

        return client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenApplyAsync(
                response -> {
                    if (response.statusCode() >= 200 && response.statusCode() < 300) {
                        return response.body();
                    } else {
                        System.err.println("You encountered error" + response.statusCode() + " : " + response.body());
                        throw new RuntimeException("API ERROR " + response.statusCode() + " : " + response.body());

                    }
                });
    }

    public WeatherResponse parseWeather(String json) {
        try {
            return MAPPER.readValue(json, WeatherResponse.class);
        } catch (Exception e) {
            throw new Error("Unable to convert to weather response  ", e);
        }
    }

    public CompletableFuture<WeatherResponse> fetchWeather(String city) {
        return fetchByCity(city).thenApply(this::parseWeather);
    }

}