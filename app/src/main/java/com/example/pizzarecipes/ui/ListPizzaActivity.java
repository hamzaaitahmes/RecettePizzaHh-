package com.example.pizzarecipes.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzarecipes.R;
import com.example.pizzarecipes.adapter.PizzaHAdapter;
import com.example.pizzarecipes.classes.PizzaH;
import com.example.pizzarecipes.service.PizzaHService;
import java.util.List;

public class ListPizzaActivity extends AppCompatActivity {

    private ListView listViewPizzas;
    private PizzaHService pizzaHService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_pizza);

        // Initialiser le service
        pizzaHService = PizzaHService.getInstance();

        // Récupérer la ListView
        listViewPizzas = findViewById(R.id.lvPizzas);

        // Récupérer la liste des pizzas
        List<PizzaH> pizzas = pizzaHService.findAll();

        // Créer et assigner l'adaptateur
        PizzaHAdapter adapter = new PizzaHAdapter(this, pizzas);
        listViewPizzas.setAdapter(adapter);

        // Gérer le clic sur un élément
        listViewPizzas.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(ListPizzaActivity.this, PizzaDetailActivity.class);
                intent.putExtra("pizza_id", id);
                startActivity(intent);
            }
        });
    }
}