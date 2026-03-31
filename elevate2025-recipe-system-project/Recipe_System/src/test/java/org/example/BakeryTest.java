package org.example;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class BakeryTest {

    @Test
    public void test_Add_Ingredients(){
        List<RawIngredient> rawIngredientList = new ArrayList<>();
        RawIngredient sugar = new RawIngredient("sugar", 2.00, 1000, "Aldi's", "grams");
        rawIngredientList.add(sugar);
        assertEquals("sugar", sugar.getName());
        assertEquals(2.00, sugar.getPrice());
        assertEquals(1000, sugar.getQuantityPerUnit());
        assertEquals("Aldi's", sugar.getSupplierName());
    }

    @Test
    public void test_Update_Quantity_Of_Ingredient_In_Inventory(){
        Map<String, Integer> ingredientListWithQuantity = new HashMap<>();
        RawIngredient sugar = new RawIngredient("sugar", 2.00, 1000, "Aldi's", "grams");
        ingredientListWithQuantity.put(sugar.getName(), 3);
        assertEquals(3, ingredientListWithQuantity.get("sugar"));
    }

    @Test
    public void can_View_All_Ingredients(){
        Map<String, RawIngredient> someIngredients = new HashMap<>();
        RawIngredient egg = new RawIngredient("egg", 3.00, 12, "Costco", "egg");
        RawIngredient mango = new RawIngredient("mango", 1.00, 1, "Costco", "mango");

        assertTrue(someIngredients.isEmpty());

        someIngredients.put(egg.getName(), egg);
        someIngredients.put(mango.getName(), mango);

        assertEquals(2, someIngredients.size());
        assertTrue(someIngredients.containsKey("egg"));
        assertTrue(someIngredients.containsKey("mango"));
        assertTrue(someIngredients.containsValue(egg));
        assertTrue(someIngredients.containsValue(mango));
    }

    @Test
    public void test_Create_A_Recipe(){
        Map<Ingredient, Integer> macaronsIngredients = new HashMap<>();

        RawIngredient egg = new RawIngredient("egg", 3.00, 12, "Costco", "egg");
        RawIngredient powderedSugar = new RawIngredient("powdered sugar", 5.00, 1200, "Costco", "grams");
        RawIngredient almondFlour = new RawIngredient("almond flour", 12.00, 1000, "Costco", "grams");

        macaronsIngredients.put(egg, 2);
        macaronsIngredients.put(powderedSugar, 100);
        macaronsIngredients.put(almondFlour, 300);

        Recipe macaron = new Recipe("Macaron", 8, macaronsIngredients);
        Bakery.addRecipe(macaron);

        assertTrue(Bakery.recipesMap.containsKey("Macaron"));
    }

    @Test
    public void test_View_All_Recipes(){
        Map<Ingredient, Integer> eggTartIngredients = new HashMap<>();
        Map<Ingredient, Integer> cheeseCakeIngredients = new HashMap<>();

        RawIngredient egg = new RawIngredient("egg", 3.00, 12, "Costco", "egg");
        RawIngredient flour = new RawIngredient("flour", 2.00, 500, "Costco", "grams");
        RawIngredient creamCheese = new RawIngredient("cream cheese", 1.00, 200, "Costco", "grams");
        RawIngredient sugar = new RawIngredient("sugar", 2.00, 1000, "Aldi's", "grams");

        eggTartIngredients.put(egg, 1);
        eggTartIngredients.put(flour, 100);
        eggTartIngredients.put(creamCheese, 10);
        eggTartIngredients.put(sugar, 25);

        cheeseCakeIngredients.put(creamCheese, 2);
        cheeseCakeIngredients.put(sugar, 30);
        cheeseCakeIngredients.put(egg, 2);

        Recipe eggTart = new Recipe("Egg Tart", 8, eggTartIngredients);
        Recipe cheeseCake = new Recipe("Cheesecake", 10, cheeseCakeIngredients);

        //store as a prepped ingredient bc these items can also become an ingredient
        PreparedIngredient eggTartItem = new PreparedIngredient("Egg Tart", "tarts", eggTart);
        PreparedIngredient cheesecakeItem = new PreparedIngredient("Cheesecake", "slices", cheeseCake);

        Bakery.addIngredient(egg);
        Bakery.addIngredient(flour);
        Bakery.addIngredient(creamCheese);
        Bakery.addIngredient(sugar);
        Bakery.addIngredient(eggTartItem);
        Bakery.addIngredient(cheesecakeItem);
        Bakery.addRecipe(eggTart);
        Bakery.addRecipe(cheeseCake);

        assertEquals(2, Bakery.recipesMap.size());
        assertTrue(Bakery.recipesMap.containsKey("Egg Tart"));
        assertTrue(Bakery.recipesMap.containsKey("Cheesecake"));

    }


    @Test
    public void test_Combined_Cost_Of_Ingredients_One_Batch_Each() {
        //we need 1 batch of cookies and 1 batch of pancakes (expected 40)
        RawIngredient brownSugar = new RawIngredient("brown sugar", 6.00, 500, "Target", "grams");
        RawIngredient salt = new RawIngredient("salt", 4.00, 500, "Target", "grams");
        RawIngredient flour = new RawIngredient("flour", 10.00, 600, "Target", "grams");
        RawIngredient eggs = new RawIngredient("eggs", 2.00, 12, "Target", "egg");
        RawIngredient butter = new RawIngredient("butter", 5.00, 300, "Target", "grams");
        RawIngredient bakingPowder = new RawIngredient("baking powder", 1.00, 90, "Target", "grams");

        Map<Ingredient, Integer> cookieIngredients = Map.of(brownSugar, 50, flour, 200, eggs, 1, butter, 10);
        Recipe cookieRecipe = new Recipe("Chocolate Chip Coookie", 12, cookieIngredients);

        Map<Ingredient, Integer> pancakeIngredients = Map.of(flour, 500, salt, 10, eggs, 16, bakingPowder, 10);
        Recipe pancakeRecipe = new Recipe("Pancake", 10, pancakeIngredients);

        Bakery.ingredientsMap.put("brown sugar", brownSugar);
        Bakery.ingredientsMap.put("salt", salt);
        Bakery.ingredientsMap.put("flour", flour);
        Bakery.ingredientsMap.put("eggs", eggs);
        Bakery.ingredientsMap.put("butter", butter);
        Bakery.ingredientsMap.put("baking powder", bakingPowder);

        double total = Bakery.get_Combined_Total_Ingredients_Cost(
                new Bakery.RecipeBatch(cookieRecipe.getMapOfIngredients(), 1),
                new Bakery.RecipeBatch(pancakeRecipe.getMapOfIngredients(), 1)
                );
        assertEquals(40.0, total);
    }

    @Test
    public void test_Combined_Cost_Of_Ingredients_Multiple_Batches_Three_Recipes() {

        RawIngredient brownSugar = new RawIngredient("brown sugar", 3.00, 500, " Domino", "grams");
        RawIngredient salt = new RawIngredient("salt", 1.00, 200, "Supermarket", "grams");
        RawIngredient flour = new RawIngredient("flour", 10.00, 600, "Target", "grams");
        RawIngredient eggs = new RawIngredient("eggs", 3.00, 12, "BJ's", "egg");
        RawIngredient butter = new RawIngredient("butter", 2.50, 80, "Farm", "grams");
        RawIngredient bakingPowder = new RawIngredient("baking powder", 1.00, 90, "Target", "grams");
        RawIngredient almondFlour = new RawIngredient("almond flour", 20.00, 1000, "Restaurant Depot", "grams");

        Map<Ingredient, Integer> cookieIngredients = Map.of(brownSugar, 50, flour, 200, eggs, 1, butter, 10);
        Recipe cookieRecipe = new Recipe("Chocolate Chip Coookie", 12, cookieIngredients);

        Map<Ingredient, Integer> pancakeIngredients = Map.of(flour, 500, salt, 10, eggs, 16, bakingPowder, 10);
        Recipe pancakeRecipe = new Recipe("Pancake", 10, pancakeIngredients);

        Map<Ingredient, Integer> macaronIngredients  = Map.of(almondFlour, 600, salt, 10, eggs, 8, bakingPowder, 50, butter, 80);
        Recipe macaronRecipe = new Recipe("Macaron", 6, macaronIngredients);

        Bakery.ingredientsMap.put("brown sugar", brownSugar);
        Bakery.ingredientsMap.put("salt", salt);
        Bakery.ingredientsMap.put("flour", flour);
        Bakery.ingredientsMap.put("eggs", eggs);
        Bakery.ingredientsMap.put("butter", butter);
        Bakery.ingredientsMap.put("baking powder", bakingPowder);
        Bakery.ingredientsMap.put("almond flour", almondFlour);

        //test to make 2 batches cookie, 3 batches pancake, 5 batches macaron e[x] = 147
        double total = Bakery.get_Combined_Total_Ingredients_Cost(
                new Bakery.RecipeBatch(cookieRecipe.getMapOfIngredients(), 2),
                new Bakery.RecipeBatch(pancakeRecipe.getMapOfIngredients(), 3),
                new Bakery.RecipeBatch(macaronRecipe.getMapOfIngredients(),5)
        );
        assertEquals(147.0, total);
    }
}