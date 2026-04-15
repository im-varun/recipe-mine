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
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.not;

@RunWith(AndroidJUnit4.class)
public class RecipeSearchE2ETest {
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
        ingredients.add(new Ingredient("Sugar", "cups", 1.0));
        Services.getRecipeManager().addRecipe(new Recipe("Unique Apple Pie", 8, ingredients, "Bake it."));
        Services.getRecipeManager().addRecipe(new Recipe("Unique Banana Bread", 6, ingredients, "Mash it."));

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
    public void searchRecipe_byKeyword_shouldFilterResultsCorrectly() {
        onView(withId(R.id.btnOpenSearchpage)).perform(click());

        onView(withId(R.id.etSearchQuery))
                .perform(replaceText("Apple"), closeSoftKeyboard());

        onView(withId(R.id.btnSearchSubmit)).perform(click());

        onView(withId(R.id.rvRecipeSearchResults))
                .check(matches(hasDescendant(withText("Unique Apple Pie"))));

        onView(withId(R.id.rvRecipeSearchResults))
                .check(matches(not(hasDescendant(withText("Unique Banana Bread")))));

        onView(withId(R.id.etSearchQuery))
                .perform(replaceText("ZXYQW"), closeSoftKeyboard());

        onView(withId(R.id.btnSearchSubmit)).perform(click());

        onView(withId(R.id.tvSearchEmptyState))
                .check(matches(isDisplayed()));
    }
}
