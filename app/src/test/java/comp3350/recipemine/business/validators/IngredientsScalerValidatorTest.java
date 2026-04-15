package comp3350.recipemine.business.validators;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.ArrayList;

import comp3350.recipemine.exceptions.InvalidScalingException;
import comp3350.recipemine.objects.Ingredient;

public class IngredientsScalerValidatorTest {
    private List<Ingredient> validIngredients() {
        return List.of(
                new Ingredient("Salt", "tsp", 1),
                new Ingredient("Sugar", "cup", 2)
        );
    }

    @Test
    public void validateScaling_nullIngredients_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                IngredientsScalerValidator.validateScaling(null, 2, 4)
        );
    }

    @Test
    public void validateScaling_emptyIngredients_shouldThrowInvalidScalingException() {
        assertThrows(InvalidScalingException.class, () ->
                IngredientsScalerValidator.validateScaling(new ArrayList<>(), 2, 4)
        );
    }

    @Test
    public void validateScaling_originalServingsZero_shouldThrowInvalidScalingException() {
        assertThrows(InvalidScalingException.class, () ->
                IngredientsScalerValidator.validateScaling(validIngredients(), 0, 4)
        );
    }

    @Test
    public void validateScaling_targetServingsZero_shouldThrowInvalidScalingException() {
        assertThrows(InvalidScalingException.class, () ->
                IngredientsScalerValidator.validateScaling(validIngredients(), 4, 0)
        );
    }

    @Test
    public void validateScaling_negativeOriginalServings_shouldThrowInvalidScalingException() {
        assertThrows(InvalidScalingException.class, () ->
                IngredientsScalerValidator.validateScaling(validIngredients(), -2, 4)
        );
    }

    @Test
    public void validateScaling_negativeTargetServings_shouldThrowInvalidScalingException() {
        assertThrows(InvalidScalingException.class, () ->
                IngredientsScalerValidator.validateScaling(validIngredients(), 4, -3)
        );
    }

    @Test
    public void validateScaling_validInputs_shouldNotThrowException() {
        assertDoesNotThrow(() ->
                IngredientsScalerValidator.validateScaling(validIngredients(), 2, 4)
        );
    }
}
