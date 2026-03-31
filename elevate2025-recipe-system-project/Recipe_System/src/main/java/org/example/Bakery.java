package org.example;

import java.util.HashMap;
import java.util.Map;

public class Bakery {
    public static Map<String, Ingredient> ingredientsMap = new HashMap<>();
    public static Map<String, Recipe> recipesMap = new HashMap<>();

    public static void addIngredient(Ingredient ingredient){
        ingredientsMap.put(ingredient.getName(), ingredient);
    }

    public static void addRecipe(Recipe recipe){
        recipesMap.put(recipe.getName(), recipe);
    }

    //store ingredients<name, amt> map and num of batches in record
    public record RecipeBatch(Map<String, Integer> ingredients, int batches){}

    public static double get_Combined_Total_Ingredients_Cost(RecipeBatch... recipeBatches) { //can accept more than one arg/param for rb
        Map<String, Integer> merged = new HashMap<>();
        double total = 0.0;

        for (RecipeBatch rb : recipeBatches) {
            rb.ingredients().forEach((name, amt) -> merged.merge(name, amt * rb.batches(), Integer::sum));
        }

        for (Map.Entry<String, Integer> e : merged.entrySet()) {
            String name = e.getKey();
            int needed = e.getValue();

            Ingredient i = ingredientsMap.get(name);
            if (!(i instanceof RawIngredient r)) {
                throw new IllegalStateException("Missing raw ingredients for: " + name);
            }

            int packSize = r.getQuantityPerUnit();
            double packPrice = r.getPrice();
            int packsNeeded = (int) Math.ceil((double) needed / packSize);
            total += packsNeeded * packPrice;
        }
        return total;
    }


}
