package com.javafx.weather.model;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import com.javafx.weather.service.WeatherResponse;

public class WeatherViewModel {
    private final WeatherResponse data;

    public WeatherViewModel(WeatherResponse data) {
        this.data = data;
    }

    public String getCity() {
        return data.getName();
    }

    public String getDeg() {
        return String.format("%d°", (int) Math.round(data.getWind().getDeg()));
    }

    public String getDescription() {
        return data.getWeather().get(0).getDescription();
    }

    public String getFeelsLike() {
        return String.format("%.1f°C", data.getMain().getFeels_like());
    }

    public String getGoundLevel() {
        return String.format("%.1hPa", data.getMain().getGrnd_level());
    }

    public String getSeaLevel() {
        return String.format("%.1hPa", data.getMain().getSea_level());
    }

    public String getHumidity() {
        return String.format("%.1%", data.getMain().getHumidity());
    }

    public String getLatitude() {
        return Double.toString(data.getCoord().getLat());
    }

    public String getLongitude() {
        return Double.toString(data.getCoord().getLon());
    }

    public String getMaxTemp() {
        return String.format("%.1f°C", data.getMain().getTemp_max());
    }

    public String getMinTemp() {
        return String.format("%.1f°C", data.getMain().getTemp_min());
    }

    public String getSunrise() {
        return formatTime(data.getSys().getSunrise(), data.getTimezone());
    }

    public String getSunset() {
        return formatTime(data.getSys().getSunset(), data.getTimezone());
    }

    public String getTemperature() {
        return String.format("%.1f°C", data.getMain().getTemp());
    }

    public String getVisibility() {
        return data.getVisibility() / 1000 + "km";
    }

    public String getWind() {
        double windspeed = data.getWind().getSpeed() * 3.6;
        return String.format("%.1f km/h %s", windspeed, windDirection());
    }

    private String formatTime(Long timestamp, long timeZoneOffset) {
        long adjusted = timeZoneOffset + timestamp;
        Instant instant = Instant.ofEpochSecond(adjusted);
        return DateTimeFormatter.ofPattern("hh:mm a").withZone(ZoneId.of("UTC")).format(instant);
    }

    public String windDirection() {
        if (data.getWind().getDeg() == 0) {
            return "North";
        }
        if (data.getWind().getDeg() > 0 && data.getWind().getDeg() < 90) {
            return "North-East";
        } else if (data.getWind().getDeg() == 90) {
            return "East";
        } else if (data.getWind().getDeg() > 90 && data.getWind().getDeg() < 180) {
            return "South-East";
        } else if (data.getWind().getDeg() == 180) {
            return "South";
        } else if (data.getWind().getDeg() >= 180 && data.getWind().getDeg() < 270) {
            return "South-West";
        } else if (data.getWind().getDeg() == 270) {
            return "West";
        } else {
            return "North-West";
        }
    }

}
