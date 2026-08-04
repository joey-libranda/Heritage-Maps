package com.example.heritagemaps;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Sign Out button
        Button btnSignOut = findViewById(R.id.btn_sign_out);
        btnSignOut.setOnClickListener(v -> {
            Intent intent = new Intent(this, AuthLandingActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        // Place cards
        int[] cardIds = {
                R.id.card_place1, R.id.card_place2, R.id.card_place3,
                R.id.card_place4, R.id.card_place5, R.id.card_place6,
                R.id.card_place7, R.id.card_place8, R.id.card_place9,
                R.id.card_place10
        };

        for (int i = 0; i < cardIds.length; i++) {
            final int placeId = i + 1;
            findViewById(cardIds[i]).setOnClickListener(v -> {
                Intent intent = new Intent(this, PlaceDetailActivity.class);
                intent.putExtra("place_id", placeId);
                startActivity(intent);
            });
        }
    }
}