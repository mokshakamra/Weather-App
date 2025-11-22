package com.example.weatherapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText cityInput;
    private Button searchButton;

    // Key to pass city name to next activity
    public static final String EXTRA_CITY_NAME = "com.example.weatherapp.CITY_NAME";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Apply system bar padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        cityInput = findViewById(R.id.city_input);
        searchButton = findViewById(R.id.search_button);

        // Set button click
        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cityName = cityInput.getText().toString().trim();

                if (cityName.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter a city name.", Toast.LENGTH_SHORT).show();
                } else {
                    navigateToDetails(cityName);
                }
            }
        });
    }

    // Start DetailActivity with city name
    private void navigateToDetails(String cityName) {
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra(EXTRA_CITY_NAME, cityName);
        startActivity(intent);
    }
}
