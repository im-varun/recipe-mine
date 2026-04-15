package comp3350.recipemine.e2e;

import android.content.Context;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.contrib.RecyclerViewActions;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import comp3350.recipemine.R;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.persistence.real.RealDatabaseHelper;
import comp3350.recipemine.presentation.activity.HomeActivity;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
public class RecipeUpdateE2ETest {
    private static final String TEST_DB_NAME = "recipemine_test.db";
    private ActivityScenario<HomeActivity> scenario;
    private RealDatabaseHelper dbHelper;

    @Before
    public void setUp() {
        Context context = ApplicationProvider.getApplicationContext();
        context.deleteDatabase(TEST_DB_NAME);

        dbHelper = new RealDatabaseHelper(context, TEST_DB_NAME);

        Services.initForTesting(dbHelper);

        scenario = ActivityScenario.launch(HomeActivity.class);
    }

    @After
    public void tearDown() {
        if (scenario != null) {
            scenario.close();
        }

        if (dbHelper != null) {
            dbHelper.close();
        }

        Context context = ApplicationProvider.getApplicationContext();
        context.deleteDatabase(TEST_DB_NAME);
    }

    @Test
    public void updateRecipe_modifyExistingData_shouldReflectChanges() {
        String updatedTitle = "E2E Updated Recipe Title";
        String updatedDescription = "This description was updated by Espresso.";

        onView(withId(R.id.rvRecipes))
                .perform(RecyclerViewActions.actionOnItemAtPosition(0, click()));

        onView(withId(R.id.btnRecipeEdit)).perform(click());

        onView(withId(R.id.etRecipeTitle))
                .perform(scrollTo(), replaceText(updatedTitle), closeSoftKeyboard());

        onView(withId(R.id.etRecipeDescription))
                .perform(scrollTo(), replaceText(updatedDescription), closeSoftKeyboard());

        onView(withId(R.id.btnUpdateRecipe)).perform(click());

        onView(withId(R.id.tvRecipeTitle))
                .check(matches(withText(updatedTitle)))
                .check(matches(isDisplayed()));

        Espresso.pressBack();

        onView(withId(R.id.rvRecipes))
                .perform(RecyclerViewActions.scrollTo(hasDescendant(withText(updatedTitle))));

        onView(withId(R.id.rvRecipes))
                .check(matches(hasDescendant(withText(updatedTitle))));
    }
}
