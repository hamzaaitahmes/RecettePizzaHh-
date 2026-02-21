package com.example.pizzarecipes.ui;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.PizzaH;
import com.example.pizzarecipes.service.PizzaHService;

public class PizzaDetailActivity extends AppCompatActivity {

    private ImageView imgPizza;
    private TextView tvTitle, tvMeta, tvIngredients, tvDesc, tvSteps;
    private PizzaHService pizzaHService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pizza_detail);

        // Initialiser les vues
        imgPizza = findViewById(R.id.img);
        tvTitle = findViewById(R.id.title);
        tvMeta = findViewById(R.id.meta);
        tvIngredients = findViewById(R.id.ingredients);
        tvDesc = findViewById(R.id.desc);
        tvSteps = findViewById(R.id.steps);

        // Récupérer le service
        pizzaHService = PizzaHService.getInstance();

        // Récupérer l'ID de la pizza
        long pizzaId = getIntent().getLongExtra("pizza_id", -1);

        // Trouver la pizza
        PizzaH pizza = pizzaHService.findById(pizzaId);

        // Afficher les détails
        if (pizza != null) {
            imgPizza.setImageResource(pizza.getImageRes());
            tvTitle.setText(pizza.getNom());
            tvMeta.setText(pizza.getDuree() + " | " + pizza.getPrix() + " €");
            tvIngredients.setText(pizza.getIngredients());
            tvDesc.setText(pizza.getDescription());
            tvSteps.setText(pizza.getEtapes());
        } else {
            tvTitle.setText("Pizza introuvable !");
        }
    }
}