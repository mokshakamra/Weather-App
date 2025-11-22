package com.example.weatherapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Random;

public class DetailActivity extends AppCompatActivity {

    private TextView cityNameText, currentTempText, conditionText, humidityText, windSpeedText;
    private Button viewForecastButton;
    private String currentCityName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Initialize views
        cityNameText = findViewById(R.id.city_name_text);
        currentTempText = findViewById(R.id.current_temp_text);
        conditionText = findViewById(R.id.weather_condition_text);
        humidityText = findViewById(R.id.humidity_text);
        windSpeedText = findViewById(R.id.wind_speed_text);
        viewForecastButton = findViewById(R.id.view_forecast_button);

        // Retrieve passed city name
        Intent intent = getIntent();
        if (intent.hasExtra(MainActivity.EXTRA_CITY_NAME)) {

            currentCityName = intent.getStringExtra(MainActivity.EXTRA_CITY_NAME);

            // Show city name
            cityNameText.setText(currentCityName);

            // Display mock weather data
            displayMockWeatherData(currentCityName);

        } else {
            Toast.makeText(this, "Error: No city specified.", Toast.LENGTH_LONG).show();
            finish();
        }

        // Navigate to ForecastActivity
        viewForecastButton.setOnClickListener(v -> {
            Intent forecastIntent = new Intent(DetailActivity.this, ForecastActivity.class);
            forecastIntent.putExtra(MainActivity.EXTRA_CITY_NAME, currentCityName);
            startActivity(forecastIntent);
        });
    }

    // Simulated weather data generator
    private void displayMockWeatherData(String city) {
        Random random = new Random();

        int temp = 20 + city.length() + random.nextInt(5);

        String[] conditions = {"Sunny", "Partly Cloudy", "Rainy", "Foggy"};
        String condition = conditions[random.nextInt(conditions.length)];

        int humidity = 30 + random.nextInt(40);
        int windSpeed = 5 + random.nextInt(15);

        currentTempText.setText(temp + "°C");
        conditionText.setText("Condition: " + condition);
        humidityText.setText("Humidity: " + humidity + "%");
        windSpeedText.setText("Wind: " + windSpeed + " km/h");
    }
}
