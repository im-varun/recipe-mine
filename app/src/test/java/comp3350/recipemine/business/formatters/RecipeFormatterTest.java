package comp3350.recipemine.business.formatters;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;

public class RecipeFormatterTest {
    private Recipe createSampleRecipe() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Ground Beef", "lbs", 1.0));
        ingredients.add(new Ingredient("Tomato Sauce", "cups", 2.0));
        ingredients.add(new Ingredient("Spaghetti", "oz", 16.0));
        return new Recipe(
                "Spaghetti Bolognese",
                4,
                ingredients,
                "Boil water. Cook pasta. Brown beef. Mix with sauce. Serve hot."
        );
    }

    @Test
    public void formatRecipe_standardRecipe_shouldContainAllSections() {
        Recipe recipe = createSampleRecipe();

        String result = RecipeFormatter.formatRecipe(recipe);

        assertTrue(result.contains("Spaghetti Bolognese"));
        assertTrue(result.contains("Serves: 4"));
        assertTrue(result.contains("🛒 INGREDIENTS:"));
        assertTrue(result.contains("📝 DESCRIPTION:"));
        assertTrue(result.contains("Ground Beef"));
        assertTrue(result.contains("Tomato Sauce"));
        assertTrue(result.contains("Spaghetti"));
        assertTrue(result.contains("Boil water."));
    }

    @Test
    public void formatRecipe_emptyIngredientList_shouldFormatWithoutCrashing() {
        Recipe recipe = new Recipe(
                "Plain Recipe",
                2,
                new ArrayList<>(),
                "No ingredients needed."
        );

        String result = RecipeFormatter.formatRecipe(recipe);

        assertNotNull(result);
        assertTrue(result.contains("Plain Recipe"));
        assertTrue(result.contains("Serves: 2"));
        assertTrue(result.contains("🛒 INGREDIENTS:"));
        assertTrue(result.contains("📝 DESCRIPTION:"));
        assertTrue(result.contains("No ingredients needed."));
    }

    @Test
    public void formatRecipe_standardRecipe_shouldHaveCorrectLineBreaks() {
        Recipe recipe = createSampleRecipe();

        String result = RecipeFormatter.formatRecipe(recipe);

        assertTrue(result.contains("🍳"));
        assertTrue(result.contains("\n"));
        assertTrue(result.contains("• 1.0 lbs of Ground Beef\n"));
        assertTrue(result.contains("• 2.0 cups of Tomato Sauce\n"));
        assertTrue(result.contains("• 16.0 oz of Spaghetti\n"));
    }

    @Test
    public void formatRecipe_nullRecipe_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                RecipeFormatter.formatRecipe(null)
        );
    }

    @Test
    public void formatRecipe_exactOutput() {
        Recipe recipe = createSampleRecipe();

        String expected = "🍳 Spaghetti Bolognese\n" +
                "\n" +
                "Serves: 4\n" +
                "\n" +
                "🛒 INGREDIENTS:\n" +
                "• 1.0 lbs of Ground Beef\n" +
                "• 2.0 cups of Tomato Sauce\n" +
                "• 16.0 oz of Spaghetti\n" +
                "\n" +
                "📝 DESCRIPTION:\n" +
                "Boil water. Cook pasta. Brown beef. Mix with sauce. Serve hot.";

        String result = RecipeFormatter.formatRecipe(recipe);

        assertEquals(expected, result);
    }
}
