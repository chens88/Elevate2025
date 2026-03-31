package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RawIngredientTest {

    RawIngredient sugar;

    @BeforeEach
    public void demoIngredient() {
        sugar = new RawIngredient("sugar", 6.00, 1000, "Aldi's", "grams");
    }

    @Test
    public void test_Get_Unit_Cost_Of_Ingredient(){
        double unitCost = sugar.getCostPerUnit();
        assertEquals(0.006, unitCost);
    }

    @Test
    public void test_Get_All_Info_About_Ingredient(){
        assertEquals("sugar", sugar.getName());
        assertEquals(6.00, sugar.getPrice());
        assertEquals(1000, sugar.getQuantityPerUnit());
        assertEquals("Aldi's", sugar.getSupplierName());
    }

    @Test
    public void test_Modify_Raw_Ingredients_Info(){
        double editedPrice = sugar.setPrice(5.99);
        int editedQuantityPerUnit = sugar.setQuantityPerUnit(5000);
        String editedSupplier = sugar.setSupplierName("Restaurant Depot");
        assertEquals(5.99, editedPrice);
        assertEquals(5000, editedQuantityPerUnit);
        assertEquals("Restaurant Depot", editedSupplier);
    }
}