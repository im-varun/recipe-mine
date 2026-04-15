package comp3350.recipemine.presentation.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import comp3350.recipemine.R;
import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.objects.SelectableTag;
import comp3350.recipemine.exceptions.InvalidIdException;
import comp3350.recipemine.exceptions.RecipeTagStorageException;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.business.managers.RecipeTagManager;
import java.util.List;

/**
 * RecipeTagManageActivity allows users to manage the tags assigned to a specific recipe.
 * Users can select or deselect tags from the global tag list and see a summary of assigned tags.
 */
public class RecipeTagManageActivity extends AppCompatActivity {
    private int recipeId;
    private List<SelectableTag> selectableTags;
    private RecipeTagManager recipeTagManager;
    private LinearLayout linearLayoutTagList;
    private TextView textViewEmptyGlobalTags;
    private ChipGroup chipGroupSummaryTags;
    private TextView textViewEmptyAssignedTags;
    private Button buttonCancel;
    private Button buttonSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_tag_manage);

        recipeId = getIntent().getIntExtra(RecipeReadActivity.RECIPE_ID_KEY, -1);

        initViews();
        initLogic();
        initListeners();

        loadTags();
    }

    private void initViews() {
        linearLayoutTagList = findViewById(R.id.llTagList);
        textViewEmptyGlobalTags = findViewById(R.id.tvEmptyGlobalTags);
        chipGroupSummaryTags = findViewById(R.id.cgSummaryTags);
        textViewEmptyAssignedTags = findViewById(R.id.tvEmptyAssignedTags);
        buttonCancel = findViewById(R.id.btnCancel);
        buttonSave = findViewById(R.id.btnSave);
    }

    private void initLogic() {
        recipeTagManager = Services.getRecipeTagManager();
    }

    private void initListeners() {
        buttonCancel.setOnClickListener(v -> {
            finish();
        });

        buttonSave.setOnClickListener(v -> {
            handleSaveTags();
        });
    }

    /**
     * Loads the selectable tags for the recipe and updates the UI accordingly. If there are no global
     * tags, it shows an empty state message.
     */
    private void loadTags() {
        try {
            selectableTags = recipeTagManager.getSelectableTagsByRecipeId(recipeId);
            if (selectableTags.isEmpty()) {
                textViewEmptyGlobalTags.setVisibility(View.VISIBLE);
            } else {
                textViewEmptyGlobalTags.setVisibility(View.GONE);
                populateTagList();
            }

            updateSummaryTags();
        } catch (InvalidIdException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    /**
     * Populates the tag list with chips for each selectable tag.
     */
    private void populateTagList() {
        linearLayoutTagList.removeAllViews();
        for (SelectableTag selectableTag : selectableTags) {
            Chip chipSelectableTag = (Chip) getLayoutInflater().inflate(R.layout.item_tag_selectable, linearLayoutTagList, false);
            chipSelectableTag.setText(selectableTag.getTag().getName());

            chipSelectableTag.setChecked(selectableTag.isSelected());

            chipSelectableTag.setOnClickListener(v -> {
                selectableTag.setSelected(!selectableTag.isSelected());
                chipSelectableTag.setChecked(selectableTag.isSelected());
                updateSummaryTags();
            });

            linearLayoutTagList.addView(chipSelectableTag);
        }
    }

    /**
     * Updates the summary section to show the currently assigned tags. If no tags are assigned, it
     * shows an empty state message.
     */
    private void updateSummaryTags() {
        chipGroupSummaryTags.removeAllViews();
        boolean hasSelectedTags = false;
        for (SelectableTag selectableTag : selectableTags) {
            if (selectableTag.isSelected()) {
                hasSelectedTags = true;
                addTagToSummary(selectableTag.getTag());
            }
        }

        if (hasSelectedTags) {
            textViewEmptyAssignedTags.setVisibility(View.GONE);
            chipGroupSummaryTags.setVisibility(View.VISIBLE);
        } else {
            textViewEmptyAssignedTags.setVisibility(View.VISIBLE);
            chipGroupSummaryTags.setVisibility(View.GONE);
        }
    }

    /**
     * Adds a chip to the summary section for the given tag.
     * @param tag The tag to be added to the summary section.
     */
    private void addTagToSummary(Tag tag) {
        Chip chipSummaryTag = new Chip(this);
        chipSummaryTag.setText(tag.getName());
        chipSummaryTag.setCheckable(false);
        chipSummaryTag.setClickable(false);
        chipSummaryTag.setChipBackgroundColorResource(R.color.verdigris);
        chipSummaryTag.setTextColor(getResources().getColor(R.color.white));

        chipGroupSummaryTags.addView(chipSummaryTag);
    }

    /**
     * Handles the save action by toggling the tags for the recipe based on the user's selections.
     */
    private void handleSaveTags() {
        try {
            for (SelectableTag selectableTag : selectableTags) {
                recipeTagManager.toggleTagForRecipe(recipeId, selectableTag.getTag().getId(), selectableTag.isSelected());
            }

            Toast.makeText(this, getString(R.string.toast_recipe_tags_updated), Toast.LENGTH_SHORT).show();
            finish();
        } catch (InvalidIdException | RecipeTagStorageException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
