package comp3350.recipemine.presentation.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import comp3350.recipemine.R;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.presentation.adapter.RecipeAdapter;
import comp3350.recipemine.presentation.utils.RecipeActionHandler;
import comp3350.recipemine.business.managers.RecipeManager;
import java.util.List;
import java.util.ArrayList;

/**
 * RecipeFavoritesActivity displays a list of the user's favorite recipes.
 */
public class RecipeFavoritesActivity extends AppCompatActivity {
    private RecipeManager recipeManager;
    private RecipeAdapter recipeAdapter;
    private RecyclerView recyclerViewFavoriteRecipes;
    private TextView textViewFavoriteRecipeEmptyState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_favorites);

        initViews();
        initLogic();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateUI();
    }

    private void initViews() {
        recyclerViewFavoriteRecipes = findViewById(R.id.rvFavoriteRecipes);
        textViewFavoriteRecipeEmptyState = findViewById(R.id.tvFavoriteRecipeEmptyState);

        recyclerViewFavoriteRecipes.setLayoutManager(new LinearLayoutManager(this));

        recipeAdapter = new RecipeAdapter(new ArrayList<>(), this::handleRecipeClick, this::handleFavoriteToggle);
        recyclerViewFavoriteRecipes.setAdapter(recipeAdapter);
    }

    private void initLogic() {
        recipeManager = Services.getRecipeManager();
    }

    /**
     * Updates the UI based on the current list of favorite recipes. If there are no favorites, it
     * shows an empty state message.
     */
    private void updateUI() {
        List<Recipe> favoriteRecipes = recipeManager.getFavoriteRecipes();

        if (favoriteRecipes.isEmpty()) {
            recyclerViewFavoriteRecipes.setVisibility(View.GONE);
            textViewFavoriteRecipeEmptyState.setVisibility(View.VISIBLE);
        } else {
            textViewFavoriteRecipeEmptyState.setVisibility(View.GONE);
            recyclerViewFavoriteRecipes.setVisibility(View.VISIBLE);
            recipeAdapter.setRecipes(favoriteRecipes);
        }
    }

    /**
     * Handles the click event for a recipe item.
     * @param recipeId The ID of the clicked recipe.
     */
    private void handleRecipeClick(int recipeId) {
        RecipeActionHandler.handleRecipeClick(this, recipeId);
    }

    /**
     * Handles the toggle of the favorite status for a recipe.
     * @param recipeId The ID of the recipe whose favorite status is being toggled.
     */
    private void handleFavoriteToggle(int recipeId) {
        RecipeActionHandler.handleFavoriteToggle(this, recipeId, this::updateUI);
    }
}
