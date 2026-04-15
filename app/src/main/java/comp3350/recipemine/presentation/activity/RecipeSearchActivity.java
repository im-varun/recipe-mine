package comp3350.recipemine.presentation.activity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.textfield.TextInputEditText;
import comp3350.recipemine.R;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.exceptions.InvalidSearchException;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.presentation.adapter.RecipeAdapter;
import comp3350.recipemine.presentation.utils.RecipeActionHandler;
import comp3350.recipemine.business.managers.RecipeManager;
import java.util.ArrayList;
import java.util.List;

/**
 * RecipeSearchActivity allows users to search for recipes by their name.
 */
public class RecipeSearchActivity extends AppCompatActivity {
    private RecipeManager recipeManager;
    private RecipeAdapter recipeAdapter;
    private TextInputLayout layoutSearch;
    private TextInputEditText editTextSearchQuery;
    private RecyclerView recyclerViewRecipeSearchResults;
    private TextView textViewSearchEmptyState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_search);

        initViews();
        initLogic();
        initListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshSearch();
    }

    private void initViews() {
        layoutSearch = findViewById(R.id.tilSearch);
        editTextSearchQuery = findViewById(R.id.etSearchQuery);
        recyclerViewRecipeSearchResults = findViewById(R.id.rvRecipeSearchResults);
        textViewSearchEmptyState = findViewById(R.id.tvSearchEmptyState);

        recyclerViewRecipeSearchResults.setLayoutManager(new LinearLayoutManager(this));

        recipeAdapter = new RecipeAdapter(new ArrayList<>(), this::handleRecipeClick, this::handleFavoriteToggle);
        recyclerViewRecipeSearchResults.setAdapter(recipeAdapter);
    }

    private void initLogic() {
        recipeManager = Services.getRecipeManager();
    }

    private void initListeners() {
        Button buttonSearchSubmit = findViewById(R.id.btnSearchSubmit);

        buttonSearchSubmit.setOnClickListener(v -> {
            performSearch();
        });

        editTextSearchQuery.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                layoutSearch.setError(null);
                if (s.length() == 0) {
                    clearSearchResults();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    /**
     * Performs a search for recipes based on the user's query.
     */
    private void performSearch() {
        String query = editTextSearchQuery.getText().toString().trim();
        try {
            layoutSearch.setError(null);
            List<Recipe> searchResults = recipeManager.searchRecipes(query);
            updateUI(searchResults);
        } catch (InvalidSearchException e) {
            layoutSearch.setError(e.getMessage());
            clearSearchResults();
        }
    }

    /**
     * Refreshes the search results when the activity is resumed, ensuring that any changes to recipes
     * (e.g., favoriting/unfavoriting) are reflected in the search results.
     */
    private void refreshSearch() {
        String query = editTextSearchQuery.getText().toString().trim();
        if (!query.isEmpty()) {
            performSearch();
        }
    }

    /**
     * Updates the UI based on the search results. If there are no results, it shows an empty state message.
     * @param searchResults The list of recipes that match the search query.
     */
    private void updateUI(List<Recipe> searchResults) {
        if (searchResults.isEmpty()) {
            recyclerViewRecipeSearchResults.setVisibility(View.GONE);
            textViewSearchEmptyState.setVisibility(View.VISIBLE);
        } else {
            textViewSearchEmptyState.setVisibility(View.GONE);
            recyclerViewRecipeSearchResults.setVisibility(View.VISIBLE);
            recipeAdapter.setRecipes(searchResults);
        }
    }

    /**
     * Clears the search results and hides the RecyclerView and empty state message. This is called
     * when the search query is cleared.
     */
    private void clearSearchResults() {
        recipeAdapter.setRecipes(new ArrayList<>());
        recyclerViewRecipeSearchResults.setVisibility(View.GONE);
        textViewSearchEmptyState.setVisibility(View.GONE);
    }

    /**
     * Handles the click event for a recipe item in the search results.
     * @param recipeId The ID of the recipe that was clicked.
     */
    private void handleRecipeClick(int recipeId) {
        RecipeActionHandler.handleRecipeClick(this, recipeId);
    }

    /**
     * Handles the toggle of the favorite status for a recipe.
     * @param recipeId The ID of the recipe for which the favorite status is being toggled.
     */
    private void handleFavoriteToggle(int recipeId) {
        RecipeActionHandler.handleFavoriteToggle(this, recipeId, this::performSearch);
    }
}
