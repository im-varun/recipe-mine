package comp3350.recipemine.persistence.stub;

import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.persistence.interfaces.IIngredientRepository;
import comp3350.recipemine.persistence.interfaces.IRecipeRepository;
import comp3350.recipemine.persistence.interfaces.IRecipeTagRepository;
import comp3350.recipemine.persistence.interfaces.ITagRepository;
import comp3350.recipemine.persistence.seed.RecipeSeedData;
import comp3350.recipemine.persistence.seed.TagSeedData;
import java.util.List;

/**
 * A helper class to initialize and seed the stub database with seed data.
 */
public class StubDatabaseHelper {
    private final IRecipeRepository recipeRepository;
    private final IIngredientRepository ingredientRepository;
    private final ITagRepository tagRepository;
    private final IRecipeTagRepository recipeTagRepository;

    public StubDatabaseHelper() {
        this.recipeRepository = new RecipeRepositoryStub(null);
        this.ingredientRepository = new IngredientRepositoryStub();
        this.tagRepository = new TagRepositoryStub(null);
        this.recipeTagRepository = new RecipeTagRepositoryStub();

        seedDatabase();
    }

    /**
     * Seeds the stub database with initial data for tags and recipes.
     */
    private void seedDatabase() {
        seedTags();
        seedRecipes();
    }

    /**
     * Seeds the stub database with initial tag data.
     */
    private void seedTags() {
        List<Tag> tags = TagSeedData.getSeedTags();
        for (Tag tag : tags) {
            tagRepository.addTag(tag);
        }
    }

    /**
     * Seeds the stub database with initial recipe data, including linking ingredients to recipes.
     */
    private void seedRecipes() {
        List<Recipe> recipes = RecipeSeedData.getSeedRecipes();
        for (Recipe recipe : recipes) {
            int recipeId = recipeRepository.addRecipe(recipe);
            ingredientRepository.addIngredientsToRecipe(recipeId, recipe.getIngredients());
        }
    }

    public IRecipeRepository getRecipeRepository() {
        return recipeRepository;
    }

    public IIngredientRepository getIngredientRepository() {
        return ingredientRepository;
    }

    public ITagRepository getTagRepository() {
        return tagRepository;
    }

    public IRecipeTagRepository getRecipeTagRepository() {
        return recipeTagRepository;
    }
}
