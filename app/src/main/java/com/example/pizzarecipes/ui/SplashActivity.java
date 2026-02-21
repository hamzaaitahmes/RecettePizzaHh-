package com.example.pizzarecipes.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzarecipes.R;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Handler pour attendre 2 secondes (méthode recommandée)
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Démarrer l'activité de liste
                Intent intent = new Intent(SplashActivity.this, ListPizzaActivity.class);
                startActivity(intent);
                finish(); // Fermer le SplashScreen
            }
        }, 2000); // 2000 millisecondes = 2 secondes
    }
}