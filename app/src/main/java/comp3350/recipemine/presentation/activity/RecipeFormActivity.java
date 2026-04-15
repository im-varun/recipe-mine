package comp3350.recipemine.presentation.activity;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import comp3350.recipemine.R;
import comp3350.recipemine.business.utils.Parser;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.IngredientUnitType;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

/**
 * Base activity for screens that include a dynamic ingredient input form.
 * Provides shared ingredient input helpers to avoid duplication across subclasses.
 */
public abstract class RecipeFormActivity extends AppCompatActivity {
    protected LinearLayout linearLayoutIngredientsContainer;
    protected FloatingActionButton fabAddIngredient;
    protected List<View> ingredientViews;

    /**
     * Handles the logic for adding a new ingredient input form to the screen.
     * @return The view representing the ingredient input form.
     */
    protected View handleAddIngredient() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View ingredientView = inflater.inflate(R.layout.item_ingredient_input, linearLayoutIngredientsContainer, false);

        setupSpinner(ingredientView);
        setupDeleteButton(ingredientView);

        ingredientViews.add(ingredientView);
        int fabIndex = linearLayoutIngredientsContainer.indexOfChild(fabAddIngredient);
        linearLayoutIngredientsContainer.addView(ingredientView, fabIndex);

        return ingredientView;
    }

    /**
     * Harvests the ingredient data from all ingredient input forms currently on the screen and returns
     * a list of Ingredient objects.
     * @return A list of Ingredient objects representing the data entered in the ingredient input forms.
     */
    protected List<Ingredient> harvestIngredients() {
        List<Ingredient> ingredients = new ArrayList<>();

        for (View ingredientView : ingredientViews) {
            EditText editTextIngredientName = ingredientView.findViewById(R.id.etIngredientName);
            EditText editTextIngredientQuantity = ingredientView.findViewById(R.id.etIngredientQuantity);
            Spinner spinnerIngredientUnit = ingredientView.findViewById(R.id.sIngredientUnit);

            String name = editTextIngredientName.getText().toString().trim();
            String unit = spinnerIngredientUnit.getSelectedItem().toString().trim();
            double quantity = Parser.parseStringToDouble(editTextIngredientQuantity.getText().toString().trim());

            ingredients.add(new Ingredient(name, unit, quantity));
        }

        return ingredients;
    }

    /**
     * Sets up the ingredient unit spinner for a given ingredient input form view.
     * @param ingredientView The view representing the ingredient input form for which to set up the spinner.
     */
    protected void setupSpinner(View ingredientView) {
        Spinner spinnerIngredientUnit = ingredientView.findViewById(R.id.sIngredientUnit);
        ArrayAdapter<String> ingredientUnitAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, IngredientUnitType.getAllUnits());
        ingredientUnitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerIngredientUnit.setAdapter(ingredientUnitAdapter);
    }

    /**
     * Sets up the delete button for a given ingredient input form view, allowing the user to remove
     * that ingredient input form from the screen.
     * @param ingredientView The view representing the ingredient input form for which to set up the delete button.
     */
    protected void setupDeleteButton(View ingredientView) {
        ImageButton imageButtonDeleteIngredient = ingredientView.findViewById(R.id.btnDeleteIngredient);
        imageButtonDeleteIngredient.setOnClickListener(v -> {
            linearLayoutIngredientsContainer.removeView(ingredientView);
            ingredientViews.remove(ingredientView);
        });
    }
}
