package com.example.skeletonsgame.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.skeletonsgame.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Automatyczne przejście do ekranu logowania
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        finish(); // Zamknij MainActivity po przejściu
    }
}