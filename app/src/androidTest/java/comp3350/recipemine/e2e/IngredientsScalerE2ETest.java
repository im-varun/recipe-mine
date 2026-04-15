package comp3350.recipemine.e2e;

import android.content.Context;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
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
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.Espresso.onData;
import static org.hamcrest.Matchers.hasToString;
import static org.hamcrest.Matchers.allOf;

@RunWith(AndroidJUnit4.class)
public class IngredientsScalerE2ETest {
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
        ingredients.add(new Ingredient("Cheese", "cups", 3.0));
        Recipe targetRecipe = new Recipe("Scale Me Pizza", 2, ingredients, "Math test.");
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
    public void scaleRecipe_increaseServings_shouldUpdateIngredientQuantities() {
        onView(withId(R.id.fabIngredientsScaler)).perform(click());

        onView(withId(R.id.sRecipeSelector)).perform(click());

        onData(hasToString("Scale Me Pizza")).perform(click());

        onView(withId(R.id.etServings))
                .perform(replaceText("4"), closeSoftKeyboard());

        onView(withId(R.id.btnCalculateScaledIngredients)).perform(click());

        onView(allOf(withId(R.id.tvIngredientQuantity), withText("6.0")))
                .check(matches(isDisplayed()));

        onView(allOf(withId(R.id.tvIngredientName), withText("Cheese")))
                .check(matches(isDisplayed()));
    }
}
