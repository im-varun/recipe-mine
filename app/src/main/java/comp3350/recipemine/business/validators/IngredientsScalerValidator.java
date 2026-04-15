package comp3350.recipemine.business.validators;

import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.exceptions.InvalidScalingException;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.devutils.NullInvariant;
import comp3350.recipemine.business.constants.BusinessExceptionStrings;

import java.util.List;

/**
 * A validator class for validating the scaling of ingredients in a recipe.
 */
public class IngredientsScalerValidator {
    private IngredientsScalerValidator() {}

    /**
     * Validates the scaling of ingredients for a recipe.
     * @param ingredients The list of ingredients to be scaled.
     * @param originalServings The original number of servings for the recipe.
     * @param targetServings The target number of servings for the recipe.
     * @throws IllegalArgumentException If the ingredients list is null.
     * @throws InvalidScalingException If the ingredients list is empty, or if the original or
     * target servings are not positive integers.
     */
    public static void validateScaling(List<Ingredient> ingredients, int originalServings, int targetServings) throws InvalidScalingException {
        checkIngredients(ingredients);
        checkServings(originalServings, targetServings);
    }

    /**
     * Checks the validity of the ingredients list for scaling.
     * @param ingredients The list of ingredients to be checked.
     * @throws IllegalArgumentException If the ingredients list is null.
     * @throws InvalidScalingException If the ingredients list is empty.
     */
    private static void checkIngredients(List<Ingredient> ingredients) throws InvalidScalingException {
        checkIngredientsNull(ingredients);
        checkIngredientsEmpty(ingredients);
    }

    /**
     * Checks if the ingredients list is null.
     * @param ingredients The list of ingredients to be checked.
     * @throws IllegalArgumentException If the ingredients list is null.
     */
    private static void checkIngredientsNull(List<Ingredient> ingredients) {
        NullInvariant.checkNullInvariant(ingredients, DeveloperExceptionStrings.RECIPE_INGREDIENTS_NULL);
    }

    /**
     * Checks if the ingredients list is empty.
     * @param ingredients The list of ingredients to be checked.
     * @throws InvalidScalingException If the ingredients list is empty.
     */
    private static void checkIngredientsEmpty(List<Ingredient> ingredients) throws InvalidScalingException {
        if (ingredients.isEmpty()) {
            throw new InvalidScalingException(BusinessExceptionStrings.SCALING_INGREDIENTS_EMPTY);
        }
    }

    /**
     * Checks the validity of the servings for scaling.
     * @param originalServings The original number of servings for the recipe.
     * @param targetServings The target number of servings for the recipe.
     * @throws InvalidScalingException If the original or target servings are not positive integers.
     */
    private static void checkServings(int originalServings, int targetServings) throws InvalidScalingException {
        if (originalServings <= 0 || targetServings <= 0) {
            throw new InvalidScalingException(BusinessExceptionStrings.SCALING_SERVINGS_INVALID);
        }
    }
}
