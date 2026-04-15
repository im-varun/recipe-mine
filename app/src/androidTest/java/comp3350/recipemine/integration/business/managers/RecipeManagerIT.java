package comp3350.recipemine.integration.business.managers;

import android.content.Context;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import java.util.ArrayList;
import java.util.List;

import comp3350.recipemine.business.managers.RecipeManager;
import comp3350.recipemine.exceptions.RecipeNotFoundException;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.persistence.real.IngredientRepositoryReal;
import comp3350.recipemine.persistence.real.RealDatabaseHelper;
import comp3350.recipemine.persistence.real.RecipeRepositoryReal;
import comp3350.recipemine.persistence.real.RecipeTagRepositoryReal;

@RunWith(AndroidJUnit4.class)
public class RecipeManagerIT {
    private static final String TEST_DB_NAME = "recipemine_test.db";
    private RealDatabaseHelper dbHelper;
    private RecipeManager recipeManager;
    private int testRecipeId;

    @Before
    public void setUp() {
        Context context = ApplicationProvider.getApplicationContext();
        context.deleteDatabase(TEST_DB_NAME);

        dbHelper = new RealDatabaseHelper(context, TEST_DB_NAME);
        RecipeRepositoryReal recipeRepo = new RecipeRepositoryReal(dbHelper);
        IngredientRepositoryReal ingredientRepo = new IngredientRepositoryReal(dbHelper);
        RecipeTagRepositoryReal recipeTagRepo = new RecipeTagRepositoryReal(dbHelper);
        recipeManager = new RecipeManager(recipeRepo, ingredientRepo, recipeTagRepo);

        List<Recipe> seededRecipes = recipeManager.getAllRecipes();
        assertFalse("Database must be seeded with recipes for tests to run", seededRecipes.isEmpty());
        testRecipeId = seededRecipes.get(0).getId();
    }

    @After
    public void tearDown() {
        dbHelper.close();

        Context context = ApplicationProvider.getApplicationContext();
        context.deleteDatabase(TEST_DB_NAME);
    }

    private Recipe createIntegrationRecipe() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Integration Salt", "tsp", 1.5));
        ingredients.add(new Ingredient("Integration Pepper", "tsp", 0.5));
        return new Recipe("Integration Soup", 4, ingredients, "Mix and boil.");
    }

    @Test
    public void getAllRecipes_initialState_shouldReturnSeededRecipesWithIngredients() {
        List<Recipe> recipes = recipeManager.getAllRecipes();

        assertNotNull(recipes);
        assertFalse("Seeded database should contain recipes", recipes.isEmpty());

        Recipe firstRecipe = recipes.get(0);

        assertNotNull(firstRecipe.getIngredients());
        assertFalse("Seeded recipe should have ingredients attached", firstRecipe.getIngredients().isEmpty());
    }

    @Test
    public void addRecipe_validRecipe_shouldPersistRecipeAndIngredients() {
        Recipe newRecipe = createIntegrationRecipe();
        int initialSize = recipeManager.getAllRecipes().size();

        try {
            recipeManager.addRecipe(newRecipe);
        } catch (Exception e) {
            fail("Adding a valid recipe should not throw an exception: " + e.getMessage());
        }

        List<Recipe> recipes = recipeManager.getAllRecipes();
        assertEquals(initialSize + 1, recipes.size());

        boolean found = false;
        for (Recipe r : recipes) {
            if (r.getTitle().equals("Integration Soup")) {
                found = true;
                assertEquals(2, r.getIngredients().size());
                assertEquals("Integration Salt", r.getIngredients().get(0).getName());
                break;
            }
        }

        assertTrue("Newly added recipe was not found in the database", found);
    }

    @Test
    public void getRecipeById_validId_shouldReturnRecipeWithIngredients() throws Exception {
        Recipe recipe = recipeManager.getRecipeById(testRecipeId);

        assertNotNull(recipe);
        assertEquals(testRecipeId, recipe.getId());
        assertFalse("Ingredients should be stitched to the fetched recipe", recipe.getIngredients().isEmpty());
    }

    @Test
    public void updateRecipe_validChanges_shouldUpdateInDatabase() throws Exception {
        Recipe recipeToUpdate = recipeManager.getRecipeById(testRecipeId);
        boolean initialFavoriteStatus = recipeToUpdate.isFavorite();

        recipeToUpdate.setFavorite(!initialFavoriteStatus);

        List<Ingredient> newIngredients = new ArrayList<>();
        newIngredients.add(new Ingredient("New Integration Spice", "tbsp", 3.0));
        recipeToUpdate.setIngredients(newIngredients);

        try {
            recipeManager.updateRecipe(recipeToUpdate);
        } catch (Exception e) {
            fail("Updating a valid recipe should not throw an exception: " + e.getMessage());
        }

        Recipe updatedRecipe = recipeManager.getRecipeById(testRecipeId);

        assertEquals(!initialFavoriteStatus, updatedRecipe.isFavorite());

        assertEquals(1, updatedRecipe.getIngredients().size());
        assertEquals("New Integration Spice", updatedRecipe.getIngredients().get(0).getName());
    }

    @Test
    public void deleteRecipe_validId_shouldRemoveFromDatabase() {
        try {
            recipeManager.deleteRecipe(testRecipeId);
        } catch (Exception e) {
            fail("Deleting an existing recipe should not throw an exception: " + e.getMessage());
        }

        assertThrows(RecipeNotFoundException.class, () ->
                recipeManager.getRecipeById(testRecipeId)
        );
    }

    @Test
    public void toggleFavorite_validId_shouldUpdateFavoriteStatusInDatabase() throws Exception {
        Recipe initialRecipe = recipeManager.getRecipeById(testRecipeId);
        boolean initialFavoriteStatus = initialRecipe.isFavorite();

        try {
            recipeManager.toggleFavorite(testRecipeId);
        } catch (Exception e) {
            fail("Toggling favorite should not throw an exception: " + e.getMessage());
        }

        Recipe toggledRecipe = recipeManager.getRecipeById(testRecipeId);

        assertEquals(!initialFavoriteStatus, toggledRecipe.isFavorite());
    }

    @Test
    public void searchRecipes_validQuery_shouldReturnMatchesFromDatabase() {
        Recipe newRecipe = createIntegrationRecipe();
        try {
            recipeManager.addRecipe(newRecipe);
        } catch (Exception e) {
            fail("Setup failed");
        }

        try {
            List<Recipe> searchResults = recipeManager.searchRecipes("Integration");
            assertFalse(searchResults.isEmpty());

            boolean foundMatch = false;
            for (Recipe r : searchResults) {
                if (r.getTitle().equals("Integration Soup")) {
                    foundMatch = true;
                    break;
                }
            }

            assertTrue("Search did not return the expected recipe", foundMatch);

        } catch (Exception e) {
            fail("Searching valid query should not throw an exception: " + e.getMessage());
        }
    }
}
