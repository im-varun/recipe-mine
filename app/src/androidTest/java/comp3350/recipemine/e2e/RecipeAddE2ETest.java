package comp3350.recipemine.e2e;

import android.content.Context;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.contrib.RecyclerViewActions;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import comp3350.recipemine.R;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.presentation.activity.HomeActivity;
import comp3350.recipemine.persistence.real.RealDatabaseHelper;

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
public class RecipeAddE2ETest {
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
    public void createRecipe_validInputs_shouldAppearInHomeAndReadScreen() {
        String testRecipeTitle = "E2E Test Soup";
        String testRecipeServings = "4";
        String testRecipeDescription = "Boil water, add ingredients, and stir well.";

        String testIngredientName = "Carrots";
        String testIngredientQuantity = "2.5";

        onView(withId(R.id.fabAddRecipe)).perform(click());

        onView(withId(R.id.etRecipeTitle))
                .perform(scrollTo(), replaceText(testRecipeTitle), closeSoftKeyboard());

        onView(withId(R.id.etRecipeServings))
                .perform(scrollTo(), replaceText(testRecipeServings), closeSoftKeyboard());

        onView(withId(R.id.fabAddIngredient)).perform(scrollTo(), click());

        onView(withId(R.id.etIngredientName))
                .perform(scrollTo(), replaceText(testIngredientName), closeSoftKeyboard());

        onView(withId(R.id.etIngredientQuantity))
                .perform(scrollTo(), replaceText(testIngredientQuantity), closeSoftKeyboard());

        onView(withId(R.id.etRecipeDescription))
                .perform(scrollTo(), replaceText(testRecipeDescription), closeSoftKeyboard());

        onView(withId(R.id.btnAddRecipe)).perform(click());

        onView(withId(R.id.rvRecipes))
                .perform(RecyclerViewActions.scrollTo(hasDescendant(withText(testRecipeTitle))));

        onView(withId(R.id.rvRecipes))
                .perform(RecyclerViewActions.actionOnItem(hasDescendant(withText(testRecipeTitle)), click()));

        onView(withId(R.id.tvRecipeTitle))
                .check(matches(withText(testRecipeTitle)))
                .check(matches(isDisplayed()));
    }
}
