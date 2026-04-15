package comp3350.recipemine.presentation.activity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.Group;
import comp3350.recipemine.R;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.exceptions.InvalidScalingException;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.business.managers.RecipeManager;
import comp3350.recipemine.business.managers.IngredientsScalerManager;
import comp3350.recipemine.business.utils.Parser;
import java.util.List;

/**
 * IngredientsScalerActivity allows users to select a recipe and input a desired number of servings,
 * then calculates and displays the scaled ingredient quantities accordingly.
 */
public class IngredientsScalerActivity extends AppCompatActivity {
    private RecipeManager recipeManager;
    private IngredientsScalerManager ingredientsScalerManager;
    private Spinner spinnerRecipeSelector;
    private EditText editTextServings;
    private Button buttonCalculateScaledIngredients;
    private LinearLayout linearLayoutIngredientList;
    private TextView textViewRecipeSelectorEmptyState;
    private Group groupScalerContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ingredients_scaler);

        initViews();
        initLogic();
        initListeners();
    }

    private void initViews() {
        spinnerRecipeSelector = findViewById(R.id.sRecipeSelector);
        editTextServings = findViewById(R.id.etServings);
        buttonCalculateScaledIngredients = findViewById(R.id.btnCalculateScaledIngredients);
        linearLayoutIngredientList = findViewById(R.id.llIngredientList);
        textViewRecipeSelectorEmptyState = findViewById(R.id.tvRecipeSelectorEmptyState);
        groupScalerContent = findViewById(R.id.groupScalerContent);
    }

    private void initLogic() {
        recipeManager = Services.getRecipeManager();
        ingredientsScalerManager = Services.getIngredientsScalerManager();

        setupRecipeSelectorAdapter();
    }

    /**
     * Sets up the recipe selector spinner with available recipes.
     */
    private void setupRecipeSelectorAdapter() {
        List<Recipe> recipes = recipeManager.getAllRecipes();

        if (recipes.isEmpty()) {
            textViewRecipeSelectorEmptyState.setVisibility(View.VISIBLE);
            groupScalerContent.setVisibility(View.GONE);
        } else {
            textViewRecipeSelectorEmptyState.setVisibility(View.GONE);
            groupScalerContent.setVisibility(View.VISIBLE);

            ArrayAdapter<Recipe> recipeSelectorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, recipes);
            recipeSelectorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerRecipeSelector.setAdapter(recipeSelectorAdapter);
        }
    }

    private void initListeners() {
        buttonCalculateScaledIngredients.setOnClickListener(v -> {
           handleCalculateClick();
        });
    }

    /**
     * Handles the click event for the calculate button.
     */
    private void handleCalculateClick() {
        Recipe selectedRecipe = (Recipe) spinnerRecipeSelector.getSelectedItem();
        String servingsInput = editTextServings.getText().toString().trim();

        if (selectedRecipe == null) {
            Toast.makeText(this, getString(R.string.toast_select_recipe), Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int targetServings = Parser.parseStringToInt(servingsInput);

            List<Ingredient> originalIngredients = selectedRecipe.getIngredients();
            int originalServings = selectedRecipe.getServings();

            List<Ingredient> scaledIngredients = ingredientsScalerManager.getScaledIngredients(originalIngredients, originalServings, targetServings);

            updateUI(scaledIngredients);
        } catch (InvalidScalingException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Updates the UI to display the scaled ingredients.
     * @param scaledIngredients The list of scaled ingredients to display.
     */
    private void updateUI(List<Ingredient> scaledIngredients) {
        linearLayoutIngredientList.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (Ingredient ingredient : scaledIngredients) {
            View viewIngredient = inflater.inflate(R.layout.item_ingredient, linearLayoutIngredientList, false);

            TextView textViewIngredientQuantity = viewIngredient.findViewById(R.id.tvIngredientQuantity);
            TextView textViewIngredientUnit = viewIngredient.findViewById(R.id.tvIngredientUnit);
            TextView textViewIngredientName = viewIngredient.findViewById(R.id.tvIngredientName);

            textViewIngredientQuantity.setText(String.valueOf(ingredient.getQuantity()));
            textViewIngredientUnit.setText(ingredient.getUnit());
            textViewIngredientName.setText(ingredient.getName());

            linearLayoutIngredientList.addView(viewIngredient);
        }
    }
}
