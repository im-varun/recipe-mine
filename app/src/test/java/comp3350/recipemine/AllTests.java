package comp3350.recipemine;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;
import comp3350.recipemine.business.validators.StringValidatorUtilityTest;
import comp3350.recipemine.business.validators.IngredientValidatorTest;
import comp3350.recipemine.business.validators.RecipeValidatorTest;
import comp3350.recipemine.business.validators.IngredientsScalerValidatorTest;
import comp3350.recipemine.business.validators.TagValidatorTest;
import comp3350.recipemine.business.validators.RecipeSearchValidatorTest;
import comp3350.recipemine.business.utils.ParserTest;
import comp3350.recipemine.business.managers.GlobalTagManagerTest;
import comp3350.recipemine.business.managers.IngredientsScalerManagerTest;
import comp3350.recipemine.business.managers.RecipeManagerTest;
import comp3350.recipemine.business.managers.RecipeTagManagerTest;
import comp3350.recipemine.business.formatters.IngredientFormatterTest;
import comp3350.recipemine.business.formatters.RecipeFormatterTest;
import comp3350.recipemine.business.validators.IdValidatorTest;

@Suite
@SuiteDisplayName("Recipe Mine Full Unit Test Suite")
@SelectClasses({
        StringValidatorUtilityTest.class,
        IngredientValidatorTest.class,
        RecipeValidatorTest.class,
        IngredientsScalerValidatorTest.class,
        TagValidatorTest.class,
        RecipeSearchValidatorTest.class,
        ParserTest.class,
        GlobalTagManagerTest.class,
        IngredientsScalerManagerTest.class,
        RecipeManagerTest.class,
        RecipeTagManagerTest.class,
        IngredientFormatterTest.class,
        RecipeFormatterTest.class,
        IdValidatorTest.class
})
public class AllTests {
}
