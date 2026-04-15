package comp3350.recipemine.presentation.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.textfield.TextInputEditText;
import comp3350.recipemine.R;
import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.exceptions.InvalidTagException;
import comp3350.recipemine.exceptions.TagStorageException;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.presentation.adapter.TagAdapter;
import comp3350.recipemine.business.managers.GlobalTagManager;
import java.util.List;
import java.util.ArrayList;

/**
 * GlobalTagManageActivity allows users to manage global tags that can be applied to recipes.
 * Users can add new tags and view existing tags in a list.
 */
public class GlobalTagManageActivity extends AppCompatActivity {
    private TextInputEditText editTextTagName;
    private Button buttonSaveTag;
    private RecyclerView recyclerViewTags;
    private TagAdapter tagAdapter;
    private GlobalTagManager globalTagManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_global_tag_manage);

        initViews();
        initLogic();
        initListeners();

        loadTags();
    }

    private void initViews() {
        editTextTagName = findViewById(R.id.etTagName);
        buttonSaveTag = findViewById(R.id.btnSaveTag);
        recyclerViewTags = findViewById(R.id.rvTagList);

        recyclerViewTags.setLayoutManager(new LinearLayoutManager(this));

        tagAdapter = new TagAdapter(new ArrayList<>());
        recyclerViewTags.setAdapter(tagAdapter);
    }

    private void initLogic() {
        globalTagManager = Services.getTagManager();
    }

    private void initListeners() {
        buttonSaveTag.setOnClickListener(v -> {
            handleSaveTag();
        });
    }

    /**
     * Loads all global tags from the GlobalTagManager and updates the RecyclerView adapter.
     */
    private void loadTags() {
        List<Tag> tags = globalTagManager.getAllTags();
        tagAdapter.setTags(tags);
    }

    /**
     * Handles the logic for saving a new tag.
     */
    private void handleSaveTag() {
        try {
            String tagName = editTextTagName.getText().toString().trim();

            Tag newTag = new Tag(tagName);
            globalTagManager.addTag(newTag);

            editTextTagName.setText("");
            loadTags();

            Toast.makeText(this, getString(R.string.toast_tag_added), Toast.LENGTH_SHORT).show();
        } catch (InvalidTagException | TagStorageException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
