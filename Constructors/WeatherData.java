package Constructors;

import java.util.*;

class WData {
    
    String city;
    double temperature;
    double humidity;

    WData(String city) {
        this.city = city;
        simulateWeatherAPI();
        System.out.println("Fetched weather data for: " + city);
    }

  
     void simulateWeatherAPI() {
        Random rand = new Random();
       
        temperature = 15 + (40 - 15) * rand.nextDouble();
        humidity = 30 + (90 - 30) * rand.nextDouble();
    }

    void displayWeather() {
        System.out.printf("City: %-10s | Temperature: %.2f°C | Humidity: %.2f%%\n",
                          city, temperature, humidity);
    }
}

public class WeatherData {
    public static void main(String[] args) {
    
        WData w1 = new WData("Tirupati");
        WData w2 = new WData("Hyderabad");
        WData w3 = new WData("Chennai");
        WData w4 = new WData("Bangalore");
        WData w5 = new WData("Pondicherry");

        System.out.println("--- Weather Report ---");
        w1.displayWeather();
        w2.displayWeather();
        w3.displayWeather();
        w4.displayWeather();
        w5.displayWeather();
    }
}
