package comp3350.recipemine.business.managers;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import comp3350.recipemine.business.constants.BusinessExceptionStrings;
import comp3350.recipemine.exceptions.InvalidRecipeException;
import comp3350.recipemine.exceptions.InvalidSearchException;
import comp3350.recipemine.exceptions.RecipeNotFoundException;
import comp3350.recipemine.exceptions.RecipeStorageException;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.persistence.interfaces.IIngredientRepository;
import comp3350.recipemine.persistence.interfaces.IRecipeRepository;
import comp3350.recipemine.persistence.interfaces.IRecipeTagRepository;

@ExtendWith(MockitoExtension.class)
public class RecipeManagerTest {
    @Mock private IRecipeRepository recipeRepo;
    @Mock private IIngredientRepository ingredientRepo;
    @Mock private IRecipeTagRepository recipeTagRepo;

    private RecipeManager recipeManager;

    @BeforeEach
    public void setUp() {
        recipeManager = new RecipeManager(recipeRepo, ingredientRepo, recipeTagRepo);
    }

    private Recipe createValidRecipe() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Salt", "tsp", 1));
        return new Recipe("Pasta", 2, ingredients, "Cook pasta in boiling water.");
    }


    @Test
    public void getAllRecipes_withRecipes_shouldStitchAndReturn() {
        when(recipeRepo.getAllRecipes()).thenReturn(List.of(createValidRecipe()));
        when(ingredientRepo.getIngredientsByRecipeId(anyInt())).thenReturn(new ArrayList<>());

        List<Recipe> result = recipeManager.getAllRecipes();

        assertEquals(1, result.size());
    }


    @Test
    public void getRecipeById_validId_shouldReturnStitchedRecipe() {
        List<Ingredient> mockIngredients = List.of(new Ingredient("Pepper", "tsp", 1));
        when(recipeRepo.getRecipeById(1)).thenReturn(createValidRecipe());
        when(ingredientRepo.getIngredientsByRecipeId(1)).thenReturn(mockIngredients);

        assertDoesNotThrow(() -> {
            Recipe result = recipeManager.getRecipeById(1);
            assertNotNull(result);
            assertEquals(1, result.getIngredients().size());
            assertEquals("Pepper", result.getIngredients().get(0).getName());
        });
    }

    @Test
    public void getRecipeById_invalidId_shouldThrowRecipeNotFoundException() {
        when(recipeRepo.getRecipeById(9999)).thenReturn(null);

        assertThrows(RecipeNotFoundException.class, () ->
                recipeManager.getRecipeById(9999)
        );
    }


    @Test
    public void getFavoriteRecipes_withRecipes_shouldStitchAndReturn() {
        when(recipeRepo.getFavoriteRecipes()).thenReturn(List.of(createValidRecipe()));
        when(ingredientRepo.getIngredientsByRecipeId(anyInt())).thenReturn(new ArrayList<>());

        List<Recipe> result = recipeManager.getFavoriteRecipes();

        assertEquals(1, result.size());
    }

    @Test
    public void searchRecipes_withResults_shouldStitchAndReturn() {
        when(recipeRepo.getRecipesByQuery("Pasta")).thenReturn(List.of(createValidRecipe()));
        when(ingredientRepo.getIngredientsByRecipeId(anyInt())).thenReturn(new ArrayList<>());

        assertDoesNotThrow(() -> {
            List<Recipe> result = recipeManager.searchRecipes("Pasta");
            assertEquals(1, result.size());
        });
    }

    @Test
    public void searchRecipes_invalidQuery_shouldThrowInvalidSearchException() {
        assertThrows(InvalidSearchException.class, () ->
                recipeManager.searchRecipes("")
        );
    }

    @Test
    public void addRecipe_validRecipe_shouldAddSuccessfully() {
        when(recipeRepo.addRecipe(any())).thenReturn(1);
        when(ingredientRepo.addIngredientsToRecipe(anyInt(), anyList())).thenReturn(true);

        assertDoesNotThrow(() -> recipeManager.addRecipe(createValidRecipe()));
    }

    @Test
    public void addRecipe_invalidRecipe_shouldThrowInvalidRecipeException() {
        Recipe invalidRecipe = new Recipe("", 0, new ArrayList<>(), "");

        assertThrows(InvalidRecipeException.class, () ->
                recipeManager.addRecipe(invalidRecipe)
        );
    }

    @Test
    public void addRecipe_recipeRepoFails_shouldThrowRecipeStorageException() {
        when(recipeRepo.addRecipe(any())).thenReturn(-1);

        RecipeStorageException e = assertThrows(RecipeStorageException.class, () ->
                recipeManager.addRecipe(createValidRecipe())
        );
        assertEquals(BusinessExceptionStrings.RECIPE_ADD_FAILED, e.getMessage());
    }

    @Test
    public void addRecipe_ingredientRepoFails_shouldRollbackAndThrowRecipeStorageException() {
        when(recipeRepo.addRecipe(any())).thenReturn(1);
        when(ingredientRepo.addIngredientsToRecipe(anyInt(), anyList())).thenReturn(false);
        when(recipeRepo.deleteRecipe(1)).thenReturn(true);

        RecipeStorageException e = assertThrows(RecipeStorageException.class, () ->
                recipeManager.addRecipe(createValidRecipe())
        );
        assertEquals(BusinessExceptionStrings.INGREDIENTS_ADD_FAILED, e.getMessage());
    }

    @Test
    public void addRecipe_ingredientRepoFailsAndRollbackFails_shouldThrowRecipeStorageException() {
        when(recipeRepo.addRecipe(any())).thenReturn(1);
        when(ingredientRepo.addIngredientsToRecipe(anyInt(), anyList())).thenReturn(false);
        when(recipeRepo.deleteRecipe(1)).thenReturn(false);

        RecipeStorageException e = assertThrows(RecipeStorageException.class, () ->
                recipeManager.addRecipe(createValidRecipe())
        );
        assertEquals(BusinessExceptionStrings.RECIPE_CLEANUP_FAILED, e.getMessage());
    }

    @Test
    public void updateRecipe_validRecipe_shouldUpdateSuccessfully() {
        when(recipeRepo.updateRecipe(any())).thenReturn(true);
        when(ingredientRepo.updateIngredientsForRecipe(anyInt(), anyList())).thenReturn(true);

        assertDoesNotThrow(() -> recipeManager.updateRecipe(createValidRecipe()));
    }

    @Test
    public void updateRecipe_invalidRecipe_shouldThrowInvalidRecipeException() {
        Recipe invalidRecipe = new Recipe("", 0, new ArrayList<>(), "");

        assertThrows(InvalidRecipeException.class, () ->
                recipeManager.updateRecipe(invalidRecipe)
        );
    }

    @Test
    public void updateRecipe_recipeUpdateFails_shouldThrowRecipeStorageException() {
        when(recipeRepo.updateRecipe(any())).thenReturn(false);

        RecipeStorageException e = assertThrows(RecipeStorageException.class, () ->
                recipeManager.updateRecipe(createValidRecipe())
        );
        assertEquals(BusinessExceptionStrings.RECIPE_UPDATE_FAILED, e.getMessage());
    }

    @Test
    public void updateRecipe_ingredientUpdateFails_shouldThrowRecipeStorageException() {
        when(recipeRepo.updateRecipe(any())).thenReturn(true);
        when(ingredientRepo.updateIngredientsForRecipe(anyInt(), anyList())).thenReturn(false);

        RecipeStorageException e = assertThrows(RecipeStorageException.class, () ->
                recipeManager.updateRecipe(createValidRecipe())
        );
        assertEquals(BusinessExceptionStrings.INGREDIENTS_UPDATE_FAILED, e.getMessage());
    }

    @Test
    public void deleteRecipe_validId_shouldDeleteSuccessfully() {
        when(ingredientRepo.deleteIngredientsByRecipeId(1)).thenReturn(true);
        when(recipeRepo.deleteRecipe(1)).thenReturn(true);

        assertDoesNotThrow(() -> recipeManager.deleteRecipe(1));
    }

    @Test
    public void deleteRecipe_ingredientDeleteFails_shouldThrowRecipeStorageException() {
        when(ingredientRepo.deleteIngredientsByRecipeId(anyInt())).thenReturn(false);

        RecipeStorageException e = assertThrows(RecipeStorageException.class, () ->
                recipeManager.deleteRecipe(1)
        );
        assertEquals(BusinessExceptionStrings.INGREDIENTS_DELETE_FAILED, e.getMessage());
    }

    @Test
    public void deleteRecipe_recipeDeleteFails_shouldThrowRecipeStorageException() {
        when(ingredientRepo.deleteIngredientsByRecipeId(anyInt())).thenReturn(true);
        when(recipeRepo.deleteRecipe(anyInt())).thenReturn(false);

        RecipeStorageException e = assertThrows(RecipeStorageException.class, () ->
                recipeManager.deleteRecipe(1)
        );
        assertEquals(BusinessExceptionStrings.RECIPE_DELETE_FAILED, e.getMessage());
    }

    @Test
    public void toggleFavorite_validId_shouldToggleSuccessfully() {
        when(recipeRepo.getRecipeById(1)).thenReturn(createValidRecipe());
        when(recipeRepo.updateRecipe(any())).thenReturn(true);

        assertDoesNotThrow(() -> recipeManager.toggleFavorite(1));
    }

    @Test
    public void toggleFavorite_invalidId_shouldThrowRecipeNotFoundException() {
        when(recipeRepo.getRecipeById(9999)).thenReturn(null);

        assertThrows(RecipeNotFoundException.class, () ->
                recipeManager.toggleFavorite(9999)
        );
    }

    @Test
    public void toggleFavorite_updateFails_shouldThrowRecipeStorageException() {
        when(recipeRepo.getRecipeById(1)).thenReturn(createValidRecipe());
        when(recipeRepo.updateRecipe(any())).thenReturn(false);

        RecipeStorageException e = assertThrows(RecipeStorageException.class, () ->
                recipeManager.toggleFavorite(1)
        );
        assertEquals(BusinessExceptionStrings.RECIPE_UPDATE_FAILED, e.getMessage());
    }
}