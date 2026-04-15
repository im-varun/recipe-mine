package comp3350.recipemine.presentation.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import comp3350.recipemine.R;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.exceptions.InvalidIdException;
import comp3350.recipemine.exceptions.RecipeStorageException;
import comp3350.recipemine.exceptions.RecipeNotFoundException;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.business.formatters.RecipeFormatter;
import comp3350.recipemine.business.managers.RecipeManager;
import java.util.List;

/**
 * RecipeReadActivity is responsible for displaying the details of a specific recipe.
 */
public class RecipeReadActivity extends AppCompatActivity {
    public static final String RECIPE_ID_KEY = "RECIPE_ID";
    private RecipeManager recipeManager;
    private Recipe recipe;
    private int recipeId;
    private TextView textViewRecipeTitle;
    private TextView textViewRecipeServings;
    private TextView textViewRecipeDescription;
    private LinearLayout linearLayoutIngredientsContainer;
    private ImageButton imageButtonRecipeDelete;
    private ImageButton imageButtonRecipeEdit;
    private ImageButton imageButtonRecipeTag;
    private ImageButton imageButtonRecipeCopy;
    private ImageButton imageButtonRecipeShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_read);

        recipeId = getIntent().getIntExtra(RECIPE_ID_KEY, -1);

        initViews();
        initLogic();
        initListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshRecipeData();
    }

    /**
     * Refreshes the recipe data from the RecipeManager and updates the UI.
     */
    private void refreshRecipeData() {
        try {
            recipe = recipeManager.getRecipeById(recipeId);
            updateUI();
        } catch (InvalidIdException | RecipeNotFoundException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void initViews() {
        textViewRecipeTitle = findViewById(R.id.tvRecipeTitle);
        textViewRecipeServings = findViewById(R.id.tvRecipeServings);
        textViewRecipeDescription = findViewById(R.id.tvRecipeDescription);
        linearLayoutIngredientsContainer = findViewById(R.id.llIngredientsContainer);
        imageButtonRecipeDelete = findViewById(R.id.btnRecipeDelete);
        imageButtonRecipeEdit = findViewById(R.id.btnRecipeEdit);
        imageButtonRecipeTag = findViewById(R.id.btnRecipeTag);
        imageButtonRecipeCopy = findViewById(R.id.btnRecipeCopy);
        imageButtonRecipeShare = findViewById(R.id.btnRecipeShare);
    }

    private void initLogic() {
        recipeManager = Services.getRecipeManager();
    }

    private void initListeners() {
        imageButtonRecipeDelete.setOnClickListener(v -> {
            showDeleteConfirmationDialog();
        });

        imageButtonRecipeEdit.setOnClickListener(v -> {
            navigateTo(RecipeUpdateActivity.class);
        });

        imageButtonRecipeTag.setOnClickListener(v -> {
            navigateTo(RecipeTagManageActivity.class);
        });

        imageButtonRecipeCopy.setOnClickListener(v -> {
            handleRecipeCopy();
        });

        imageButtonRecipeShare.setOnClickListener(v -> {
            handleRecipeShare();
        });
    }

    /**
     * Displays a confirmation dialog to the user before deleting the recipe.
     */
    private void showDeleteConfirmationDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_recipe_delete, null);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);

        final AlertDialog dialog = builder.create();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        Button buttonYesRecipeDelete = dialogView.findViewById(R.id.btnYesRecipeDelete);
        Button buttonCancelRecipeDelete = dialogView.findViewById(R.id.btnCancelRecipeDelete);

        buttonYesRecipeDelete.setOnClickListener(v -> {
            handleRecipeDelete();
            dialog.dismiss();
        });

        buttonCancelRecipeDelete.setOnClickListener(v -> {
            dialog.dismiss();
        });

        dialog.show();
    }

    /**
     * Navigates to the specified activity, passing the current recipe ID as an extra.
     * @param activity The target activity class to navigate to.
     */
    private void navigateTo(Class<?> activity) {
        Intent intent = new Intent(this, activity);
        intent.putExtra(RecipeReadActivity.RECIPE_ID_KEY, recipe.getId());
        startActivity(intent);
    }

    /**
     * Formats the current recipe and copies it to the clipboard, then shows a toast confirming the action.
     */
    private void handleRecipeCopy() {
        String formattedRecipe = RecipeFormatter.formatRecipe(recipe);

        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText(getString(R.string.clip_label_recipe_copied), formattedRecipe);
        clipboard.setPrimaryClip(clip);

        Toast.makeText(this, getString(R.string.toast_recipe_copied), Toast.LENGTH_SHORT).show();
    }

    /**
     * Formats the current recipe and shares it using an ACTION_SEND intent, allowing the user to choose
     * the app to share with.
     */
    private void handleRecipeShare() {
        String formattedRecipe = RecipeFormatter.formatRecipe(recipe);

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, recipe.getTitle());
        shareIntent.putExtra(Intent.EXTRA_TEXT, formattedRecipe);

        startActivity(Intent.createChooser(shareIntent, getString(R.string.chooser_label_share_recipe)));
    }

    /**
     * Updates the UI elements with the current recipe data. This method should be called after fetching
     * the recipe data to ensure the UI reflects the latest information.
     */
    private void updateUI() {
        if (recipe != null) {
            textViewRecipeTitle.setText(recipe.getTitle());
            textViewRecipeServings.setText(String.valueOf(recipe.getServings()));
            textViewRecipeDescription.setText(recipe.getDescription());
            populateRecipeIngredients();
        }
    }

    /**
     * Populates the ingredients container with the list of ingredients from the current recipe.
     */
    private void populateRecipeIngredients() {
        List<Ingredient> ingredients = recipe.getIngredients();

        linearLayoutIngredientsContainer.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (Ingredient ingredient : ingredients) {
            View viewIngredient = inflater.inflate(R.layout.item_ingredient, linearLayoutIngredientsContainer, false);

            TextView textViewIngredientQuantity = viewIngredient.findViewById(R.id.tvIngredientQuantity);
            TextView textViewIngredientUnit = viewIngredient.findViewById(R.id.tvIngredientUnit);
            TextView textViewIngredientName = viewIngredient.findViewById(R.id.tvIngredientName);

            textViewIngredientQuantity.setText(String.valueOf(ingredient.getQuantity()));
            textViewIngredientUnit.setText(ingredient.getUnit());
            textViewIngredientName.setText(ingredient.getName());

            linearLayoutIngredientsContainer.addView(viewIngredient);
        }
    }

    /**
     * Handles the deletion of the current recipe.
     */
    private void handleRecipeDelete() {
        try {
            recipeManager.deleteRecipe(recipe.getId());
            Toast.makeText(this, getString(R.string.toast_recipe_deleted), Toast.LENGTH_SHORT).show();
            finish();
        } catch (InvalidIdException | RecipeStorageException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
