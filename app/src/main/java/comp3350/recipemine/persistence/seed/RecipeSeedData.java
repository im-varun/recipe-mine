package comp3350.recipemine.persistence.seed;

import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.objects.IngredientUnitType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A utility class that provides a list of seed recipes to be used in the stub and real recipe (and
 * ingredient) repositories.
 */
public class RecipeSeedData {
    private RecipeSeedData() {}

    /**
     * Generates a list of 20 diverse seed recipes with varying ingredients, preparation steps, and
     * serving sizes.
     * @return An unmodifiable list of seed recipes to be used in the stub and real recipe (and
     * ingredient) repositories.
     */
    public static List<Recipe> getSeedRecipes() {
        List<Recipe> seedRecipes = new ArrayList<>();

        seedRecipes.add(createButteredToast());
        seedRecipes.add(createBananaSmoothie());
        seedRecipes.add(createScrambledEggs());
        seedRecipes.add(createPastaMarinara());
        seedRecipes.add(createVegetableStirFry());
        seedRecipes.add(createCaesarSalad());
        seedRecipes.add(createVegetableStew());
        seedRecipes.add(createFluffyPancakes());
        seedRecipes.add(createGarlicBread());
        seedRecipes.add(createTomatoSoup());
        seedRecipes.add(createGreekSalad());
        seedRecipes.add(createChocolateChipCookies());
        seedRecipes.add(createAvocadoToast());
        seedRecipes.add(createChickenFriedRice());
        seedRecipes.add(createCapreseSalad());
        seedRecipes.add(createBeefTacos());
        seedRecipes.add(createMushroomRisotto());
        seedRecipes.add(createPeanutButterSandwich());
        seedRecipes.add(createSpinachArtichokeDip());
        seedRecipes.add(createLemonGarlicShrimp());

        return Collections.unmodifiableList(seedRecipes);
    }

    private static Recipe createButteredToast() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Bread", IngredientUnitType.SLICES, 2));
        ingredients.add(new Ingredient("Butter", IngredientUnitType.TBSP, 2));

        return new Recipe(
                "Buttered Toast",
                2,
                Collections.unmodifiableList(ingredients),
                "Toast the bread and spread butter on top while hot."
        );
    }

    private static Recipe createBananaSmoothie() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Banana", IngredientUnitType.WHOLE, 1));
        ingredients.add(new Ingredient("Milk", IngredientUnitType.CUPS, 1));
        ingredients.add(new Ingredient("Honey", IngredientUnitType.TBSP, 1));

        return new Recipe(
                "Banana Smoothie",
                1,
                Collections.unmodifiableList(ingredients),
                "Blend all ingredients together until smooth. Serve chilled."
        );
    }

    private static Recipe createScrambledEggs() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Eggs", IngredientUnitType.WHOLE, 3));
        ingredients.add(new Ingredient("Butter", IngredientUnitType.TBSP, 1));

        return new Recipe(
                "Scrambled Eggs",
                2,
                Collections.unmodifiableList(ingredients),
                "Melt butter in a pan over low heat. Whisk eggs and pour into "
                        + "the pan. Stir gently until cooked."
        );
    }

    private static Recipe createPastaMarinara() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Spaghetti", IngredientUnitType.GRAMS, 400));
        ingredients.add(new Ingredient("Tomato Sauce", IngredientUnitType.CUPS, 2));
        ingredients.add(new Ingredient("Onion", IngredientUnitType.WHOLE, 1));
        ingredients.add(new Ingredient("Garlic", IngredientUnitType.CLOVES, 3));
        ingredients.add(new Ingredient("Olive Oil", IngredientUnitType.TBSP, 2));
        ingredients.add(new Ingredient("Salt", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Black Pepper", IngredientUnitType.TSP, 0.5));
        ingredients.add(new Ingredient("Fresh Basil", IngredientUnitType.LEAVES, 6));

        return new Recipe(
                "Pasta Marinara",
                4,
                Collections.unmodifiableList(ingredients),
                "Dice onion and garlic. Heat olive oil in a pan and saute "
                        + "onion and garlic until soft. Pour in tomato sauce and season "
                        + "with salt and pepper. Simmer for 20 minutes. Cook spaghetti "
                        + "according to package instructions and serve topped with the "
                        + "sauce and fresh basil."
        );
    }

    private static Recipe createVegetableStirFry() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Bell Pepper", IngredientUnitType.WHOLE, 2));
        ingredients.add(new Ingredient("Broccoli", IngredientUnitType.CUPS, 2));
        ingredients.add(new Ingredient("Mushrooms", IngredientUnitType.GRAMS, 200));
        ingredients.add(new Ingredient("Soy Sauce", IngredientUnitType.TBSP, 3));
        ingredients.add(new Ingredient("Garlic", IngredientUnitType.CLOVES, 2));
        ingredients.add(new Ingredient("Ginger", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Vegetable Oil", IngredientUnitType.TBSP, 2));
        ingredients.add(new Ingredient("Rice", IngredientUnitType.CUPS, 2));

        return new Recipe(
                "Vegetable Stir Fry",
                3,
                Collections.unmodifiableList(ingredients),
                "Slice vegetables into bite-sized pieces. Heat oil in a wok "
                        + "over high heat. Add vegetables, garlic, and ginger. Pour in "
                        + "soy sauce and toss everything together. Serve over steamed "
                        + "rice."
        );
    }

    private static Recipe createCaesarSalad() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Romaine Lettuce", IngredientUnitType.HEADS, 1));
        ingredients.add(new Ingredient("Parmesan Cheese", IngredientUnitType.GRAMS, 50));
        ingredients.add(new Ingredient("Croutons", IngredientUnitType.CUPS, 1));
        ingredients.add(new Ingredient("Caesar Dressing", IngredientUnitType.TBSP, 4));

        return new Recipe(
                "Caesar Salad",
                2,
                Collections.unmodifiableList(ingredients),
                "Chop lettuce into bite-sized pieces. Toss with Caesar "
                        + "dressing. Top with croutons and shaved Parmesan cheese. "
                        + "Serve immediately."
        );
    }

    private static Recipe createVegetableStew() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Potatoes", IngredientUnitType.GRAMS, 500));
        ingredients.add(new Ingredient("Carrots", IngredientUnitType.WHOLE, 3));
        ingredients.add(new Ingredient("Onion", IngredientUnitType.WHOLE, 2));
        ingredients.add(new Ingredient("Garlic", IngredientUnitType.CLOVES, 4));
        ingredients.add(new Ingredient("Vegetable Broth", IngredientUnitType.CUPS, 4));
        ingredients.add(new Ingredient("Tomato Paste", IngredientUnitType.TBSP, 2));
        ingredients.add(new Ingredient("Flour", IngredientUnitType.TBSP, 3));
        ingredients.add(new Ingredient("Olive Oil", IngredientUnitType.TBSP, 3));
        ingredients.add(new Ingredient("Thyme", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Bay Leaves", IngredientUnitType.WHOLE, 2));
        ingredients.add(new Ingredient("Salt", IngredientUnitType.TSP, 2));
        ingredients.add(new Ingredient("Black Pepper", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Green Beans", IngredientUnitType.GRAMS, 200));

        return new Recipe(
                "Hearty Vegetable Stew",
                6,
                Collections.unmodifiableList(ingredients),
                "Dice onions and carrots, and mince garlic. Heat olive oil in "
                        + "a large pot over medium heat. Add onions, carrots, and garlic "
                        + "and cook until softened. Stir in flour and cook for one "
                        + "minute. Add tomato paste and cook for one more minute. Pour "
                        + "in vegetable broth, scraping up any browned bits from the "
                        + "bottom. Add thyme and bay leaves. Bring to a boil, then "
                        + "reduce heat to low. Peel and cube potatoes, add them to the "
                        + "stew along with green beans, and simmer for 30 minutes until "
                        + "vegetables are tender. Remove bay leaves, taste, and adjust "
                        + "seasoning. Serve hot in bowls with crusty bread on the side."
        );
    }

    private static Recipe createFluffyPancakes() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("All Purpose Flour", IngredientUnitType.GRAMS, 1.5));
        ingredients.add(new Ingredient("Milk", IngredientUnitType.CUPS, 1.25));
        ingredients.add(new Ingredient("Egg", IngredientUnitType.WHOLE, 1));
        ingredients.add(new Ingredient("Butter", IngredientUnitType.TBSP, 3));
        ingredients.add(new Ingredient("Sugar", IngredientUnitType.TBSP, 2));
        ingredients.add(new Ingredient("Baking Powder", IngredientUnitType.TSP, 3.5));
        ingredients.add(new Ingredient("Vanilla Extract", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Salt", IngredientUnitType.TSP, 0.25));

        return new Recipe(
                "Fluffy Pancakes",
                4,
                Collections.unmodifiableList(ingredients),
                "In a large bowl, whisk together flour, sugar, baking powder, "
                        + "and salt. In a separate bowl, mix milk, egg, melted butter, "
                        + "and vanilla extract. Pour the wet ingredients into the dry "
                        + "ingredients and stir until just combined — do not overmix. "
                        + "Heat a non-stick pan or griddle over medium heat and lightly "
                        + "grease with butter. Pour about a quarter cup of batter per "
                        + "pancake. Cook until bubbles form on the surface and the "
                        + "edges look set, then flip and cook for another minute. Serve "
                        + "warm with maple syrup and fresh fruit."
        );
    }

    private static Recipe createGarlicBread() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Baguette", IngredientUnitType.WHOLE, 1));
        ingredients.add(new Ingredient("Butter", IngredientUnitType.GRAMS, 100));
        ingredients.add(new Ingredient("Garlic", IngredientUnitType.CLOVES, 4));
        ingredients.add(new Ingredient("Parsley", IngredientUnitType.TBSP, 1));

        return new Recipe(
                "Garlic Bread",
                4,
                Collections.unmodifiableList(ingredients),
                "Preheat oven to 180C. Slice the baguette in half "
                        + "lengthwise. Mix softened butter with minced garlic and "
                        + "chopped parsley. Spread evenly over the cut sides. Wrap in "
                        + "foil and bake for 10 minutes. Unwrap and bake for another 5 "
                        + "minutes until golden and crispy."
        );
    }

    private static Recipe createTomatoSoup() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Canned Crushed Tomatoes", IngredientUnitType.CANS, 2));
        ingredients.add(new Ingredient("Onion", IngredientUnitType.WHOLE, 1));
        ingredients.add(new Ingredient("Garlic", IngredientUnitType.CLOVES, 3));
        ingredients.add(new Ingredient("Vegetable Broth", IngredientUnitType.CUPS, 2));
        ingredients.add(new Ingredient("Heavy Cream", IngredientUnitType.CUPS, 0.5));
        ingredients.add(new Ingredient("Olive Oil", IngredientUnitType.TBSP, 2));
        ingredients.add(new Ingredient("Sugar", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Salt", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Black Pepper", IngredientUnitType.TSP, 0.5));
        ingredients.add(new Ingredient("Fresh Basil", IngredientUnitType.LEAVES, 5));

        return new Recipe(
                "Creamy Tomato Soup",
                4,
                Collections.unmodifiableList(ingredients),
                "Dice onion and mince garlic. Heat olive oil in a pot over "
                        + "medium heat and cook onion until soft. Add garlic and cook "
                        + "for 30 seconds. Pour in crushed tomatoes and vegetable "
                        + "broth. Add sugar, salt, and pepper. Bring to a boil, then "
                        + "reduce heat and simmer for 20 minutes. Use an immersion "
                        + "blender to puree the soup until smooth. Stir in heavy cream "
                        + "and heat gently. Serve in bowls topped with fresh basil "
                        + "leaves and a drizzle of olive oil."
        );
    }

    private static Recipe createGreekSalad() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Cucumber", IngredientUnitType.WHOLE, 1));
        ingredients.add(new Ingredient("Cherry Tomatoes", IngredientUnitType.CUPS, 2));
        ingredients.add(new Ingredient("Red Onion", IngredientUnitType.WHOLE, 0.5));
        ingredients.add(new Ingredient("Feta Cheese", IngredientUnitType.GRAMS, 150));
        ingredients.add(new Ingredient("Kalamata Olives", IngredientUnitType.CUPS, 0.5));
        ingredients.add(new Ingredient("Olive Oil", IngredientUnitType.TBSP, 3));
        ingredients.add(new Ingredient("Lemon Juice", IngredientUnitType.TBSP, 2));
        ingredients.add(new Ingredient("Dried Oregano", IngredientUnitType.TSP, 1));

        return new Recipe(
                "Greek Salad",
                4,
                Collections.unmodifiableList(ingredients),
                "Chop cucumber and halve cherry tomatoes. Thinly slice red "
                        + "onion. Combine vegetables and olives in a large bowl. Crumble "
                        + "feta cheese on top. Whisk together olive oil, lemon juice, and "
                        + "oregano. Drizzle over salad and toss gently. Serve immediately."
        );
    }

    private static Recipe createChocolateChipCookies() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("All Purpose Flour", IngredientUnitType.CUPS, 2.25));
        ingredients.add(new Ingredient("Butter", IngredientUnitType.GRAMS, 225));
        ingredients.add(new Ingredient("Brown Sugar", IngredientUnitType.CUPS, 0.75));
        ingredients.add(new Ingredient("White Sugar", IngredientUnitType.CUPS, 0.25));
        ingredients.add(new Ingredient("Egg", IngredientUnitType.WHOLE, 2));
        ingredients.add(new Ingredient("Vanilla Extract", IngredientUnitType.TSP, 2));
        ingredients.add(new Ingredient("Baking Soda", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Salt", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Chocolate Chips", IngredientUnitType.CUPS, 2));

        return new Recipe(
                "Chocolate Chip Cookies",
                24,
                Collections.unmodifiableList(ingredients),
                "Preheat oven to 375F. Cream together softened butter and both "
                        + "sugars until fluffy. Beat in eggs and vanilla. In a separate "
                        + "bowl, whisk flour, baking soda, and salt. Gradually mix dry "
                        + "ingredients into wet ingredients. Fold in chocolate chips. "
                        + "Drop rounded tablespoons of dough onto ungreased baking "
                        + "sheets. Bake for 9-11 minutes until golden brown. Cool on "
                        + "baking sheet for 2 minutes before transferring to a wire rack."
        );
    }

    private static Recipe createAvocadoToast() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Bread", IngredientUnitType.SLICES, 2));
        ingredients.add(new Ingredient("Avocado", IngredientUnitType.WHOLE, 1));
        ingredients.add(new Ingredient("Lemon Juice", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Salt", IngredientUnitType.TSP, 0.25));
        ingredients.add(new Ingredient("Black Pepper", IngredientUnitType.TSP, 0.25));

        return new Recipe(
                "Avocado Toast",
                1,
                Collections.unmodifiableList(ingredients),
                "Toast bread until golden. Mash avocado with lemon juice, salt, "
                        + "and pepper. Spread generously on toast and serve immediately."
        );
    }

    private static Recipe createChickenFriedRice() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Cooked Rice", IngredientUnitType.CUPS, 4));
        ingredients.add(new Ingredient("Chicken Breast", IngredientUnitType.GRAMS, 300));
        ingredients.add(new Ingredient("Egg", IngredientUnitType.WHOLE, 2));
        ingredients.add(new Ingredient("Frozen Peas and Carrots", IngredientUnitType.CUPS, 1));
        ingredients.add(new Ingredient("Green Onions", IngredientUnitType.WHOLE, 3));
        ingredients.add(new Ingredient("Soy Sauce", IngredientUnitType.TBSP, 3));
        ingredients.add(new Ingredient("Sesame Oil", IngredientUnitType.TSP, 2));
        ingredients.add(new Ingredient("Garlic", IngredientUnitType.CLOVES, 2));
        ingredients.add(new Ingredient("Vegetable Oil", IngredientUnitType.TBSP, 3));

        return new Recipe(
                "Chicken Fried Rice",
                4,
                Collections.unmodifiableList(ingredients),
                "Dice chicken into small pieces. Heat 1 tablespoon oil in a wok "
                        + "over high heat and scramble eggs. Remove and set aside. Add "
                        + "remaining oil and cook chicken until done. Add minced garlic "
                        + "and vegetables, stir-fry for 2 minutes. Add cold rice, "
                        + "breaking up clumps. Stir in soy sauce and sesame oil. Add "
                        + "scrambled eggs and sliced green onions. Toss everything "
                        + "together and serve hot."
        );
    }

    private static Recipe createCapreseSalad() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Tomatoes", IngredientUnitType.WHOLE, 3));
        ingredients.add(new Ingredient("Fresh Mozzarella", IngredientUnitType.GRAMS, 200));
        ingredients.add(new Ingredient("Fresh Basil", IngredientUnitType.LEAVES, 12));
        ingredients.add(new Ingredient("Olive Oil", IngredientUnitType.TBSP, 2));
        ingredients.add(new Ingredient("Balsamic Vinegar", IngredientUnitType.TBSP, 1));
        ingredients.add(new Ingredient("Salt", IngredientUnitType.TSP, 0.5));

        return new Recipe(
                "Caprese Salad",
                2,
                Collections.unmodifiableList(ingredients),
                "Slice tomatoes and mozzarella into rounds. Arrange alternating "
                        + "slices on a platter. Tuck basil leaves between slices. "
                        + "Drizzle with olive oil and balsamic vinegar. Season with "
                        + "salt. Serve at room temperature."
        );
    }

    private static Recipe createBeefTacos() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Ground Beef", IngredientUnitType.GRAMS, 500));
        ingredients.add(new Ingredient("Taco Shells", IngredientUnitType.WHOLE, 8));
        ingredients.add(new Ingredient("Onion", IngredientUnitType.WHOLE, 1));
        ingredients.add(new Ingredient("Garlic", IngredientUnitType.CLOVES, 2));
        ingredients.add(new Ingredient("Tomato", IngredientUnitType.WHOLE, 2));
        ingredients.add(new Ingredient("Lettuce", IngredientUnitType.CUPS, 2));
        ingredients.add(new Ingredient("Cheddar Cheese", IngredientUnitType.CUPS, 1));
        ingredients.add(new Ingredient("Sour Cream", IngredientUnitType.CUPS, 0.5));
        ingredients.add(new Ingredient("Chili Powder", IngredientUnitType.TSP, 2));
        ingredients.add(new Ingredient("Cumin", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Salt", IngredientUnitType.TSP, 1));

        return new Recipe(
                "Beef Tacos",
                4,
                Collections.unmodifiableList(ingredients),
                "Brown ground beef in a skillet over medium-high heat. Add diced "
                        + "onion and minced garlic, cook until soft. Stir in chili "
                        + "powder, cumin, and salt. Add a splash of water and simmer "
                        + "for 5 minutes. Warm taco shells according to package "
                        + "directions. Fill shells with beef mixture. Top with shredded "
                        + "lettuce, diced tomatoes, shredded cheese, and sour cream."
        );
    }

    private static Recipe createMushroomRisotto() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Arborio Rice", IngredientUnitType.CUPS, 1.5));
        ingredients.add(new Ingredient("Mushrooms", IngredientUnitType.GRAMS, 400));
        ingredients.add(new Ingredient("Vegetable Broth", IngredientUnitType.CUPS, 6));
        ingredients.add(new Ingredient("Onion", IngredientUnitType.WHOLE, 1));
        ingredients.add(new Ingredient("Garlic", IngredientUnitType.CLOVES, 3));
        ingredients.add(new Ingredient("White Wine", IngredientUnitType.CUPS, 0.5));
        ingredients.add(new Ingredient("Butter", IngredientUnitType.TBSP, 4));
        ingredients.add(new Ingredient("Parmesan Cheese", IngredientUnitType.GRAMS, 100));
        ingredients.add(new Ingredient("Olive Oil", IngredientUnitType.TBSP, 2));
        ingredients.add(new Ingredient("Fresh Thyme", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Salt", IngredientUnitType.TSP, 1));
        ingredients.add(new Ingredient("Black Pepper", IngredientUnitType.TSP, 0.5));

        return new Recipe(
                "Mushroom Risotto",
                4,
                Collections.unmodifiableList(ingredients),
                "Heat broth in a saucepan and keep warm. Slice mushrooms and "
                        + "saute in 2 tablespoons butter until golden. Set aside. In a "
                        + "large pan, heat olive oil and remaining butter. Cook diced "
                        + "onion until translucent, add minced garlic and rice. Stir "
                        + "for 2 minutes. Pour in wine and stir until absorbed. Add "
                        + "broth one ladle at a time, stirring constantly and waiting "
                        + "for each addition to be absorbed before adding more. This "
                        + "takes about 20-25 minutes. When rice is creamy and al dente, "
                        + "stir in mushrooms, grated Parmesan, thyme, salt, and pepper. "
                        + "Serve immediately garnished with extra Parmesan."
        );
    }

    private static Recipe createPeanutButterSandwich() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Bread", IngredientUnitType.SLICES, 2));
        ingredients.add(new Ingredient("Peanut Butter", IngredientUnitType.TBSP, 2));
        ingredients.add(new Ingredient("Jelly", IngredientUnitType.TBSP, 2));

        return new Recipe(
                "Peanut Butter and Jelly Sandwich",
                1,
                Collections.unmodifiableList(ingredients),
                "Spread peanut butter on one slice of bread and jelly on the "
                        + "other. Press slices together and cut in half diagonally."
        );
    }

    private static Recipe createSpinachArtichokeDip() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Frozen Spinach", IngredientUnitType.GRAMS, 300));
        ingredients.add(new Ingredient("Canned Artichoke Hearts", IngredientUnitType.CANS, 1));
        ingredients.add(new Ingredient("Cream Cheese", IngredientUnitType.GRAMS, 225));
        ingredients.add(new Ingredient("Sour Cream", IngredientUnitType.CUPS, 0.5));
        ingredients.add(new Ingredient("Mayonnaise", IngredientUnitType.CUPS, 0.5));
        ingredients.add(new Ingredient("Parmesan Cheese", IngredientUnitType.CUPS, 0.5));
        ingredients.add(new Ingredient("Mozzarella Cheese", IngredientUnitType.CUPS, 1));
        ingredients.add(new Ingredient("Garlic", IngredientUnitType.CLOVES, 3));
        ingredients.add(new Ingredient("Salt", IngredientUnitType.TSP, 0.5));
        ingredients.add(new Ingredient("Black Pepper", IngredientUnitType.TSP, 0.25));

        return new Recipe(
                "Spinach Artichoke Dip",
                8,
                Collections.unmodifiableList(ingredients),
                "Preheat oven to 375F. Thaw and squeeze excess water from "
                        + "spinach. Drain and chop artichoke hearts. In a large bowl, "
                        + "mix softened cream cheese, sour cream, and mayonnaise until "
                        + "smooth. Stir in spinach, artichokes, minced garlic, half the "
                        + "Parmesan, and half the mozzarella. Season with salt and "
                        + "pepper. Transfer to a baking dish and top with remaining "
                        + "cheeses. Bake for 25-30 minutes until bubbly and golden. "
                        + "Serve hot with tortilla chips or sliced baguette."
        );
    }

    private static Recipe createLemonGarlicShrimp() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Large Shrimp", IngredientUnitType.GRAMS, 500));
        ingredients.add(new Ingredient("Garlic", IngredientUnitType.CLOVES, 5));
        ingredients.add(new Ingredient("Butter", IngredientUnitType.TBSP, 4));
        ingredients.add(new Ingredient("Lemon Juice", IngredientUnitType.TBSP, 3));
        ingredients.add(new Ingredient("White Wine", IngredientUnitType.CUPS, 0.25));
        ingredients.add(new Ingredient("Fresh Parsley", IngredientUnitType.TBSP, 2));
        ingredients.add(new Ingredient("Red Pepper Flakes", IngredientUnitType.TSP, 0.5));
        ingredients.add(new Ingredient("Salt", IngredientUnitType.TSP, 0.5));
        ingredients.add(new Ingredient("Black Pepper", IngredientUnitType.TSP, 0.25));

        return new Recipe(
                "Lemon Garlic Shrimp",
                3,
                Collections.unmodifiableList(ingredients),
                "Pat shrimp dry and season with salt and pepper. Melt butter in "
                        + "a large skillet over medium-high heat. Add minced garlic and "
                        + "red pepper flakes, cook for 30 seconds until fragrant. Add "
                        + "shrimp in a single layer and cook for 2 minutes per side "
                        + "until pink. Remove shrimp to a plate. Add wine and lemon "
                        + "juice to pan, scraping up any browned bits. Simmer for 2 "
                        + "minutes. Return shrimp to pan and toss to coat. Garnish with "
                        + "chopped parsley. Serve over pasta or with crusty bread."
        );
    }
}
