package comp3350.recipemine.presentation.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import com.google.android.material.button.MaterialButton;
import comp3350.recipemine.R;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.exceptions.InvalidIdException;
import comp3350.recipemine.exceptions.InvalidRecipeException;
import comp3350.recipemine.exceptions.RecipeNotFoundException;
import comp3350.recipemine.exceptions.RecipeStorageException;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.business.managers.RecipeManager;
import comp3350.recipemine.business.utils.Parser;
import java.util.List;
import java.util.ArrayList;

/**
 * RecipeUpdateActivity allows users to update an existing recipe by modifying the recipe title, servings,
 * description and the list of ingredients. The activity pre-populates the input fields with the current
 * recipe data and allows users to add or remove ingredient input fields as needed.
 */
public class RecipeUpdateActivity extends RecipeFormActivity {
    private EditText editTextRecipeTitle;
    private EditText editTextRecipeServings;
    private EditText editTextRecipeDescription;
    private MaterialButton buttonUpdateRecipe;
    private RecipeManager recipeManager;
    private int recipeId;
    private boolean isFavorite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_update);

        recipeId = getIntent().getIntExtra(RecipeReadActivity.RECIPE_ID_KEY, -1);

        initViews();
        initLogic();
        initListeners();

        loadRecipeData();
    }

    private void initViews() {
        editTextRecipeTitle = findViewById(R.id.etRecipeTitle);
        editTextRecipeServings = findViewById(R.id.etRecipeServings);
        editTextRecipeDescription = findViewById(R.id.etRecipeDescription);
        linearLayoutIngredientsContainer = findViewById(R.id.llIngredientsContainer);
        fabAddIngredient = findViewById(R.id.fabAddIngredient);
        buttonUpdateRecipe = findViewById(R.id.btnUpdateRecipe);
        ingredientViews = new ArrayList<>();
    }

    private void initLogic() {
        recipeManager = Services.getRecipeManager();
    }

    private void initListeners() {
        fabAddIngredient.setOnClickListener(v -> {
            handleAddIngredient();
        });

        buttonUpdateRecipe.setOnClickListener(v -> {
            handleUpdateRecipe();
        });
    }

    /**
     * Loads the existing recipe data into the input fields for editing.
     */
    private void loadRecipeData() {
        try {
            Recipe recipe = recipeManager.getRecipeById(recipeId);
            isFavorite = recipe.isFavorite();

            editTextRecipeTitle.setText(recipe.getTitle());
            editTextRecipeServings.setText(String.valueOf(recipe.getServings()));
            editTextRecipeDescription.setText(recipe.getDescription());

            for (Ingredient ingredient : recipe.getIngredients()) {
                loadIngredientData(ingredient);
            }
        } catch (InvalidIdException | RecipeNotFoundException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    /**
     * Loads the ingredient data into a new ingredient input view and adds it to the container.
     * @param ingredient The ingredient whose data is to be loaded into the input fields.
     */
    private void loadIngredientData(Ingredient ingredient) {
        View ingredientView = handleAddIngredient();

        EditText editTextIngredientName = ingredientView.findViewById(R.id.etIngredientName);
        EditText editTextIngredientQuantity = ingredientView.findViewById(R.id.etIngredientQuantity);
        Spinner spinnerIngredientUnit = ingredientView.findViewById(R.id.sIngredientUnit);

        editTextIngredientName.setText(ingredient.getName());
        editTextIngredientQuantity.setText(String.valueOf(ingredient.getQuantity()));

        ArrayAdapter<String> ingredientUnitAdapter = (ArrayAdapter<String>) spinnerIngredientUnit.getAdapter();
        int position = ingredientUnitAdapter.getPosition(ingredient.getUnit());
        spinnerIngredientUnit.setSelection(position);
    }

    /**
     * Handles the update recipe action.
     */
    private void handleUpdateRecipe() {
        try {
            String title = editTextRecipeTitle.getText().toString().trim();
            int servings = Parser.parseStringToInt(editTextRecipeServings.getText().toString().trim());
            List<Ingredient> ingredients = harvestIngredients();
            String description = editTextRecipeDescription.getText().toString().trim();

            Recipe updatedRecipe = new Recipe(recipeId, title, servings, ingredients, description, isFavorite);
            recipeManager.updateRecipe(updatedRecipe);

            Toast.makeText(this, getString(R.string.toast_recipe_updated), Toast.LENGTH_SHORT).show();
            finish();
        } catch (InvalidRecipeException | RecipeStorageException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
