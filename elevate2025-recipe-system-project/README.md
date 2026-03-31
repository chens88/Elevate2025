# README #

### TDD ###

## Tests ##

# Part 1: Ingredients: #
Before we can get onto recipes, there are the individual ingredients that must be managed by our system.
    
    [X] US1. As a baker, I should be able to add ingredients to the system, such that they can later be used in recipes.   
        [X] test_Add_Ingredients()
        [X] view_All_Ingredients()
            [X] list of all raw ingredients in bakery (inventory) 
            [X] Map<String, Ingredient> ingredients Map will store all ingredients in bakery
            [X] test_Update_Quantity_Of_Ingredient_In_Inventory()

    [X] US2. As a baker, I should be able to get information about an ingredient, such that I can make informed decisions. [Its name, its price to purchase, its quantity per purchased item (e.g. "one bag of sugar") - with unit (grams, ml, etc.), and its supplier's name.]
        [X] test_Get_All_Info_About_Ingredient()
            [X] name, price, quantity, supplier
 
    [X] US3. As a baker, I should be able to modify the details of an ingredient (like its price), such that I can keep the system up to date with changes.
        [X] test_Modify_Raw_Ingredients_Info() 
            [X] price, quantityPerUnit, supplier


# Part 2: Recipes: #
The system should also be able to store recipes - sets of ingredients and their quantities that produce a number (e.g. "twelve cupcakes") of a given product.

    [X] US1. As a baker, I should be able to store a recipe in the system, such that they can be retrieved and used later.
        [X] test_Create_A_Recipe()
        [X] test_View_All_Recipes() 

    [X] US2. As a baker, I should be able to define a recipe as requiring one or more ingredients that make it up, such that the information can be retrieved and used later.
        [X] Recipes to be stored as Map<Ingredient, Integer> (recipes are made up of a list of ingredients and the amt needed for each)  
            [X] Use Ingredients interface to abstract Ingredients
            [X] Class for RawIngredients and PreparedIngredients (prepared ingredients can be interpretted as "raw ingredients" so that we can reuse it 

    [X] US3. As a baker, I should be able to provide quantities that the recipe requires for each of its ingredients and how many of the output product is created, 
        such that calculations can be made using that information.
        [X] test_Get_Quantity_Produced()

    [X] US4. As a baker, I should be able to calculate the amount of each ingredient I would need to purchase to carry out that recipe once, such that I can plan ahead.
            [X] getQuantitiesOfIngredients() - once

    [X] US5. As a baker, I should be able to calculate the amount of each ingredient I would need to purchase to carry out that recipe a given number of times, such that I can plan ahead.
            [X] getQuantitiesOfIngredients(int sizeBatch) - for sizeBatch amt times  
            
    [X] US6. As a baker, I should be able to calculate how much each unit of the product (e.g. "one individual cupcake") costs to make and what price I would have to set to ensure a given profit margin, such that I can ensure the profitability of the enterprise.
        [X] getUnitCostTest()
            [X] total_Cost_To_Make() / quantityProduced()
                [X] test_Total_Cost_To_Make()

# Part 3: Batches: #
The overall goal is a system that is capable of taking a set of output products and calculating its required input ingredients. We should introduce the concept of a batch, a set of desired output products.

    [X] US1. As a baker, I should be able to give the system a desired set of output products and have the system provide me the ingredients that are required overall, 
        so that I can order the correct ingredients.
        [X] test_Quantities_Of_Ingredients()
        [X] test_Quantities_Of_Ingredients_For_nBatches()

    US2. As a baker, I should be able to give the system a desired set of output products and have the system tell me the total cost, so that I can manage my expenses.
        [X] test_Cost_Of_Ingredients_Combined()
        [X] test_Cost_Of_Ingredients_For_N_Batches() //if we have two recipes with diff amounts ie 2 cookies and 3 pancakes 

# Part 4: Outputs that are Ingredients: #
So far, recipes have produced products that are distinct from ingredients. Sometimes, we have intermediate products that have their own recipes, but are, in future, used in recipes themselves. For example: icing is made from sugar, milk, and vanilla extract. Icing is itself used in the creation of a cake. These intermediate products do not have a purchase price or supplier information, as they must be made rather than purchased.

    [X] US1. As a baker, I should be able to define a recipe that uses a product produced from another recipe, to better represent the process of the bakery.
    [X] US2. As a baker, I should be able to calculate the required intermediate steps for a batch, such that I can better understand complicated production chains.
    [X] US3. As a baker, I should be able to calculate the purchasable ingredients required for a given batch - e.g. recursively calculating ingredients 
        for intermediate products, such that I can better understand complicated production chains.
    [ ] US4. As a baker, I should be able to rely on the system to validate the available recipes for cycles in the recipe/ingredient graph or unavailable ingredients, 
        such that I don't have to worry about those issues myself.

# Extension: Suppliers, Quantities, and Leftovers #
So far, ingredients have only had one supplier and quantity they are available in. The bakery has multiple options when it comes to ordering its ingredients, and your system should represent this.

US1. As a baker, I should be able to store multiple supplier options for a given ingredient, including the quantity and price, such that I can better plan my orders.
US2. As a baker, I should be able to calculate the ingredients to purchase for a batch while minimising leftover ingredients, such that I can make better purchasing decisions.
US3. As a baker, I should be able to calculate the ingredients to purchase for a batch while minimising the number of distinct suppliers to order from, such that I can make better purchasing decisions.
US4. As a baker, I should be able to view options as to what recipes can be used for my leftover ingredients from a batch, such that I can make better use of my supples.
