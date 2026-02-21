package com.example.pizzarecipes.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.PizzaH;
import java.util.List;

public class PizzaHAdapter extends BaseAdapter {

    private final Context context;
    private final List<PizzaH> pizzas;
    private final LayoutInflater inflater;

    public PizzaHAdapter(Context context, List<PizzaH> pizzas) {
        this.context = context;
        this.pizzas = pizzas;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return pizzas.size();
    }

    @Override
    public Object getItem(int position) {
        return pizzas.get(position);
    }

    @Override
    public long getItemId(int position) {
        return pizzas.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Réutiliser la vue si possible
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.row_pizza, parent, false);
        }

        // Récupérer les vues
        ImageView imgPizza = convertView.findViewById(R.id.imgPizza);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvMeta = convertView.findViewById(R.id.tvMeta);

        // Récupérer la pizza
        PizzaH pizza = pizzas.get(position);

        // Remplir les vues
        imgPizza.setImageResource(pizza.getImageRes());
        tvNom.setText(pizza.getNom());
        tvMeta.setText(pizza.getDuree() + " | " + pizza.getPrix() + " €");

        return convertView;
    }
}