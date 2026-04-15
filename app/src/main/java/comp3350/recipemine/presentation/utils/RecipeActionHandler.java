package comp3350.recipemine.presentation.utils;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import comp3350.recipemine.exceptions.InvalidIdException;
import comp3350.recipemine.exceptions.RecipeNotFoundException;
import comp3350.recipemine.exceptions.RecipeStorageException;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.business.managers.RecipeManager;
import comp3350.recipemine.presentation.activity.RecipeReadActivity;

/**
 * A utility class providing common handlers for recipe-related actions, such as clicking on a recipe
 * item or toggling the favorite status of a recipe. This class only contains commonly used handlers to
 * avoid code duplication across different activities or fragments that deal with recipes.
 */
public class RecipeActionHandler {
    private RecipeActionHandler() {}

    /**
     * Handles the click event for a recipe item. It starts the RecipeReadActivity with the selected
     * recipe's ID.
     * @param context The context from which the activity is started.
     * @param recipeId The ID of the recipe that was clicked.
     */
    public static void handleRecipeClick(Context context, int recipeId) {
        Intent intent = new Intent(context, RecipeReadActivity.class);
        intent.putExtra(RecipeReadActivity.RECIPE_ID_KEY, recipeId);
        context.startActivity(intent);
    }

    /**
     * Handles the toggle event for a recipe's favorite status. It updates the favorite status of the
     * recipe and shows a toast message if the recipe is not found. It also runs the onComplete callback
     * if provided.
     * @param context The context from which the action is performed.
     * @param recipeId The ID of the recipe whose favorite status is being toggled.
     * @param onComplete A Runnable callback that is executed after the favorite status is toggled,
     *                  regardless of success or failure.
     */
    public static void handleFavoriteToggle(Context context, int recipeId, Runnable onComplete) {
        RecipeManager recipeManager = Services.getRecipeManager();
        try {
            recipeManager.toggleFavorite(recipeId);
        } catch (InvalidIdException | RecipeNotFoundException | RecipeStorageException e) {
            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
        } finally {
            if (onComplete != null) {
                onComplete.run();
            }
        }
    }
}
