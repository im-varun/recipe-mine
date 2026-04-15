package comp3350.recipemine.e2e;

import android.content.Context;
import android.view.View;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.contrib.RecyclerViewActions;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.hamcrest.Matcher;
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
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
public class RecipeFavoritesE2ETest {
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
        ingredients.add(new Ingredient("Love", "pinch", 1.0));
        Services.getRecipeManager().addRecipe(new Recipe("Favorite Me", 1, ingredients, "Will be favorited."));
        Services.getRecipeManager().addRecipe(new Recipe("Ignore Me", 1, ingredients, "Will be ignored."));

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
    public void toggleFavorite_andNavigateToFavorites_shouldOnlyShowFavoritedRecipe() {
        String favTitle = "Favorite Me";
        String ignoredTitle = "Ignore Me";

        onView(withId(R.id.rvRecipes))
                .perform(RecyclerViewActions.scrollTo(hasDescendant(withText(favTitle))))
                .perform(RecyclerViewActions.actionOnItem(hasDescendant(withText(favTitle)), clickChildViewWithId(R.id.btnRecipeFavorite)));

        onView(withId(R.id.fabViewFavorites)).perform(click());

        onView(withId(R.id.rvFavoriteRecipes))
                .check(matches(isDisplayed()))
                .check(matches(hasDescendant(withText(favTitle))));

        onView(withText(ignoredTitle)).check(doesNotExist());
    }

    public static ViewAction clickChildViewWithId(final int id) {
        return new ViewAction() {
            @Override
            public Matcher<View> getConstraints() {
                return null;
            }

            @Override
            public String getDescription() {
                return "Click on a child view with specified id.";
            }

            @Override
            public void perform(UiController uiController, View view) {
                View v = view.findViewById(id);
                if (v != null) {
                    v.performClick();
                }
            }
        };
    }
}
