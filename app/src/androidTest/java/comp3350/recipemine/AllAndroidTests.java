package comp3350.recipemine;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.recipemine.integration.business.managers.GlobalTagManagerIT;
import comp3350.recipemine.integration.business.managers.RecipeManagerIT;
import comp3350.recipemine.integration.business.managers.RecipeTagManagerIT;
import comp3350.recipemine.e2e.RecipeAddE2ETest;
import comp3350.recipemine.e2e.RecipeUpdateE2ETest;
import comp3350.recipemine.e2e.RecipeDeleteE2ETest;
import comp3350.recipemine.e2e.RecipeSearchE2ETest;
import comp3350.recipemine.e2e.RecipeFavoritesE2ETest;
import comp3350.recipemine.e2e.IngredientsScalerE2ETest;
import comp3350.recipemine.e2e.RecipeTagE2ETest;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        GlobalTagManagerIT.class,
        RecipeManagerIT.class,
        RecipeTagManagerIT.class,
        RecipeAddE2ETest.class,
        RecipeUpdateE2ETest.class,
        RecipeDeleteE2ETest.class,
        RecipeSearchE2ETest.class,
        RecipeFavoritesE2ETest.class,
        IngredientsScalerE2ETest.class,
        RecipeTagE2ETest.class
})
public class AllAndroidTests {
}
