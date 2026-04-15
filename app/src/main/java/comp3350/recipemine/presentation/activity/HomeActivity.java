package comp3350.recipemine.presentation.activity;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import comp3350.recipemine.R;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.presentation.adapter.RecipeAdapter;
import comp3350.recipemine.presentation.utils.RecipeActionHandler;
import comp3350.recipemine.business.managers.RecipeManager;
import java.util.List;
import java.util.ArrayList;

/**
 * HomeActivity displays a list of all recipes and provides navigation to various features of the app.
 * It also allows users to toggle favorite status directly from the homepage.
 */
public class HomeActivity extends AppCompatActivity {
    private RecipeManager recipeManager;
    private RecipeAdapter recipeAdapter;
    private RecyclerView recyclerViewRecipes;
    private TextView textViewRecipesEmptyState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();
        initLogic();
        initListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateUI();
    }

    private void initViews() {
        recyclerViewRecipes = findViewById(R.id.rvRecipes);
        textViewRecipesEmptyState = findViewById(R.id.tvRecipesEmptyState);

        recyclerViewRecipes.setLayoutManager(new LinearLayoutManager(this));

        recipeAdapter = new RecipeAdapter(new ArrayList<>(), this::handleRecipeClick, this::handleFavoriteToggle);
        recyclerViewRecipes.setAdapter(recipeAdapter);
    }

    private void initLogic() {
        recipeManager = Services.getRecipeManager();
    }

    private void initListeners() {
        ImageButton imageButtonOpenSearchpage = findViewById(R.id.btnOpenSearchpage);
        ImageButton imageButtonCreateGlobalTag = findViewById(R.id.btnCreateGlobalTag);
        FloatingActionButton fabViewFavorites = findViewById(R.id.fabViewFavorites);
        FloatingActionButton fabAddRecipe = findViewById(R.id.fabAddRecipe);
        FloatingActionButton fabIngredientsScaler = findViewById(R.id.fabIngredientsScaler);

        imageButtonOpenSearchpage.setOnClickListener(v -> navigateTo(RecipeSearchActivity.class));

        imageButtonCreateGlobalTag.setOnClickListener(v -> navigateTo(GlobalTagManageActivity.class));

        fabViewFavorites.setOnClickListener(v -> navigateTo(RecipeFavoritesActivity.class));

        fabAddRecipe.setOnClickListener(v -> navigateTo(RecipeAddActivity.class));

        fabIngredientsScaler.setOnClickListener(v -> navigateTo(IngredientsScalerActivity.class));
    }

    /**
     * Helper method to navigate to a different activity.
     * @param activity The target activity class to navigate to.
     */
    private void navigateTo(Class<?> activity) {
        Intent intent = new Intent(this, activity);
        startActivity(intent);
    }

    /**
     * Updates the UI by fetching the latest recipes and updating the RecyclerView. If there are no
     * recipes, it shows an empty state message.
     */
    private void updateUI() {
        List<Recipe> recipes = recipeManager.getAllRecipes();

        if (recipes.isEmpty()) {
            recyclerViewRecipes.setVisibility(View.GONE);
            textViewRecipesEmptyState.setVisibility(View.VISIBLE);
        } else {
            recyclerViewRecipes.setVisibility(View.VISIBLE);
            textViewRecipesEmptyState.setVisibility(View.GONE);
            recipeAdapter.setRecipes(recipes);
        }
    }

    /**
     * Handles the click event for a recipe item.
     * @param recipeId The ID of the clicked recipe, used to navigate to the recipe page.
     */
    private void handleRecipeClick(int recipeId) {
        RecipeActionHandler.handleRecipeClick(this, recipeId);
    }

    /**
     * Handles the toggle of favorite status for a recipe.
     * @param recipeId The ID of the recipe whose favorite status is being toggled.
     */
    private void handleFavoriteToggle(int recipeId) {
        RecipeActionHandler.handleFavoriteToggle(this, recipeId, this::updateUI);
    }
}
