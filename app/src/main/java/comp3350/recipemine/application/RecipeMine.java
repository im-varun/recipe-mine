package comp3350.recipemine.application;

import android.app.Application;

/**
 * The main entry point of the application, responsible for initializing services and repositories
 * when the application is started.
 */
public class RecipeMine extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        initServices();
    }

    /**
     * Initializes the services and repositories required for the application.
     */
    private void initServices() {
        Services.init(getApplicationContext());

        Services.getRecipeRepository();
        Services.getIngredientRepository();
        Services.getTagRepository();
        Services.getRecipeTagRepository();

        Services.getRecipeManager();
        Services.getIngredientsScalerManager();
        Services.getTagManager();
        Services.getRecipeTagManager();
    }
}
