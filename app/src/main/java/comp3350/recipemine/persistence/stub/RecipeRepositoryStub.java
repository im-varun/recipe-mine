package comp3350.recipemine.persistence.stub;

import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.devutils.NullInvariant;
import comp3350.recipemine.persistence.interfaces.IRecipeRepository;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * A stub database implementation of the IRecipeRepository interface.
 */
public class RecipeRepositoryStub implements IRecipeRepository {
    private final List<Recipe> recipes;
    private int nextId;

    public RecipeRepositoryStub(List<Recipe> seedRecipes) {
        recipes = new ArrayList<>();
        nextId = 1;

        if (seedRecipes != null) {
            for (Recipe recipe : seedRecipes) {
                recipes.add(cloneRecipeStateWithId(nextId++, recipe));
            }
        }
    }

    @Override
    public Recipe getRecipeById(int recipeId) {
        int index = getRecipeIndexById(recipeId);
        if (index != -1) {
            Recipe recipe = recipes.get(index);
            return cloneRecipeState(recipe);
        }

        return null;
    }

    @Override
    public List<Recipe> getAllRecipes() {
        List<Recipe> allRecipes = new ArrayList<>();
        for (Recipe recipe : recipes) {
            allRecipes.add(cloneRecipeState(recipe));
        }

        return Collections.unmodifiableList(allRecipes);
    }

    @Override
    public List<Recipe> getRecipesByQuery(String query) {
        NullInvariant.checkNullInvariant(query, DeveloperExceptionStrings.SEARCH_QUERY_NULL);

        String lowerCaseQuery = query.toLowerCase();
        List<Recipe> matchingRecipes = new ArrayList<>();
        for (Recipe recipe : recipes) {
            if (recipe.getTitle().toLowerCase().contains(lowerCaseQuery)) {
                matchingRecipes.add(cloneRecipeState(recipe));
            }
        }

        return Collections.unmodifiableList(matchingRecipes);
    }

    @Override
    public List<Recipe> getFavoriteRecipes() {
        List<Recipe> favoriteRecipes = new ArrayList<>();
        for (Recipe recipe : recipes) {
            if (recipe.isFavorite()) {
                favoriteRecipes.add(cloneRecipeState(recipe));
            }
        }

        return Collections.unmodifiableList(favoriteRecipes);
    }

    @Override
    public int addRecipe(Recipe newRecipe) {
        NullInvariant.checkNullInvariant(newRecipe, DeveloperExceptionStrings.RECIPE_NULL);

        Recipe recipeToAdd = cloneRecipeStateWithId(nextId++, newRecipe);
        boolean addSuccess = recipes.add(recipeToAdd);
        if (!addSuccess) {
            nextId--;
            return -1;
        }

        return recipeToAdd.getId();
    }

    @Override
    public boolean updateRecipe(Recipe updatedRecipe) {
        NullInvariant.checkNullInvariant(updatedRecipe, DeveloperExceptionStrings.RECIPE_NULL);

        int index = getRecipeIndexById(updatedRecipe.getId());
        if (index != -1) {
            recipes.set(index, cloneRecipeState(updatedRecipe));
            return true;
        }

        return false;
    }

    @Override
    public boolean deleteRecipe(int recipeId) {
        int index = getRecipeIndexById(recipeId);
        if (index != -1) {
            recipes.remove(index);
            return true;
        }

        return false;
    }

    private int getRecipeIndexById(int recipeId) {
        for (int i = 0; i < recipes.size(); i++) {
            if (recipes.get(i).getId() == recipeId) {
                return i;
            }
        }

        return -1;
    }

    private Recipe cloneRecipeState(Recipe recipe) {
        return new Recipe(recipe.getId(), recipe.getTitle(), recipe.getServings(), recipe.getDescription(), recipe.isFavorite());
    }

    private Recipe cloneRecipeStateWithId(int recipeId, Recipe recipe) {
        return new Recipe(recipeId, recipe.getTitle(), recipe.getServings(), recipe.getDescription(), recipe.isFavorite());
    }
}
