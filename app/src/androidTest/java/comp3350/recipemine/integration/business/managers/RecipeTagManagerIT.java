package comp3350.recipemine.integration.business.managers;

import android.content.Context;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import java.util.List;

import comp3350.recipemine.business.managers.RecipeTagManager;
import comp3350.recipemine.objects.SelectableTag;
import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.persistence.real.RealDatabaseHelper;
import comp3350.recipemine.persistence.real.RecipeRepositoryReal;
import comp3350.recipemine.persistence.real.RecipeTagRepositoryReal;
import comp3350.recipemine.persistence.real.TagRepositoryReal;

@RunWith(AndroidJUnit4.class)
public class RecipeTagManagerIT {
    private static final String TEST_DB_NAME = "recipemine_test.db";
    private RealDatabaseHelper dbHelper;
    private RecipeTagManager recipeTagManager;
    private int testRecipeId;
    private int testTagId;

    @Before
    public void setUp() {
        Context context = ApplicationProvider.getApplicationContext();
        context.deleteDatabase(TEST_DB_NAME);

        dbHelper = new RealDatabaseHelper(context, TEST_DB_NAME);
        TagRepositoryReal tagRepo = new TagRepositoryReal(dbHelper);
        RecipeTagRepositoryReal recipeTagRepo = new RecipeTagRepositoryReal(dbHelper);
        recipeTagManager = new RecipeTagManager(tagRepo, recipeTagRepo);

        RecipeRepositoryReal recipeRepo = new RecipeRepositoryReal(dbHelper);
        List<Recipe> seededRecipes = recipeRepo.getAllRecipes();
        assertFalse("Database must be seeded with recipes for tests to run", seededRecipes.isEmpty());
        testRecipeId = seededRecipes.get(0).getId();

        List<Tag> seededTags = tagRepo.getAllTags();
        assertFalse("Database must be seeded with tags for tests to run", seededTags.isEmpty());
        testTagId = seededTags.get(0).getId();
    }

    @After
    public void tearDown() {
        dbHelper.close();

        Context context = ApplicationProvider.getApplicationContext();
        context.deleteDatabase(TEST_DB_NAME);
    }

    @Test
    public void getSelectableTagsByRecipeId_initialState_shouldReturnAllTagsUnassigned() {
        List<SelectableTag> selectableTags = recipeTagManager.getSelectableTagsByRecipeId(testRecipeId);

        assertNotNull(selectableTags);
        assertFalse("Seed data should contain global tags", selectableTags.isEmpty());

        for (SelectableTag selectableTag : selectableTags) {
            assertFalse("Tags should not be assigned by default", selectableTag.isSelected());
        }
    }

    @Test
    public void toggleTagForRecipe_assignNewTag_shouldPersistInRealDatabase() {
        List<SelectableTag> initialTags = recipeTagManager.getSelectableTagsByRecipeId(testRecipeId);
        for (SelectableTag t : initialTags) {
            assertFalse(t.isSelected());
        }

        try {
            recipeTagManager.toggleTagForRecipe(testRecipeId, testTagId, true);
        } catch (Exception e) {
            fail("Assigning a valid tag should not throw an exception: " + e.getMessage());
        }

        List<SelectableTag> updatedTags = recipeTagManager.getSelectableTagsByRecipeId(testRecipeId);
        boolean isAssigned = false;
        for (SelectableTag t : updatedTags) {
            if (t.getTag().getId() == testTagId && t.isSelected()) {
                isAssigned = true;
                break;
            }
        }
        assertTrue("The tag should be marked as assigned in the database", isAssigned);
    }

    @Test
    public void toggleTagForRecipe_unassignTag_shouldRemoveFromRealDatabase() {
        try {
            recipeTagManager.toggleTagForRecipe(testRecipeId, testTagId, true);
        } catch (Exception e) {
            fail("Setup failed: " + e.getMessage());
        }

        boolean isAssignedSetup = false;
        for (SelectableTag t : recipeTagManager.getSelectableTagsByRecipeId(testRecipeId)) {
            if (t.getTag().getId() == testTagId && t.isSelected()) isAssignedSetup = true;
        }
        assertTrue("Setup failed to assign tag", isAssignedSetup);

        try {
            recipeTagManager.toggleTagForRecipe(testRecipeId, testTagId, false);
        } catch (Exception e) {
            fail("Unassigning an existing tag should not throw an exception: " + e.getMessage());
        }

        boolean isStillAssigned = false;
        for (SelectableTag t : recipeTagManager.getSelectableTagsByRecipeId(testRecipeId)) {
            if (t.getTag().getId() == testTagId && t.isSelected()) {
                isStillAssigned = true;
                break;
            }
        }
        assertFalse("The tag should no longer be marked as assigned", isStillAssigned);
    }

    @Test
    public void getSelectableTagsByRecipeId_afterAssigningTag_shouldReturnCorrectAssignedStatus() {
        try {
            recipeTagManager.toggleTagForRecipe(testRecipeId, testTagId, true);
        } catch (Exception e) {
            fail("Setup failed: " + e.getMessage());
        }

        List<SelectableTag> selectableTags = recipeTagManager.getSelectableTagsByRecipeId(testRecipeId);

        boolean foundAssignedTag = false;
        boolean foundUnassignedTag = false;

        for (SelectableTag selectableTag : selectableTags) {
            if (selectableTag.getTag().getId() == testTagId) {
                assertTrue("The assigned tag should be marked as selected", selectableTag.isSelected());
                foundAssignedTag = true;
            } else {
                assertFalse("Other tags should remain unselected", selectableTag.isSelected());
                foundUnassignedTag = true;
            }
        }

        assertTrue("Expected to find the assigned tag in the list", foundAssignedTag);
        assertTrue("Expected to find other unassigned tags in the list", foundUnassignedTag);
    }
}
