package com.weather.model;

public class WeatherResponse {

    private Main main;
    private Weather[] weather;
    private String name;

    public Main getMain() {
        return main;
    }

    public Weather[] getWeather() {
        return weather;
    }

    public String getName() {
        return name;
    }

    // Inner class for "main"
    public static class Main {
        private double temp;
        private int humidity;

        public double getTemp() {
            return temp;
        }

        public int getHumidity() {
            return humidity;
        }
    }

    // Inner class for "weather"
    public static class Weather {
        private String description;

        public String getDescription() {
            return description;
        }
    }
}
