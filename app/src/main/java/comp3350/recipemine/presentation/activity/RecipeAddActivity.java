package comp3350.recipemine.presentation.activity;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import com.google.android.material.button.MaterialButton;
import comp3350.recipemine.R;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.exceptions.InvalidRecipeException;
import comp3350.recipemine.exceptions.RecipeStorageException;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.business.managers.RecipeManager;
import comp3350.recipemine.business.utils.Parser;
import java.util.ArrayList;
import java.util.List;

/**
 * RecipeAddActivity allows users to create a new recipe by inputting the recipe title, servings,
 * description and a dynamic list of ingredients. Users can add or remove ingredient input fields as needed.
 */
public class RecipeAddActivity extends RecipeFormActivity {
    private EditText editTextRecipeTitle;
    private EditText editTextRecipeServings;
    private EditText editTextRecipeDescription;
    private MaterialButton buttonAddRecipe;
    private RecipeManager recipeManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_add);

        initViews();
        initLogic();
        initListeners();
    }

    private void initViews() {
        editTextRecipeTitle = findViewById(R.id.etRecipeTitle);
        editTextRecipeServings = findViewById(R.id.etRecipeServings);
        editTextRecipeDescription = findViewById(R.id.etRecipeDescription);
        linearLayoutIngredientsContainer = findViewById(R.id.llIngredientsContainer);
        fabAddIngredient = findViewById(R.id.fabAddIngredient);
        buttonAddRecipe = findViewById(R.id.btnAddRecipe);
        ingredientViews = new ArrayList<>();
    }

    private void initLogic() {
        recipeManager = Services.getRecipeManager();
    }

    private void initListeners() {
        fabAddIngredient.setOnClickListener(v -> {
            handleAddIngredient();
        });

        buttonAddRecipe.setOnClickListener(v -> {
            handleAddRecipe();
        });
    }

    /**
     * Handles the logic for adding a new recipe.
     */
    private void handleAddRecipe() {
        try {
            String title = editTextRecipeTitle.getText().toString().trim();
            int servings = Parser.parseStringToInt(editTextRecipeServings.getText().toString().trim());
            List<Ingredient> ingredients = harvestIngredients();
            String description = editTextRecipeDescription.getText().toString().trim();

            Recipe newRecipe = new Recipe(title, servings, ingredients, description);
            recipeManager.addRecipe(newRecipe);

            Toast.makeText(this, getString(R.string.toast_recipe_added), Toast.LENGTH_SHORT).show();
            finish();
        } catch (InvalidRecipeException | RecipeStorageException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
