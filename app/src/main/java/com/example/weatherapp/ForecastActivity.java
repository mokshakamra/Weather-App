package com.example.weatherapp;
 // Change this to your package name!

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Toast;

public class ForecastActivity extends AppCompatActivity {

    private TextView forecastTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forecast);

        forecastTitle = findViewById(R.id.forecast_title);

        // 1. Retrieve data passed from DetailActivity
        Intent intent = getIntent();
        if (intent.hasExtra(MainActivity.EXTRA_CITY_NAME)) {
            String cityName = intent.getStringExtra(MainActivity.EXTRA_CITY_NAME);

            // Update the title to be personalized for the city
            forecastTitle.setText("5-Day Forecast for " + cityName);

        } else {
            // Fallback
            Toast.makeText(this, "Error: City forecast data missing.", Toast.LENGTH_LONG).show();
            // Still display the page, but with a generic title
            forecastTitle.setText("5-Day Forecast");
        }
    }
}