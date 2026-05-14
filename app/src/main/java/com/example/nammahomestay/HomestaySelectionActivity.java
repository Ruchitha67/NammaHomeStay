package com.example.nammahomestay;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class HomestaySelectionActivity extends AppCompatActivity {

    LinearLayout card1, card2, card3, card4, card5;
    String menu, places;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homestay_selection);

        menu = getIntent().getStringExtra("MENU");
        places = getIntent().getStringExtra("PLACES");

        card1 = findViewById(R.id.card1);
        card2 = findViewById(R.id.card2);
        card3 = findViewById(R.id.card3);
        card4 = findViewById(R.id.card4);
        card5 = findViewById(R.id.card5);

        openDetails(card1);
        openDetails(card2);
        openDetails(card3);
        openDetails(card4);
        openDetails(card5);
    }

    private void openDetails(LinearLayout card) {
        card.setOnClickListener(v -> {
            Intent intent = new Intent(HomestaySelectionActivity.this, HomeDetailsActivity.class);
            intent.putExtra("MENU", menu);
            intent.putExtra("PLACES", places);
            startActivity(intent);
        });
    }
}