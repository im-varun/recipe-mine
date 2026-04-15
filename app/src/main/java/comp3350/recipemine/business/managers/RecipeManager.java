package comp3350.recipemine.business.managers;

import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.exceptions.RecipeNotFoundException;
import comp3350.recipemine.exceptions.InvalidIdException;
import comp3350.recipemine.exceptions.InvalidRecipeException;
import comp3350.recipemine.exceptions.RecipeStorageException;
import comp3350.recipemine.exceptions.InvalidSearchException;
import comp3350.recipemine.business.validators.IdValidator;
import comp3350.recipemine.business.validators.RecipeValidator;
import comp3350.recipemine.business.validators.RecipeSearchValidator;
import comp3350.recipemine.business.constants.BusinessExceptionStrings;
import comp3350.recipemine.persistence.interfaces.IRecipeRepository;
import comp3350.recipemine.persistence.interfaces.IIngredientRepository;
import comp3350.recipemine.persistence.interfaces.IRecipeTagRepository;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Manages operations and interactions related to recipes.
 */
public class RecipeManager {
    private final IRecipeRepository recipeRepository;
    private final IIngredientRepository ingredientRepository;
    private final IRecipeTagRepository recipeTagRepository;

    public RecipeManager(IRecipeRepository recipeRepository, IIngredientRepository ingredientRepository, IRecipeTagRepository recipeTagRepository) {
        this.recipeRepository = recipeRepository;
        this.ingredientRepository = ingredientRepository;
        this.recipeTagRepository = recipeTagRepository;
    }

    /**
     * Retrieves all recipes along with their associated ingredients.
     * @return An unmodifiable list of all recipes with ingredients.
     */
    public List<Recipe> getAllRecipes() {
        return stitchRecipesWithIngredients(recipeRepository.getAllRecipes());
    }

    /**
     * Retrieves a specific recipe by its ID, including its ingredients.
     * @param recipeId The ID of the recipe to retrieve.
     * @return The recipe with its ingredients.
     * @throws InvalidIdException If the provided recipe ID is invalid (e.g., negative).
     * @throws RecipeNotFoundException If no recipe with the given ID exists.
     */
    public Recipe getRecipeById(int recipeId) throws InvalidIdException, RecipeNotFoundException {
        IdValidator.validateId(recipeId);

        Recipe recipe = recipeRepository.getRecipeById(recipeId);
        if (recipe == null) {
            throw new RecipeNotFoundException(BusinessExceptionStrings.RECIPE_NOT_FOUND);
        }

        Recipe recipeCopy = new Recipe(recipe);
        List<Ingredient> ingredients = ingredientRepository.getIngredientsByRecipeId(recipeId);

        recipeCopy.setIngredients(deepCopyIngredients(ingredients));

        return recipeCopy;
    }

    /**
     * Adds a new recipe along with its ingredients.
     * @param recipe The recipe to add, including its ingredients.
     * @throws IllegalArgumentException If the recipe or its ingredients are null.
     * @throws InvalidRecipeException If the recipe data is invalid.
     * @throws RecipeStorageException If there is an error storing the recipe or its ingredients.
     */
    public void addRecipe(Recipe recipe) throws InvalidRecipeException, RecipeStorageException {
        RecipeValidator.validateRecipe(recipe);

        int newRecipeId = recipeRepository.addRecipe(recipe);
        if (newRecipeId == -1) {
            throw new RecipeStorageException(BusinessExceptionStrings.RECIPE_ADD_FAILED);
        }

        boolean addSuccess = ingredientRepository.addIngredientsToRecipe(newRecipeId, recipe.getIngredients());
        if (!addSuccess) {
            boolean deleteSuccess = recipeRepository.deleteRecipe(newRecipeId);
            if (!deleteSuccess) {
                throw new RecipeStorageException(BusinessExceptionStrings.RECIPE_CLEANUP_FAILED);
            }

            throw new RecipeStorageException(BusinessExceptionStrings.INGREDIENTS_ADD_FAILED);
        }
    }

    /**
     * Updates an existing recipe and its ingredients.
     * @param recipe The recipe to update, including its ingredients. The recipe must have a valid ID.
     * @throws IllegalArgumentException If the recipe or its ingredients are null.
     * @throws InvalidRecipeException If the recipe data is invalid.
     * @throws RecipeStorageException If there is an error updating the recipe or its ingredients.
     */
    public void updateRecipe(Recipe recipe) throws InvalidRecipeException, RecipeStorageException {
        RecipeValidator.validateRecipe(recipe);

        boolean updateSuccess = recipeRepository.updateRecipe(recipe);
        if (!updateSuccess) {
            throw new RecipeStorageException(BusinessExceptionStrings.RECIPE_UPDATE_FAILED);
        }

        updateSuccess = ingredientRepository.updateIngredientsForRecipe(recipe.getId(), recipe.getIngredients());
        if (!updateSuccess) {
            throw new RecipeStorageException(BusinessExceptionStrings.INGREDIENTS_UPDATE_FAILED);
        }
    }

    /**
     * Deletes a recipe and its associated ingredients by recipe ID.
     * @param recipeId The ID of the recipe to delete.
     * @throws InvalidIdException If the provided recipe ID is invalid (e.g., negative).
     * @throws RecipeStorageException If there is an error deleting the recipe or its ingredients.
     */
    public void deleteRecipe(int recipeId) throws InvalidIdException, RecipeStorageException {
        IdValidator.validateId(recipeId);

        recipeTagRepository.deleteAllTagsFromRecipe(recipeId);

        boolean deleteSuccess = ingredientRepository.deleteIngredientsByRecipeId(recipeId);
        if (!deleteSuccess) {
            throw new RecipeStorageException(BusinessExceptionStrings.INGREDIENTS_DELETE_FAILED);
        }

        deleteSuccess = recipeRepository.deleteRecipe(recipeId);
        if (!deleteSuccess) {
            throw new RecipeStorageException(BusinessExceptionStrings.RECIPE_DELETE_FAILED);
        }
    }

    /**
     * Toggles the favorite status of a recipe by its ID.
     * @param recipeId The ID of the recipe to toggle favorite status for.
     * @throws InvalidIdException If the provided recipe ID is invalid (e.g., negative).
     * @throws RecipeNotFoundException If no recipe with the given ID exists.
     * @throws RecipeStorageException If there is an error updating the recipe's favorite status.
     */
    public void toggleFavorite(int recipeId) throws InvalidIdException, RecipeNotFoundException, RecipeStorageException {
        IdValidator.validateId(recipeId);

        Recipe recipe = recipeRepository.getRecipeById(recipeId);
        if (recipe == null) {
            throw new RecipeNotFoundException(BusinessExceptionStrings.RECIPE_NOT_FOUND);
        }

        recipe.setFavorite(!recipe.isFavorite());

        boolean updateSuccess = recipeRepository.updateRecipe(recipe);
        if (!updateSuccess) {
            throw new RecipeStorageException(BusinessExceptionStrings.RECIPE_UPDATE_FAILED);
        }
    }

    /**
     * Retrieves all favorite recipes along with their associated ingredients.
     * @return An unmodifiable list of favorite recipes with ingredients.
     */
    public List<Recipe> getFavoriteRecipes() {
        return stitchRecipesWithIngredients(recipeRepository.getFavoriteRecipes());
    }

    /**
     * Searches for recipes based on a query string, returning matching recipes with their ingredients.
     * @param query The search query string to match against recipe titles.
     * @return An unmodifiable list of recipes that match the search query, each with their ingredients.
     * @throws IllegalArgumentException If the search query is null.
     * @throws InvalidSearchException If the search query is invalid.
     */
    public List<Recipe> searchRecipes(String query) throws InvalidSearchException {
        RecipeSearchValidator.validateSearch(query);

        return stitchRecipesWithIngredients(recipeRepository.getRecipesByQuery(query.trim()));
    }

    /**
     * Helper method to combine recipe data with their associated ingredients.
     * @param recipes A list of recipes to stitch with their ingredients.
     * @return An unmodifiable list of recipes, each with their associated ingredients included.
     */
    private List<Recipe> stitchRecipesWithIngredients(List<Recipe> recipes) {
        List<Recipe> recipesWithIngredients = new ArrayList<>();
        for (Recipe recipe : recipes) {
            Recipe recipeCopy = new Recipe(recipe);
            List<Ingredient> ingredients = ingredientRepository.getIngredientsByRecipeId(recipeCopy.getId());

            recipeCopy.setIngredients(deepCopyIngredients(ingredients));

            recipesWithIngredients.add(recipeCopy);
        }

        return Collections.unmodifiableList(recipesWithIngredients);
    }

    /**
     * Helper method to create deep copies of ingredient objects to ensure immutability when returned from the manager.
     * @param ingredients The list of ingredients to copy.
     * @return An unmodifiable list of deep-copied ingredients.
     */
    private List<Ingredient> deepCopyIngredients(List<Ingredient> ingredients) {
        List<Ingredient> ingredientsCopy = new ArrayList<>();
        for (Ingredient ingredient : ingredients) {
            ingredientsCopy.add(new Ingredient(ingredient));
        }

        return Collections.unmodifiableList(ingredientsCopy);
    }
}
