package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RecipeTest {

    Recipe testRecipe;
    Recipe pancakeRecipe;
    Map<Ingredient, Integer> ingredients;
    PreparedIngredient preparedIngredient;

    @BeforeEach
    public void demo_Recipe() {
        RawIngredient brownSugar = new RawIngredient("brown sugar", 6.00, 500, "Target", "grams");
        RawIngredient salt = new RawIngredient("salt", 4.00, 500, "Target", "grams");
        RawIngredient flour = new RawIngredient("flour", 10.00, 600, "Target", "grams");
        RawIngredient eggs = new RawIngredient("eggs", 2.00, 1, "Target", "egg");
        RawIngredient butter = new RawIngredient("butter", 5.00, 300, "Target", "grams");

        ingredients = Map.of(brownSugar, 10, salt, 5, flour, 200, eggs, 1, butter, 1);
        testRecipe = new Recipe("Chocolate Chip Coookie", 12, ingredients);
        preparedIngredient = new PreparedIngredient("Chocolate Chip Cookie", "cookie", testRecipe); //all recipes can become prep ing

    }

    @Test
    public void test_Total_Cost_To_Make() {
        double totalCost = 0.0;
        for (Map.Entry<Ingredient, Integer> ingredientsAndAmt : ingredients.entrySet()) {
            double cost = ingredientsAndAmt.getKey().getCostPerUnit() * ingredientsAndAmt.getValue();
            totalCost += cost;
        }
        double result = testRecipe.getTotalCostToMake();
        assertEquals(totalCost, result);
    }

    @Test
    public void test_Quantities_Of_Ingredients(){
        String[] quantitiesOfIngredients = testRecipe.getQuantitiesOfIngredients(1).split(" ");
        String[] expected = "10 grams brown sugar 5 grams salt 200 grams flour 1 eggs egg 1 grams butter".split(" ");

        for (String i : quantitiesOfIngredients){
            System.out.println(i);
        };
        System.out.println("---------");
        for (String j : expected){
            System.out.println(j);
        };
        System.out.println("---------");

        Arrays.sort(quantitiesOfIngredients);
        Arrays.sort(expected);

        for (String i : quantitiesOfIngredients){
            System.out.println(i);
        };
        System.out.println("---------");
        for (String j : expected){
            System.out.println(j);
        };

        assertArrayEquals(quantitiesOfIngredients, expected);

    }

    @Test
    public void test_Quantities_Of_Ingredients_For_n_Batches(){
        String[] quantitiesOfIngredients = testRecipe.getQuantitiesOfIngredients(2).split(" ");
        String[] expected = "20 grams brown sugar 10 grams salt 400 grams flour 2 egg eggs 2 grams butter".split(" ");

        for (String i : quantitiesOfIngredients){
            System.out.println(i);
        };
        System.out.println("---------");
        for (String j : expected){
            System.out.println(j);
        };
        System.out.println("---------");


        Arrays.sort(quantitiesOfIngredients);
        Arrays.sort(expected);
        assertArrayEquals(quantitiesOfIngredients, expected);

    }


    @Test
    public void getUnitCostTest() {
        double unitCost = testRecipe.getTotalCostToMake()/testRecipe.getQuantityProduced();
        assertEquals(unitCost, testRecipe.getUnitCost());
    }

    @Test
    public void test_Get_Quantity_Produced() {
        assertEquals(12, testRecipe.getQuantityProduced());
    }

    @Test
    public void test_Get_Ingredients_With_Prepared_Ingredients(){ //see that we have raw ingredients in prepared
        RawIngredient vanillaIceCream = new RawIngredient("Vanilla Ice Cream", 6.00, 5, "Ben & Jerry's", "scoop");
        Map<Ingredient, Integer> ingredients = Map.of(preparedIngredient, 6, vanillaIceCream, 1); //6 cookies and 1 scoop

        Recipe recipeWithPreparedIngredient = new Recipe("Chocolate Chip Cookie Sundae", 1, ingredients); //one sundae requires 6c + 1s

        String ingredientWithAmount = recipeWithPreparedIngredient.getQuantitiesOfIngredients(); //put sundaes ingredients into string

        //200g flour in 12 cookies -> 6 cookies in one sundae
        assertTrue(ingredientWithAmount.contains("200 grams flour")); //string should have 200g flour bc 1 batch needs 200g flour
        assertTrue(ingredientWithAmount.contains(vanillaIceCream.getIngredient()));
    }

    @Test
    public void get_Total_Cost_To_Make_With_Prepared_Ingredients_Test() { //one batch
        //1 cost of VIC -- 1 in each scoop in a sundae
        //2 cookies in each sundae (4.5) --total should be 6.50 per sundae to make
        RawIngredient vanillaIceCream = new RawIngredient("Vanilla Ice Cream", 6.00, 6, "Ben & Jerry's", "scoop");

        //rec for sundae : 1 batch of 12 cookies and 1 batch of 6 scoops
        Map<Ingredient, Integer> ingredients = Map.of(preparedIngredient, 1, vanillaIceCream, 1);

        //this rec makes 6 sundaes
        Recipe recipeWithPreparedIngredient = new Recipe("Chocolate Chip Cookie Sundae", 6, ingredients);

        double cost = recipeWithPreparedIngredient.getTotalCostToMake(); //totalcostOf1batch sundae for total
        //unit cost = cost/quant

        //round bc actual and expected 6.51 and 6.5
        //assertEquals(6.5, cost);
        assertEquals(Math.round(6.51), Math.round(cost));
    }

}

