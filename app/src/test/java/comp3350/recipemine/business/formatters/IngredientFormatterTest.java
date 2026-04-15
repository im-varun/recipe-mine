package comp3350.recipemine.business.formatters;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import comp3350.recipemine.objects.Ingredient;

public class IngredientFormatterTest {
    @Test
    public void formatIngredient_validIngredient_shouldFormatCorrectly() {
        Ingredient ingredient = new Ingredient("Ground Beef", "lbs", 1.0);

        String result = IngredientFormatter.formatIngredient(ingredient);

        assertTrue(result.contains("Ground Beef"));
        assertTrue(result.contains("lbs"));
        assertTrue(result.contains("1.0"));
        assertTrue(result.contains("•"));
        assertTrue(result.contains(" of "));
    }

    @Test
    public void formatIngredient_nullIngredient_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                IngredientFormatter.formatIngredient(null)
        );
    }

    @Test
    public void formatIngredient_exactOutput() {
        Ingredient ingredient = new Ingredient("Ground Beef", "lbs", 1.0);

        String result = IngredientFormatter.formatIngredient(ingredient);

        assertEquals("• 1.0 lbs of Ground Beef\n", result);
    }
}
