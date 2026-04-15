package comp3350.recipemine.business.validators;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import comp3350.recipemine.exceptions.InvalidIngredientException;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.IngredientUnitType;

public class IngredientValidatorTest {
    private String validUnit() {
        return IngredientUnitType.getAllUnits().get(0);
    }

    @Test
    public void validateIngredient_nullIngredient_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                IngredientValidator.validateIngredient(null)
        );
    }

    @Test
    public void validateIngredient_nullName_shouldThrowIllegalArgumentException() {
        Ingredient ingredient = new Ingredient(null, validUnit(), 1);

        assertThrows(IllegalArgumentException.class, () ->
                IngredientValidator.validateIngredient(ingredient)
        );
    }

    @Test
    public void validateIngredient_emptyName_shouldThrowInvalidIngredientException() {
        Ingredient ingredient = new Ingredient("", validUnit(), 1);

        assertThrows(InvalidIngredientException.class, () ->
                IngredientValidator.validateIngredient(ingredient)
        );
    }

    @Test
    public void validateIngredient_nameTooShort_shouldThrowInvalidIngredientException() {
        Ingredient ingredient = new Ingredient("a", validUnit(), 1);

        assertThrows(InvalidIngredientException.class, () ->
                IngredientValidator.validateIngredient(ingredient)
        );
    }

    @Test
    public void validateIngredient_nameTooLong_shouldThrowInvalidIngredientException() {
        String longName = "a".repeat(1000);

        Ingredient ingredient = new Ingredient(longName, validUnit(), 1);

        assertThrows(InvalidIngredientException.class, () ->
                IngredientValidator.validateIngredient(ingredient)
        );
    }

    @Test
    public void validateIngredient_invalidNameCharacters_shouldThrowInvalidIngredientException() {
        Ingredient ingredient = new Ingredient("Salt@", validUnit(), 1);

        assertThrows(InvalidIngredientException.class, () ->
                IngredientValidator.validateIngredient(ingredient)
        );
    }

    @Test
    public void validateIngredient_nullUnit_shouldThrowIllegalArgumentException() {
        Ingredient ingredient = new Ingredient("Salt", null, 1);

        assertThrows(IllegalArgumentException.class, () ->
                IngredientValidator.validateIngredient(ingredient)
        );
    }

    @Test
    public void validateIngredient_invalidUnit_shouldThrowInvalidIngredientException() {
        Ingredient ingredient = new Ingredient("Salt", "invalidUnit", 1);

        assertThrows(InvalidIngredientException.class, () ->
                IngredientValidator.validateIngredient(ingredient)
        );
    }

    @Test
    public void validateIngredient_invalidQuantity_shouldThrowInvalidIngredientException() {
        Ingredient ingredient = new Ingredient("Salt", validUnit(), 0);

        assertThrows(InvalidIngredientException.class, () ->
                IngredientValidator.validateIngredient(ingredient)
        );
    }

    @Test
    public void validateIngredient_negativeQuantity_shouldThrowInvalidIngredientException() {
        Ingredient ingredient = new Ingredient("Salt", validUnit(), -5);

        assertThrows(InvalidIngredientException.class, () ->
                IngredientValidator.validateIngredient(ingredient)
        );
    }

    @Test
    public void validateIngredient_validIngredient_shouldNotThrowException() {
        Ingredient ingredient = new Ingredient("Salt", validUnit(), 1);

        assertDoesNotThrow(() ->
                IngredientValidator.validateIngredient(ingredient)
        );
    }
}
