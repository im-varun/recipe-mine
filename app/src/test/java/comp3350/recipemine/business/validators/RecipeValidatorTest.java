package comp3350.recipemine.business.validators;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.ArrayList;

import comp3350.recipemine.exceptions.InvalidRecipeException;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;

public class RecipeValidatorTest {
    private Ingredient validIngredient() {
        return new Ingredient("Salt", "tsp", 1);
    }

    private Recipe validRecipe() {
        List<Ingredient> ingredients = List.of(
                new Ingredient("Salt", "tsp", 1),
                new Ingredient("Pepper", "tsp", 1)
        );

        return new Recipe(
                "Pancakes",
                4,
                ingredients,
                "Mix ingredients and cook on a pan until golden brown."
        );
    }

    @Test
    public void validateRecipe_nullRecipe_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                RecipeValidator.validateRecipe(null)
        );
    }

    @Test
    public void validateRecipe_nullTitle_shouldThrowException() {
        Recipe recipe = new Recipe(null, 2, List.of(validIngredient()), "desc");

        assertThrows(IllegalArgumentException.class, () ->
                RecipeValidator.validateRecipe(recipe)
        );
    }

    @Test
    public void validateRecipe_emptyTitle_shouldThrowInvalidRecipeException() {
        Recipe recipe = new Recipe("", 2, List.of(validIngredient()), "desc");

        assertThrows(InvalidRecipeException.class, () ->
                RecipeValidator.validateRecipe(recipe)
        );
    }

    @Test
    public void validateRecipe_titleTooShort_shouldThrowInvalidRecipeException() {
        Recipe recipe = new Recipe("a", 2, List.of(validIngredient()), "desc");

        assertThrows(InvalidRecipeException.class, () ->
                RecipeValidator.validateRecipe(recipe)
        );
    }

    @Test
    public void validateRecipe_titleTooLong_shouldThrowInvalidRecipeException() {
        String longTitle = "a".repeat(1000);
        Recipe recipe = new Recipe(longTitle, 2, List.of(validIngredient()), "desc");

        assertThrows(InvalidRecipeException.class, () ->
                RecipeValidator.validateRecipe(recipe)
        );
    }

    @Test
    public void validateRecipe_invalidTitleCharacters_shouldThrowInvalidRecipeException() {
        Recipe recipe = new Recipe("Pasta@", 2, List.of(validIngredient()), "desc");

        assertThrows(InvalidRecipeException.class, () ->
                RecipeValidator.validateRecipe(recipe)
        );
    }

    @Test
    public void validateRecipe_invalidServings_shouldThrowInvalidRecipeException() {
        Recipe recipe = new Recipe("Pasta", 0, List.of(validIngredient()), "desc");

        assertThrows(InvalidRecipeException.class, () ->
                RecipeValidator.validateRecipe(recipe)
        );
    }

    @Test
    public void validateRecipe_nullDescription_shouldThrowException() {
        Recipe recipe = new Recipe("Pasta", 2, List.of(validIngredient()), null);

        assertThrows(IllegalArgumentException.class, () ->
                RecipeValidator.validateRecipe(recipe)
        );
    }

    @Test
    public void validateRecipe_emptyDescription_shouldThrowInvalidRecipeException() {
        Recipe recipe = new Recipe("Pasta", 2, List.of(validIngredient()), "");

        assertThrows(InvalidRecipeException.class, () ->
                RecipeValidator.validateRecipe(recipe)
        );
    }

    @Test
    public void validateRecipe_nullIngredients_shouldThrowException() {
        Recipe recipe = new Recipe("Pasta", 2, null, "desc");

        assertThrows(IllegalArgumentException.class, () ->
                RecipeValidator.validateRecipe(recipe)
        );
    }

    @Test
    public void validateRecipe_emptyIngredients_shouldThrowInvalidRecipeException() {
        Recipe recipe = new Recipe("Pasta", 2, new ArrayList<>(), "desc");

        assertThrows(InvalidRecipeException.class, () ->
                RecipeValidator.validateRecipe(recipe)
        );
    }

    @Test
    public void validateRecipe_invalidIngredient_shouldThrowInvalidRecipeException() {
        Ingredient badIngredient = new Ingredient("", "tsp", 1);

        Recipe recipe = new Recipe(
                "Pasta",
                2,
                List.of(badIngredient),
                "desc"
        );

        assertThrows(InvalidRecipeException.class, () ->
                RecipeValidator.validateRecipe(recipe)
        );
    }

    @Test
    public void validateRecipe_validRecipe_shouldNotThrowException() {
        Recipe recipe = validRecipe();

        assertDoesNotThrow(() ->
                RecipeValidator.validateRecipe(recipe)
        );
    }
}