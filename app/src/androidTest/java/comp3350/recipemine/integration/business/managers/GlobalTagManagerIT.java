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
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import java.util.List;

import comp3350.recipemine.business.managers.GlobalTagManager;
import comp3350.recipemine.exceptions.InvalidTagException;
import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.persistence.real.RealDatabaseHelper;
import comp3350.recipemine.persistence.real.TagRepositoryReal;

@RunWith(AndroidJUnit4.class)
public class GlobalTagManagerIT {
    private static final String TEST_DB_NAME = "recipemine_test.db";
    private RealDatabaseHelper dbHelper;
    private GlobalTagManager tagManager;

    @Before
    public void setUp() {
        Context context = ApplicationProvider.getApplicationContext();
        context.deleteDatabase(TEST_DB_NAME);

        dbHelper = new RealDatabaseHelper(context, TEST_DB_NAME);
        TagRepositoryReal tagRepository = new TagRepositoryReal(dbHelper);
        tagManager = new GlobalTagManager(tagRepository);
    }

    @After
    public void tearDown() {
        dbHelper.close();

        Context context = ApplicationProvider.getApplicationContext();
        context.deleteDatabase(TEST_DB_NAME);
    }

    @Test
    public void getAllTags_initialState_shouldReturnSeededTags() {
        List<Tag> tags = tagManager.getAllTags();

        assertNotNull(tags);
        assertFalse("The seeded database should not return an empty tag list", tags.isEmpty());
    }

    @Test
    public void addTag_validTag_shouldPersistInRealDatabase() {
        int initialSize = tagManager.getAllTags().size();
        Tag newTag = new Tag("IntegrationTestTag");

        try {
            tagManager.addTag(newTag);
        } catch (Exception e) {
            fail("Exception should not be thrown for a valid tag: " + e.getMessage());
        }

        List<Tag> tags = tagManager.getAllTags();

        assertEquals(initialSize + 1, tags.size());

        boolean found = false;
        for (Tag tag : tags) {
            if (tag.getName().equals("IntegrationTestTag")) {
                found = true;
                break;
            }
        }

        assertTrue("The newly added tag was not found in the database output", found);
    }

    @Test
    public void addTag_invalidTag_shouldBeCaughtByValidatorBeforeHittingDatabase() {
        Tag invalidTag = new Tag("");

        assertThrows(InvalidTagException.class, () ->
                tagManager.addTag(invalidTag)
        );

        List<Tag> tags = tagManager.getAllTags();
        for (Tag tag : tags) {
            assertFalse("Database should not contain an empty tag", tag.getName().isEmpty());
        }
    }
}
