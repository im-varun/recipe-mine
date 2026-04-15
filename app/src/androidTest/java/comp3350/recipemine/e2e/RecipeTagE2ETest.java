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

import java.util.ArrayList;
import java.util.List;

import comp3350.recipemine.R;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.persistence.real.RealDatabaseHelper;
import comp3350.recipemine.presentation.activity.HomeActivity;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;

@RunWith(AndroidJUnit4.class)
public class RecipeTagE2ETest {
    private static final String TEST_DB_NAME = "recipemine_test.db";
    private ActivityScenario<HomeActivity> scenario;
    private RealDatabaseHelper dbHelper;

    @Before
    public void setUp() {
        Context context = ApplicationProvider.getApplicationContext();
        context.deleteDatabase(TEST_DB_NAME);

        dbHelper = new RealDatabaseHelper(context, TEST_DB_NAME);

        Services.initForTesting(dbHelper);

        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Lettuce", "bunch", 1.0));
        Recipe targetRecipe = new Recipe("Taggable Salad", 1, ingredients, "Ready for a tag.");
        Services.getRecipeManager().addRecipe(targetRecipe);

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
    public void createGlobalTag_andAssignToRecipe_shouldAppearInSummary() {
        String testTagName = "E2E Vegan";
        String recipeName = "Taggable Salad";

        onView(withId(R.id.btnCreateGlobalTag)).perform(click());

        onView(withId(R.id.etTagName))
                .perform(replaceText(testTagName), closeSoftKeyboard());

        onView(withId(R.id.btnSaveTag)).perform(click());

        onView(withId(R.id.rvTagList))
                .check(matches(hasDescendant(withText(testTagName))));

        pressBack();

        onView(withId(R.id.rvRecipes))
                .perform(RecyclerViewActions.scrollTo(hasDescendant(withText(recipeName))));

        onView(withId(R.id.rvRecipes))
                .perform(RecyclerViewActions.actionOnItem(hasDescendant(withText(recipeName)), click()));

        onView(withId(R.id.btnRecipeTag)).perform(click());

        onView(withText(testTagName)).perform(scrollTo(), click());

        onView(withId(R.id.cgSummaryTags))
                .check(matches(hasDescendant(withText(testTagName))));

        onView(withId(R.id.btnSave)).perform(click());
    }
}
