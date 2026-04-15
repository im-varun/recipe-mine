package comp3350.recipemine.application;

import android.content.Context;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.business.managers.RecipeManager;
import comp3350.recipemine.business.managers.IngredientsScalerManager;
import comp3350.recipemine.business.managers.GlobalTagManager;
import comp3350.recipemine.business.managers.RecipeTagManager;
import comp3350.recipemine.persistence.interfaces.IRecipeRepository;
import comp3350.recipemine.persistence.interfaces.IIngredientRepository;
import comp3350.recipemine.persistence.interfaces.ITagRepository;
import comp3350.recipemine.persistence.interfaces.IRecipeTagRepository;
import comp3350.recipemine.persistence.stub.StubDatabaseHelper;
import comp3350.recipemine.persistence.real.RealDatabaseHelper;
import comp3350.recipemine.persistence.real.RecipeRepositoryReal;
import comp3350.recipemine.persistence.real.IngredientRepositoryReal;
import comp3350.recipemine.persistence.real.TagRepositoryReal;
import comp3350.recipemine.persistence.real.RecipeTagRepositoryReal;

/**
 * A centralized service locator class that provides access to repositories and managers used throughout
 * the application.
 */
public class Services {
    private static final boolean USE_REAL = true; // Set to true to use real repositories, false to use stub repositories
    private static final String PRODUCTION_DB_NAME = "recipemine.db";
    private static RealDatabaseHelper realDatabaseHelper = null;
    private static StubDatabaseHelper stubDatabaseHelper = null;
    private static IRecipeRepository recipeRepository = null;
    private static IIngredientRepository ingredientRepository = null;
    private static ITagRepository tagRepository = null;
    private static IRecipeTagRepository recipeTagRepository = null;
    private static RecipeManager recipeManager = null;
    private static IngredientsScalerManager ingredientsScalerManager = null;
    private static GlobalTagManager globalTagManager = null;
    private static RecipeTagManager recipeTagManager = null;

    private Services() {}

    /**
     * Initializes the services by setting up the appropriate database helpers for respositories.
     * @param context The application context used to initialize the real database helper if needed.
     */
    public static synchronized void init(Context context) {
        if (USE_REAL && realDatabaseHelper == null) {
            realDatabaseHelper = new RealDatabaseHelper(context, PRODUCTION_DB_NAME);
        } else if (!USE_REAL && stubDatabaseHelper == null) {
            stubDatabaseHelper = new StubDatabaseHelper();
        }
    }

    public static synchronized IRecipeRepository getRecipeRepository() {
        if (recipeRepository == null) {
            initRepositories();
        }
        return recipeRepository;
    }

    public static synchronized IIngredientRepository getIngredientRepository() {
        if (ingredientRepository == null) {
            initRepositories();
        }
        return ingredientRepository;
    }

    public static synchronized ITagRepository getTagRepository() {
        if (tagRepository == null) {
            initRepositories();
        }
        return tagRepository;
    }

    public static synchronized IRecipeTagRepository getRecipeTagRepository() {
        if (recipeTagRepository == null) {
            initRepositories();
        }
        return recipeTagRepository;
    }

    /**
     * Initializes the repositories based on whether the application is configured to use real or
     * stub data.
     */
    private static void initRepositories() {
        if (USE_REAL) {
            if (realDatabaseHelper == null) {
                throw new IllegalStateException(DeveloperExceptionStrings.REAL_DATABASE_HELPER_NOT_INITIALIZED);
            }

            recipeRepository = new RecipeRepositoryReal(realDatabaseHelper);
            ingredientRepository = new IngredientRepositoryReal(realDatabaseHelper);
            tagRepository = new TagRepositoryReal(realDatabaseHelper);
            recipeTagRepository = new RecipeTagRepositoryReal(realDatabaseHelper);
        } else {
            if (stubDatabaseHelper == null) {
                throw new IllegalStateException(DeveloperExceptionStrings.STUB_DATABASE_HELPER_NOT_INITIALIZED);
            }

            recipeRepository = stubDatabaseHelper.getRecipeRepository();
            ingredientRepository = stubDatabaseHelper.getIngredientRepository();
            tagRepository = stubDatabaseHelper.getTagRepository();
            recipeTagRepository = stubDatabaseHelper.getRecipeTagRepository();
        }
    }

    public static synchronized RecipeManager getRecipeManager() {
        if (recipeManager == null) {
            recipeManager = new RecipeManager(getRecipeRepository(), getIngredientRepository(), getRecipeTagRepository());
        }
        return recipeManager;
    }

    public static synchronized IngredientsScalerManager getIngredientsScalerManager() {
        if (ingredientsScalerManager == null) {
            ingredientsScalerManager = new IngredientsScalerManager();
        }
        return ingredientsScalerManager;
    }

    public static synchronized GlobalTagManager getTagManager() {
        if (globalTagManager == null) {
            globalTagManager = new GlobalTagManager(getTagRepository());
        }
        return globalTagManager;
    }

    public static synchronized RecipeTagManager getRecipeTagManager() {
        if (recipeTagManager == null) {
            recipeTagManager = new RecipeTagManager(getTagRepository(), getRecipeTagRepository());
        }
        return recipeTagManager;
    }

    /**
     * Initializes the services with a provided RealDatabaseHelper for testing purposes.
     * @param testDbHelper The RealDatabaseHelper instance to use for testing, allowing tests to run
     *                     against a controlled database environment.
     */
    public static synchronized void initForTesting(RealDatabaseHelper testDbHelper) {
        realDatabaseHelper = testDbHelper;

        // reset repositories to ensure they are re-initialized with the test database helper
        recipeRepository = null;
        ingredientRepository = null;
        tagRepository = null;
        recipeTagRepository = null;

        // reset managers to ensure they are re-initialized with the new repositories
        recipeManager = null;
        ingredientsScalerManager = null;
        globalTagManager = null;
        recipeTagManager = null;
    }
}
