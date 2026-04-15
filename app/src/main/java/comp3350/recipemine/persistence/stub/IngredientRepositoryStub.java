package comp3350.recipemine.persistence.stub;

import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.devutils.NullInvariant;
import comp3350.recipemine.persistence.interfaces.IIngredientRepository;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

/**
 * A stub database implementation of the IIngredientRepository interface.
 */
public class IngredientRepositoryStub implements IIngredientRepository {
    private final Map<Integer, List<Ingredient>> ingredientsWithRecipeId;

    public IngredientRepositoryStub() {
        ingredientsWithRecipeId = new HashMap<>();
    }

    @Override
    public List<Ingredient> getIngredientsByRecipeId(int recipeId) {
        if (!ingredientsWithRecipeId.containsKey(recipeId)) {
            return Collections.emptyList();
        }

        List<Ingredient> ingredients = ingredientsWithRecipeId.get(recipeId);
        List<Ingredient> ingredientsCopy = new ArrayList<>();
        for (Ingredient ingredient : ingredients) {
            ingredientsCopy.add(new Ingredient(ingredient));
        }

        return Collections.unmodifiableList(ingredientsCopy);
    }

    @Override
    public boolean addIngredientsToRecipe(int recipeId, List<Ingredient> ingredients) {
        NullInvariant.checkNullInvariant(ingredients, DeveloperExceptionStrings.RECIPE_INGREDIENTS_NULL);

        List<Ingredient> ingredientsToAdd = new ArrayList<>();
        for (Ingredient ingredient : ingredients) {
            NullInvariant.checkNullInvariant(ingredient, DeveloperExceptionStrings.INGREDIENT_NULL);
            ingredientsToAdd.add(new Ingredient(ingredient));
        }

        ingredientsWithRecipeId.put(recipeId, ingredientsToAdd);

        return true;
    }

    @Override
    public boolean updateIngredientsForRecipe(int recipeId, List<Ingredient> updatedIngredients) {
        NullInvariant.checkNullInvariant(updatedIngredients, DeveloperExceptionStrings.RECIPE_INGREDIENTS_NULL);

        List<Ingredient> ingredientsToUpdate = new ArrayList<>();
        for (Ingredient ingredient : updatedIngredients) {
            NullInvariant.checkNullInvariant(ingredient, DeveloperExceptionStrings.INGREDIENT_NULL);
            ingredientsToUpdate.add(new Ingredient(ingredient));
        }

        ingredientsWithRecipeId.put(recipeId, ingredientsToUpdate);

        return true;
    }

    @Override
    public boolean deleteIngredientsByRecipeId(int recipeId) {
        if (!ingredientsWithRecipeId.containsKey(recipeId)) {
            return false;
        }

        List<Ingredient> removed = ingredientsWithRecipeId.remove(recipeId);

        return removed != null && !removed.isEmpty();
    }
}
