package comp3350.recipemine.business.managers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.exceptions.InvalidScalingException;

public class IngredientsScalerManagerTest {
    private IngredientsScalerManager scalerManager;

    @BeforeEach
    public void setUp() {
        scalerManager = new IngredientsScalerManager();
    }

    private List<Ingredient> createValidIngredients() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Flour", "cups", 2.0));
        ingredients.add(new Ingredient("Sugar", "tbsp", 1.5));
        return ingredients;
    }

    @Test
    public void getScaledIngredients_nullIngredients_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                scalerManager.getScaledIngredients(null, 2, 4)
        );
    }

    @Test
    public void getScaledIngredients_emptyIngredients_shouldThrowInvalidScalingException() {
        assertThrows(InvalidScalingException.class, () ->
                scalerManager.getScaledIngredients(new ArrayList<>(), 2, 4)
        );
    }

    @Test
    public void getScaledIngredients_invalidServings_shouldThrowInvalidScalingException() {
        assertThrows(InvalidScalingException.class, () ->
                scalerManager.getScaledIngredients(createValidIngredients(), 0, 4)
        );
    }

    @Test
    public void getScaledIngredients_scaleUp_shouldIncreaseQuantities() {
        List<Ingredient> original = createValidIngredients();

        List<Ingredient> scaled = scalerManager.getScaledIngredients(original, 2, 4);

        assertEquals(4.0, scaled.get(0).getQuantity());
        assertEquals(3.0, scaled.get(1).getQuantity());

        assertEquals("Flour", scaled.get(0).getName());
        assertEquals("cups", scaled.get(0).getUnit());
    }

    @Test
    public void getScaledIngredients_scaleDown_shouldDecreaseQuantities() {
        List<Ingredient> original = createValidIngredients();

        List<Ingredient> scaled = scalerManager.getScaledIngredients(original, 2, 1);

        assertEquals(1.0, scaled.get(0).getQuantity());
        assertEquals(0.75, scaled.get(1).getQuantity());
    }

    @Test
    public void getScaledIngredients_sameServings_shouldKeepQuantitiesSame() {
        List<Ingredient> original = createValidIngredients();

        List<Ingredient> scaled = scalerManager.getScaledIngredients(original, 2, 2);

        assertEquals(2.0, scaled.get(0).getQuantity());
        assertEquals(1.5, scaled.get(1).getQuantity());
    }

    @Test
    public void getScaledIngredients_fractionalScaling_shouldRoundToTwoDecimalPlaces() {
        List<Ingredient> original = new ArrayList<>();
        original.add(new Ingredient("Salt", "tsp", 1.0));
        original.add(new Ingredient("Pepper", "tsp", 2.0));

        List<Ingredient> scaled = scalerManager.getScaledIngredients(original, 3, 4);

        assertEquals(1.33, scaled.get(0).getQuantity());
        assertEquals(2.67, scaled.get(1).getQuantity());
    }
}
