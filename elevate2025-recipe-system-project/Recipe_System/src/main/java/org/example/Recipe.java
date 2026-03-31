package org.example;

import java.util.HashMap;
import java.util.Map;

public class Recipe {
    private String name;
    private int quantityProduced;
    private Map<Ingredient, Integer> ingredientsNeededWithQuantity;

    public Recipe(String name, int quantityProduced, Map<Ingredient, Integer> ingredientsNeededWithQuantity) {
        this.name = name;
        this.quantityProduced = quantityProduced;
        this.ingredientsNeededWithQuantity = ingredientsNeededWithQuantity;
    }

    public String getName(){
        return name;
    }

    public double getUnitCost(){
        double totalCost = getTotalCostToMake(); //$120
        return totalCost/quantityProduced;
    }


    public int getQuantityProduced() {
        return quantityProduced;
    }

    public double getTotalCostToMake(){
        double totalCost =  0.0;
        //loop thru all entry pairs and get the kv set of each ingredient and the amount needed
        for (Map.Entry<Ingredient, Integer> ingredientAndAmount : ingredientsNeededWithQuantity.entrySet()) {
            Ingredient ingredient = ingredientAndAmount.getKey();
            int requiredAmount = ingredientAndAmount.getValue();

            if (ingredient instanceof PreparedIngredient) {
                PreparedIngredient recipe = (PreparedIngredient) ingredient;
                totalCost += recipe.getRecipe().getTotalCostToMake() * requiredAmount;
            } else {
                totalCost += ingredient.getCostPerUnit() * requiredAmount;
            }
        }
        return totalCost;
    }

    public Map<String, Integer> getMapOfIngredients() {
        Map<String, Integer> map = new HashMap<>();

        for(Map.Entry<Ingredient, Integer> entry : ingredientsNeededWithQuantity.entrySet()){
            Ingredient ingredient = entry.getKey();
            String name = entry.getKey().getIngredient();
            int requiredAmt = entry.getValue();

            if(ingredient instanceof PreparedIngredient prepared){
                Map<String, Integer> sub = prepared.getRecipe().getMapOfIngredients();
                sub.forEach((k, v) -> map.merge(k, v * requiredAmt, Integer::sum));
            } else {
                map.merge(ingredient.getIngredient(), requiredAmt, Integer::sum);
            }
        }
        return map;
    }


    public String getQuantitiesOfIngredients() {
        StringBuilder ingredientsWithAmtBuilder = new StringBuilder();
        for(Map.Entry<Ingredient, Integer> ingredientsAndAmt : ingredientsNeededWithQuantity.entrySet()){
            Ingredient ingredient = ingredientsAndAmt.getKey();
            String name = ingredientsAndAmt.getKey().getIngredient();
            String unit = ingredientsAndAmt.getKey().getUnit();
            int requiredAmt = ingredientsAndAmt.getValue();
            if(ingredient instanceof PreparedIngredient){ //check if ingredient is a preparedIngredient
                PreparedIngredient preparedIngredient = (PreparedIngredient) ingredient; //typecase var ING as PI
                String ingredients = preparedIngredient.getIngredient(requiredAmt); //get each ING with amt, and store as str
                ingredientsWithAmtBuilder.append(ingredients); //add each ing string into of strbuilder
                continue; //repeat
            }
            ingredientsWithAmtBuilder.append(requiredAmt);
            ingredientsWithAmtBuilder.append(" ");
            ingredientsWithAmtBuilder.append(unit);
            ingredientsWithAmtBuilder.append(" ");
            ingredientsWithAmtBuilder.append(name);
            ingredientsWithAmtBuilder.append(" ");
        }
        return ingredientsWithAmtBuilder.toString();
    }

    //quantities of ingredients for diff batch size
    public String getQuantitiesOfIngredients(int batchSize){
        if(batchSize <= 0){
            return "You need at least 1 batch";
        }

        StringBuilder ingredientsWithAmtBuilder = new StringBuilder();
        for(Map.Entry<Ingredient, Integer> ingredientsAndAmt : ingredientsNeededWithQuantity.entrySet()){
         String name = ingredientsAndAmt.getKey().getIngredient();
         String unit = ingredientsAndAmt.getKey().getUnit();
         int amtRequired = ingredientsAndAmt.getValue() * batchSize;
         ingredientsWithAmtBuilder.append(amtRequired);
         ingredientsWithAmtBuilder.append(" ");
         ingredientsWithAmtBuilder.append(unit);
         ingredientsWithAmtBuilder.append(" ");
         ingredientsWithAmtBuilder.append(name);
         ingredientsWithAmtBuilder.append(" ");
        }
        return ingredientsWithAmtBuilder.toString();
    }
}