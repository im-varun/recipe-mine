package comp3350.recipemine.business.managers;

import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.exceptions.InvalidScalingException;
import comp3350.recipemine.business.validators.IngredientsScalerValidator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Manages the scaling of ingredients for recipes based on the original and target number of servings.
 */
public class IngredientsScalerManager {
    public IngredientsScalerManager() {}

    /**
     * Scales the list of ingredients based on the original and target servings.
     * @param ingredients The list of ingredients to be scaled.
     * @param originalServings The original number of servings for the recipe.
     * @param targetServings The desired number of servings for the recipe.
     * @return An unmodifiable list of scaled ingredients.
     * @throws IllegalArgumentException If the ingredients list is null.
     * @throws InvalidScalingException If the input parameters are invalid (e.g., negative servings,
     * empty ingredient list).
     */
    public List<Ingredient> getScaledIngredients(List<Ingredient> ingredients, int originalServings, int targetServings) throws InvalidScalingException {
        IngredientsScalerValidator.validateScaling(ingredients, originalServings, targetServings);

        double scalingFactor = calculateScalingFactor(originalServings, targetServings);

        return scaleIngredients(ingredients, scalingFactor);
    }

    /**
     * Calculates the scaling factor based on the original and target servings.
     * @param originalServings The original number of servings for the recipe.
     * @param targetServings The desired number of servings for the recipe.
     * @return The scaling factor to be applied to the ingredient quantities.
     */
    private double calculateScalingFactor(int originalServings, int targetServings) {
        return (double) targetServings / originalServings;
    }

    /**
     * Scales the ingredient quantities based on the provided scaling factor.
     * @param ingredients The list of ingredients to be scaled.
     * @param scalingFactor The factor by which to scale the ingredient quantities.
     * @return An unmodifiable list of scaled ingredients with updated quantities.
     */
    private List<Ingredient> scaleIngredients(List<Ingredient> ingredients, double scalingFactor) {
        List<Ingredient> scaledIngredients = new ArrayList<>();

        for (Ingredient ingredient : ingredients) {
            double scaledQuantity = calculateScaledQuantity(ingredient.getQuantity(), scalingFactor);
            Ingredient scaledIngredient = new Ingredient(ingredient.getName(), ingredient.getUnit(), scaledQuantity);
            scaledIngredients.add(scaledIngredient);
        }

        return Collections.unmodifiableList(scaledIngredients);
    }

    /**
     * Calculates the scaled quantity for an ingredient based on the original quantity and scaling factor.
     * @param originalQuantity The original quantity of the ingredient.
     * @param scalingFactor The factor by which to scale the ingredient quantity.
     * @return The scaled quantity, rounded to two decimal places for precision.
     */
    private double calculateScaledQuantity(double originalQuantity, double scalingFactor) {
        return roundToTwoDecimalPlaces(originalQuantity * scalingFactor);
    }

    /**
     * Rounds a double value to two decimal places for better readability and precision.
     * @param value The value to be rounded.
     * @return The value rounded to two decimal places.
     */
    private double roundToTwoDecimalPlaces(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
