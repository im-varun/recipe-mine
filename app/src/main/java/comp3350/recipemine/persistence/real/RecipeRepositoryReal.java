package comp3350.recipemine.persistence.real;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.devutils.NullInvariant;
import comp3350.recipemine.persistence.interfaces.IRecipeRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A real implementation of the IRecipeRepository interface that interacts with a SQLite database to
 * manage Recipe objects.
 */
public class RecipeRepositoryReal implements IRecipeRepository {
    private final RealDatabaseHelper realDatabaseHelper;

    public RecipeRepositoryReal(RealDatabaseHelper realDatabaseHelper) {
        this.realDatabaseHelper = realDatabaseHelper;
    }

    @Override
    public Recipe getRecipeById(int recipeId) {
        SQLiteDatabase db = realDatabaseHelper.getReadableDatabase();
        Cursor cursor = db.query(
                RealDatabaseHelper.TABLE_RECIPES,
                null,
                RealDatabaseHelper.COL_ID + " = ?",
                new String[]{String.valueOf(recipeId)},
                null,
                null,
                null
        );

        try {
            if (cursor.moveToFirst()) {
                Recipe recipe = RealDataMapper.cursorToRecipe(cursor);
                return recipe;
            }
        } finally {
            cursor.close();
        }

        return null;
    }

    @Override
    public List<Recipe> getAllRecipes() {
        SQLiteDatabase db = realDatabaseHelper.getReadableDatabase();
        Cursor cursor = db.query(
                RealDatabaseHelper.TABLE_RECIPES,
                null,
                null,
                null,
                null,
                null,
                null
        );

        return extractRecipesFromCursor(cursor);
    }

    @Override
    public List<Recipe> getRecipesByQuery(String query) {
        NullInvariant.checkNullInvariant(query, DeveloperExceptionStrings.SEARCH_QUERY_NULL);

        SQLiteDatabase db = realDatabaseHelper.getReadableDatabase();
        Cursor cursor = db.query(
                RealDatabaseHelper.TABLE_RECIPES,
                null,
                RealDatabaseHelper.COL_RECIPE_TITLE + " LIKE ?",
                new String[]{"%" + query + "%"},
                null,
                null,
                null
        );

        return extractRecipesFromCursor(cursor);
    }

    @Override
    public List<Recipe> getFavoriteRecipes() {
        SQLiteDatabase db = realDatabaseHelper.getReadableDatabase();
        Cursor cursor = db.query(
                RealDatabaseHelper.TABLE_RECIPES,
                null,
                RealDatabaseHelper.COL_RECIPE_IS_FAVORITE + " = 1",
                null,
                null,
                null,
                null
        );

        return extractRecipesFromCursor(cursor);
    }

    @Override
    public int addRecipe(Recipe newRecipe) {
        NullInvariant.checkNullInvariant(newRecipe, DeveloperExceptionStrings.RECIPE_NULL);

        SQLiteDatabase db = realDatabaseHelper.getWritableDatabase();
        ContentValues values = RealDataMapper.recipeToContentValues(newRecipe);

        long newRowId = db.insert(RealDatabaseHelper.TABLE_RECIPES, null, values);

        return (int) newRowId;
    }

    @Override
    public boolean updateRecipe(Recipe updatedRecipe) {
        NullInvariant.checkNullInvariant(updatedRecipe, DeveloperExceptionStrings.RECIPE_NULL);

        SQLiteDatabase db = realDatabaseHelper.getWritableDatabase();
        ContentValues values = RealDataMapper.recipeToContentValues(updatedRecipe);

        int rowsAffected = db.update(
                RealDatabaseHelper.TABLE_RECIPES,
                values,
                RealDatabaseHelper.COL_ID + " = ?",
                new String[]{String.valueOf(updatedRecipe.getId())}
        );

        return rowsAffected > 0;
    }

    @Override
    public boolean deleteRecipe(int recipeId) {
        SQLiteDatabase db = realDatabaseHelper.getWritableDatabase();

        int rowsDeleted = db.delete(
                RealDatabaseHelper.TABLE_RECIPES,
                RealDatabaseHelper.COL_ID + " = ?",
                new String[]{String.valueOf(recipeId)}
        );

        return rowsDeleted > 0;
    }

    /**
     * Helper method to extract a list of Recipe objects from a Cursor.
     * @param cursor The Cursor containing the query results.
     * @return An unmodifiable list of Recipe objects extracted from the Cursor.
     */
    private List<Recipe> extractRecipesFromCursor(Cursor cursor) {
        List<Recipe> recipes = new ArrayList<>();
        try {
            while (cursor.moveToNext()) {
                Recipe recipe = RealDataMapper.cursorToRecipe(cursor);
                recipes.add(recipe);
            }
        } finally {
            cursor.close();
        }

        return Collections.unmodifiableList(recipes);
    }
}
