package com.example.nammahomestay;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class HomeDetailsActivity extends AppCompatActivity {

    Button btnFood, btnPlaces, btnCall, btnMessage, btnBook;
    String menuText, placesText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_details);

        btnFood = findViewById(R.id.btnFood);
        btnPlaces = findViewById(R.id.btnPlaces);
        btnCall = findViewById(R.id.btnCall);
        btnMessage = findViewById(R.id.btnMessage);
        btnBook = findViewById(R.id.btnBook);

        menuText = getIntent().getStringExtra("MENU");
        placesText = getIntent().getStringExtra("PLACES");

        if (menuText == null || menuText.trim().isEmpty()) {
            menuText = "Akki Rotti, Neer Dosa, Bamboo Shoot Curry";
        }

        if (placesText == null || placesText.trim().isEmpty()) {
            placesText = "Mullayanagiri, Hebbe Falls, Coffee Estate";
        }

        btnFood.setOnClickListener(v -> {
            String food = "Today's Menu:\n• " + menuText.replace(",", "\n• ");
            Toast.makeText(this, food, Toast.LENGTH_LONG).show();
        });

        btnPlaces.setOnClickListener(v -> {
            String places = "Nearby Places:\n• " + placesText.replace(",", "\n• ");
            Toast.makeText(this, places, Toast.LENGTH_LONG).show();
        });

        btnCall.setOnClickListener(v -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:9380096479"));
            startActivity(callIntent);
        });

        btnMessage.setOnClickListener(v -> {
            Intent smsIntent = new Intent(Intent.ACTION_VIEW);
            smsIntent.setData(Uri.parse("sms:9380096479"));
            startActivity(smsIntent);
        });

        btnBook.setOnClickListener(v -> {
            Intent intent = new Intent(HomeDetailsActivity.this, BookingsActivity.class);
            startActivity(intent);
        });
    }
}