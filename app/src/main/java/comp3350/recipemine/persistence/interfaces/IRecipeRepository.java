package comp3350.recipemine.persistence.interfaces;

import comp3350.recipemine.objects.Recipe;
import java.util.List;

/**
 * Interface for managing recipe data in the repository.
 */
public interface IRecipeRepository {
    /**
     * Retrieves a recipe by its unique identifier.
     * @param recipeId The unique identifier of the recipe to retrieve.
     * @return The Recipe object if found, or null if no recipe with the given ID exists.
     */
    Recipe getRecipeById(int recipeId);

    /**
     * Retrieves all recipes from the repository.
     * @return An unmodifiable list of all Recipe objects in the repository. If there are no recipes,
     * returns an empty list.
     */
    List<Recipe> getAllRecipes();

    /**
     * Retrieves recipes whose title contains the specified query string (case-insensitive).
     * @param query The search query string to match against recipe titles; must not be null.
     * @return An unmodifiable list of Recipe objects whose titles contain the query string. If no
     * recipes match, returns an empty list.
     * @throws IllegalArgumentException If the query string is null.
     */
    List<Recipe> getRecipesByQuery(String query);

    /**
     * Retrieves all recipes that are marked as favorites.
     * @return An unmodifiable list of Recipe objects that are marked as favorites. If there are no favorite
     * recipes, returns an empty list.
     */
    List<Recipe> getFavoriteRecipes();

    /**
     * Adds a new recipe to the repository.
     * @param newRecipe The Recipe object to add; must not be null.
     * @return The unique identifier assigned to the newly added recipe, or -1 if the recipe could
     * not be added.
     * @throws IllegalArgumentException If the newRecipe is null.
     */
    int addRecipe(Recipe newRecipe);

    /**
     * Updates an existing recipe in the repository.
     * @param updatedRecipe The Recipe object containing the updated information; must not be null
     *                      and must have a valid ID that exists in the repository.
     * @return true if the recipe was successfully updated, or false if the recipe could not be updated.
     * @throws IllegalArgumentException If the updatedRecipe is null.
     */
    boolean updateRecipe(Recipe updatedRecipe);

    /**
     * Deletes a recipe from the repository by its unique identifier.
     * @param recipeId The unique identifier of the recipe to delete.
     * @return true if the recipe was successfully deleted, or false if the recipe could not be deleted.
     */
    boolean deleteRecipe(int recipeId);
}
