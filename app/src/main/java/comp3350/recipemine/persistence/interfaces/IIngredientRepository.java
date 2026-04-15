package comp3350.recipemine.persistence.interfaces;

import comp3350.recipemine.objects.Ingredient;
import java.util.List;

/**
 * Interface for managing ingredient data in the repository.
 */
public interface IIngredientRepository {
    /**
     * Retrieves a list of ingredients associated with a specific recipe ID.
     * @param recipeId The unique identifier of the recipe for which to retrieve ingredients.
     * @return An unmodifiable list of Ingredient objects associated with the specified recipe ID. If
     * there are no ingredients for the given recipe ID, returns an empty list.
     */
    List<Ingredient> getIngredientsByRecipeId(int recipeId);

    /**
     * Adds a list of ingredients to a specific recipe identified by its unique ID.
     * @param recipeId The unique identifier of the recipe to which the ingredients will be added.
     * @param ingredients The list of Ingredient objects to add to the specified recipe; must not be null.
     * @return true if the ingredients were successfully added to the recipe, or false if the ingredients
     * could not be added.
     * @throws IllegalArgumentException If the ingredients is null.
     */
    boolean addIngredientsToRecipe(int recipeId, List<Ingredient> ingredients);

    /**
     * Updates the list of ingredients for a specific recipe identified by its unique ID.
     * @param recipeId The unique identifier of the recipe for which to update ingredients.
     * @param updatedIngredients The new list of Ingredient objects to associate with the specified
     *                           recipe; must not be null.
     * @return true if the ingredients were successfully updated for the recipe, or false if the
     * ingredients could not be updated.
     * @throws IllegalArgumentException If the updatedIngredients is null.
     */
    boolean updateIngredientsForRecipe(int recipeId, List<Ingredient> updatedIngredients);

    /**
     * Deletes all ingredients associated with a specific recipe ID.
     * @param recipeId The unique identifier of the recipe for which to delete ingredients.
     * @return true If the ingredients were successfully deleted, or false if the ingredients could
     * not be deleted.
     */
    boolean deleteIngredientsByRecipeId(int recipeId);
}
