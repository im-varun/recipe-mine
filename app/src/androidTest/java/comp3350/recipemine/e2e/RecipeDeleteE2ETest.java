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

import java.util.List;
import java.util.ArrayList;

import comp3350.recipemine.R;
import comp3350.recipemine.application.Services;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.IngredientUnitType;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.persistence.real.RealDatabaseHelper;
import comp3350.recipemine.presentation.activity.HomeActivity;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
public class RecipeDeleteE2ETest {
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
        ingredients.add(new Ingredient("Delete Logic Carrot", "cups", 1.0));
        Recipe targetRecipe = new Recipe(
                "Espresso Delete Target",
                2,
                ingredients,
                "This recipe exists only to be deleted by an automated test."
        );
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
    public void deleteRecipe_confirmDialog_shouldRemoveFromList() {
        String targetTitle = "Espresso Delete Target";

        onView(withId(R.id.rvRecipes))
                .perform(RecyclerViewActions.scrollTo(hasDescendant(withText(targetTitle))));

        onView(withId(R.id.rvRecipes))
                .perform(RecyclerViewActions.actionOnItem(hasDescendant(withText(targetTitle)), click()));

        onView(withId(R.id.btnRecipeDelete)).perform(click());

        onView(withId(R.id.btnYesRecipeDelete))
                .check(matches(isDisplayed()))
                .perform(click());

        onView(withId(R.id.rvRecipes)).check(matches(isDisplayed()));

        onView(withText(targetTitle)).check(doesNotExist());
    }
}
