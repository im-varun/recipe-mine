package comp3350.recipemine.persistence.real;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.devutils.NullInvariant;
import comp3350.recipemine.persistence.interfaces.IIngredientRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A real implementation of the IIngredientRepository interface that interacts with a SQLite database to
 * manage Ingredient objects.
 */
public class IngredientRepositoryReal implements IIngredientRepository {
    private final RealDatabaseHelper realDatabaseHelper;

    public IngredientRepositoryReal(RealDatabaseHelper realDatabaseHelper) {
        this.realDatabaseHelper = realDatabaseHelper;
    }

    @Override
    public List<Ingredient> getIngredientsByRecipeId(int recipeId) {
        SQLiteDatabase db = realDatabaseHelper.getReadableDatabase();
        Cursor cursor = db.query(
                RealDatabaseHelper.TABLE_INGREDIENTS,
                null,
                RealDatabaseHelper.COL_INGREDIENT_RECIPE_ID + " = ?",
                new String[]{String.valueOf(recipeId)},
                null,
                null,
                null
        );

        List<Ingredient> ingredients = new ArrayList<>();
        try {
            while (cursor.moveToNext()) {
                Ingredient ingredient = RealDataMapper.cursorToIngredient(cursor);
                ingredients.add(ingredient);
            }
        } finally {
            cursor.close();
        }

        return Collections.unmodifiableList(ingredients);
    }

    @Override
    public boolean addIngredientsToRecipe(int recipeId, List<Ingredient> ingredients) {
        NullInvariant.checkNullInvariant(ingredients, DeveloperExceptionStrings.RECIPE_INGREDIENTS_NULL);

        SQLiteDatabase db = realDatabaseHelper.getWritableDatabase();

        db.beginTransaction();
        try {
            for (Ingredient ingredient : ingredients) {
                NullInvariant.checkNullInvariant(ingredient, DeveloperExceptionStrings.INGREDIENT_NULL);

                ContentValues values = RealDataMapper.ingredientToContentValues(recipeId, ingredient);

                long result = db.insert(RealDatabaseHelper.TABLE_INGREDIENTS, null, values);
                if (result == -1) {
                    return false;
                }
            }

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }

        return true;
    }

    @Override
    public boolean updateIngredientsForRecipe(int recipeId, List<Ingredient> updatedIngredients) {
        NullInvariant.checkNullInvariant(updatedIngredients, DeveloperExceptionStrings.RECIPE_INGREDIENTS_NULL);

        SQLiteDatabase db = realDatabaseHelper.getWritableDatabase();

        db.beginTransaction();
        try {
            db.delete(
                    RealDatabaseHelper.TABLE_INGREDIENTS,
                    RealDatabaseHelper.COL_INGREDIENT_RECIPE_ID + " = ?",
                    new String[]{String.valueOf(recipeId)}
            );

            for (Ingredient ingredient : updatedIngredients) {
                NullInvariant.checkNullInvariant(ingredient, DeveloperExceptionStrings.INGREDIENT_NULL);

                ContentValues values = RealDataMapper.ingredientToContentValues(recipeId, ingredient);

                long result = db.insert(RealDatabaseHelper.TABLE_INGREDIENTS, null, values);
                if (result == -1) {
                    return false;
                }
            }

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }

        return true;
    }

    @Override
    public boolean deleteIngredientsByRecipeId(int recipeId) {
        SQLiteDatabase db = realDatabaseHelper.getWritableDatabase();

        int rowsDeleted = db.delete(
                RealDatabaseHelper.TABLE_INGREDIENTS,
                RealDatabaseHelper.COL_INGREDIENT_RECIPE_ID + " = ?",
                new String[]{String.valueOf(recipeId)}
        );

        return rowsDeleted > 0;
    }
}
