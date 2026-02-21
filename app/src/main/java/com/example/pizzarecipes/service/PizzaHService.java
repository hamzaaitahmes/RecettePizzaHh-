package com.example.pizzarecipes.service;

import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.PizzaH;
import com.example.pizzarecipes.dao.IDaoH;
import java.util.ArrayList;
import java.util.List;

public class PizzaHService implements IDaoH<PizzaH> {
    private static PizzaHService instance;
    private List<PizzaH> pizzas = new ArrayList<>();

    private PizzaHService() {
        seedData();
    }



    public static PizzaHService getInstance() {
        if (instance == null) {
            instance = new PizzaHService();
        }
        return instance;
    }

    private void seedData() {


        // Pizza 1
        pizzas.add(new PizzaH(
                "BARBECUED CHICKEN PIZZA",
                3.0,
                R.drawable.pizza1,
                "35 min",
                "- 2 boneless skinless chicken breast halves\n- 1 cup barbecue sauce\n- 1 prebaked pizza crust\n- 1 cup shredded mozzarella cheese",
                "Pizza au poulet barbecue simple et rapide.",
                "ÉTAPE 1: Préchauffer le four à 220°C.\nÉTAPE 2: Griller le poulet et le couper en dés.\nÉTAPE 3: Mélanger avec la sauce barbecue.\nÉTAPE 4: Garnir la pâte et cuire 15 minutes."
        ));



        // Pizza 2
        pizzas.add(new PizzaH(
                "SPINACH PIZZA",
                2.0,
                R.drawable.pizza2,
                "25 min",
                "- 1 pâte à pizza\n- Sauce Alfredo\n- 200g d'épinards frais\n- Tomates cerises\n- Fromage mozzarella",
                "Pizza crémeuse et légère aux légumes.",
                "ÉTAPE 1: Étaler la pâte.\nÉTAPE 2: Ajouter la sauce Alfredo.\nÉTAPE 3: Disposer les épinards et tomates.\nÉTAPE 4: Parsemer de fromage et cuire 20 minutes."
        ));



        // Pizza 3
        pizzas.add(new PizzaH(
                "BRUSCHETTA PIZZA",
                5.0,
                R.drawable.pizza3,
                "35 min",
                "- 1/2 pound reduced-fat bulk pork sausage\n- 1 prebaked 12-inch pizza crust\n- 2 cups shredded mozzarella cheese\n- 4 roma tomatoes, thinly sliced\n- Fresh basil",
                "Une pizza italienne classique avec des tomates fraîches.",
                "ÉTAPE 1: Cuire la saucisse dans une poêle.\nÉTAPE 2: Étaler sur la croûte à pizza.\nÉTAPE 3: Ajouter le fromage et les tomates.\nÉTAPE 4: Cuire au four 20 minutes à 200°C."
        ));



        // Pizza 4
        pizzas.add(new PizzaH(
                "DEEP-DISH SAUSAGE PIZZA",
                8.0,
                R.drawable.pizza4,
                "45 min",
                "- 1 package (1/4 ounce) active dry yeast\n- 3 cups all-purpose flour\n- 1 lb Italian sausage\n- 2 cups mozzarella\n- 1 jar pizza sauce",
                "Pizza épaisse de Chicago avec saucisse.",
                "ÉTAPE 1: Préparer la pâte et laisser lever.\nÉTAPE 2: Cuire la saucisse.\nÉTAPE 3: Étaler la pâte dans un moule profond.\nÉTAPE 4: Ajouter fromage, saucisse et sauce.\nÉTAPE 5: Cuire 30-35 minutes."
        ));

        // Pizza 5
        pizzas.add(new PizzaH(
                "HOMEMADE PIZZA",
                4.0,
                R.drawable.pizza5,
                "50 min",
                "- 1 package (1/4 ounce) active dry yeast\n- 1 teaspoon dried oregano\n- 3 cups flour\n- 2 cups shredded cheese\n- Pepperoni",
                "Pizza maison traditionnelle.",
                "ÉTAPE 1: Dissoudre la levure dans l'eau tiède.\nÉTAPE 2: Pétrir la pâte 10 minutes.\nÉTAPE 3: Laisser lever 1 heure.\nÉTAPE 4: Étaler et garnir.\nÉTAPE 5: Cuire 20 minutes à 220°C."
        ));

        // Pizza 6
        pizzas.add(new PizzaH(
                "PESTO CHICKEN PIZZA",
                3.0,
                R.drawable.pizza6,
                "50 min",
                "- 2 teaspoons active dry yeast\n- 1 cup warm water\n- 2 cups flour\n- Pesto sauce\n- Grilled chicken\n- Mozzarella",
                "Pizza au pesto et poulet grillé.",
                "ÉTAPE 1: Préparer la pâte.\nÉTAPE 2: Étaler le pesto sur la pâte.\nÉTAPE 3: Ajouter poulet et fromage.\nÉTAPE 4: Cuire 18-20 minutes."
        ));

        // Pizza 7 - NOUVELLE
        pizzas.add(new PizzaH(
                "MARGHERITA PIZZA",
                4.5,
                R.drawable.pizza7,
                "30 min",
                "- Pâte à pizza\n- Sauce tomate\n- Mozzarella fraîche\n- Basilic frais\n- Huile d'olive",
                "La pizza classique italienne avec des ingrédients frais.",
                "ÉTAPE 1: Étaler la pâte.\nÉTAPE 2: Ajouter la sauce tomate.\nÉTAPE 3: Disposer la mozzarella.\nÉTAPE 4: Cuire 25 minutes à 220°C.\nÉTAPE 5: Ajouter le basilic frais après cuisson."
        ));



        // Pizza 8 - NOUVELLE
        pizzas.add(new PizzaH(
                "QUATRE FROMAGES",
                6.0,
                R.drawable.pizza8,
                "25 min",
                "- Pâte à pizza\n- Sauce tomate\n- Mozzarella\n- Gorgonzola\n- Parmesan\n- Chèvre",
                "Un délice pour les amateurs de fromage.",
                "ÉTAPE 1: Étaler la pâte.\nÉTAPE 2: Ajouter la sauce tomate.\nÉTAPE 3: Mélanger les quatre fromages.\nÉTAPE 4: Cuire 20 minutes à 220°C."
        ));


        // Pizza 9 - NOUVELLE
        pizzas.add(new PizzaH(
                "VEGETARIAN PIZZA",
                4.0,
                R.drawable.pizza9,
                "30 min",
                "- Pâte à pizza\n- Sauce tomate\n- Poivrons\n- Champignons\n- Olives\n- Oignons\n- Mozzarella",
                "Pizza colorée et savoureuse pour les végétariens.",
                "ÉTAPE 1: Étaler la pâte.\nÉTAPE 2: Ajouter la sauce tomate.\nÉTAPE 3: Disposer tous les légumes.\nÉTAPE 4: Ajouter la mozzarella.\nÉTAPE 5: Cuire 25 minutes à 220°C."
        ));



        // Pizza 10 - NOUVELLE
        pizzas.add(new PizzaH(
                "HAWAIIAN PIZZA",
                5.5,
                R.drawable.pizza10,
                "30 min",
                "- Pâte à pizza\n- Sauce tomate\n- Jambon\n- Ananas\n- Mozzarella",
                "La controversée mais délicieuse pizza hawaïenne.",
                "ÉTAPE 1: Étaler la pâte.\nÉTAPE 2: Ajouter la sauce tomate.\nÉTAPE 3: Disposer le jambon et l'ananas.\nÉTAPE 4: Ajouter la mozzarella.\nÉTAPE 5: Cuire 25 minutes à 220°C."
        ));
    }



    @Override
    public PizzaH create(PizzaH pizza) {
        pizzas.add(pizza);
        return pizza;
    }

    @Override
    public PizzaH update(PizzaH pizza) {
        for (int i = 0; i < pizzas.size(); i++) {
            if (pizzas.get(i).getId() == pizza.getId()) {
                pizzas.set(i, pizza);
                return pizza;
            }
        }
        return null;
    }

    @Override
    public boolean delete(long id) {
        return pizzas.removeIf(pizza -> pizza.getId() == id);
    }

    @Override
    public PizzaH findById(long id) {
        for (PizzaH p : pizzas) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    @Override
    public List<PizzaH> findAll() {
        return pizzas;
    }
}