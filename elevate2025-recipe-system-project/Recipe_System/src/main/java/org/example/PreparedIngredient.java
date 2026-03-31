package org.example;

public class PreparedIngredient implements Ingredient{
    private String name;
    private String unit;
    private Recipe recipe;

    public PreparedIngredient(String name, String unit, Recipe recipe) {
        this.name = name;
        this.unit = unit;
        this.recipe = recipe;
    }

    public Recipe getRecipe() { return this.recipe; }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getUnit(){
        return unit;
    }

    @Override
    public double getCostPerUnit(){
        return recipe.getUnitCost();
    }

    @Override
    public String getSupplierName(){
        return "our bakery";
    }

    @Override
    public String getIngredient(){
        return recipe.getQuantitiesOfIngredients();
    }

    public String getIngredient(int quantity){
        return recipe.getQuantitiesOfIngredients(quantity);
    }


}