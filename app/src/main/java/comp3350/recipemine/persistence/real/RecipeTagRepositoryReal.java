package comp3350.recipemine.persistence.real;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import comp3350.recipemine.persistence.interfaces.IRecipeTagRepository;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * A real implementation of the IRecipeTagRepository interface that interacts with a SQLite database to
 * manage the relationships between recipes and tags.
 */
public class RecipeTagRepositoryReal implements IRecipeTagRepository {
    private final RealDatabaseHelper realDatabaseHelper;

    public RecipeTagRepositoryReal(RealDatabaseHelper realDatabaseHelper) {
        this.realDatabaseHelper = realDatabaseHelper;
    }

    @Override
    public List<Integer> getTagIdsByRecipeId(int recipeId) {
        SQLiteDatabase db = realDatabaseHelper.getReadableDatabase();
        Cursor cursor = db.query(
                RealDatabaseHelper.TABLE_RECIPE_TAGS,
                new String[]{RealDatabaseHelper.COL_RECIPE_TAG_TAG_ID},
                RealDatabaseHelper.COL_RECIPE_TAG_RECIPE_ID + " = ?",
                new String[]{String.valueOf(recipeId)},
                null,
                null,
                null
        );

        List<Integer> tagIds = new ArrayList<>();
        try {
            while (cursor.moveToNext()) {
                tagIds.add(cursor.getInt(cursor.getColumnIndexOrThrow(RealDatabaseHelper.COL_RECIPE_TAG_TAG_ID)));
            }
        } finally {
            cursor.close();
        }

        return Collections.unmodifiableList(tagIds);
    }

    @Override
    public boolean linkTagToRecipe(int recipeId, int tagId) {
        SQLiteDatabase db = realDatabaseHelper.getWritableDatabase();
        ContentValues values = RealDataMapper.recipeIdTagIdToContentValues(recipeId, tagId);

        long result = db.insertWithOnConflict(RealDatabaseHelper.TABLE_RECIPE_TAGS, null, values, SQLiteDatabase.CONFLICT_IGNORE);

        return result != -1;
    }

    @Override
    public boolean unlinkTagFromRecipe(int recipeId, int tagId) {
        SQLiteDatabase db = realDatabaseHelper.getWritableDatabase();

        int rowsDeleted = db.delete(
                RealDatabaseHelper.TABLE_RECIPE_TAGS,
                RealDatabaseHelper.COL_RECIPE_TAG_RECIPE_ID + " = ? AND " + RealDatabaseHelper.COL_RECIPE_TAG_TAG_ID + " = ?",
                new String[]{String.valueOf(recipeId), String.valueOf(tagId)}
        );

        return rowsDeleted > 0;
    }

    @Override
    public boolean deleteAllTagsFromRecipe(int recipeId) {
        SQLiteDatabase db = realDatabaseHelper.getWritableDatabase();

        int rowsDeleted = db.delete(
                RealDatabaseHelper.TABLE_RECIPE_TAGS,
                RealDatabaseHelper.COL_RECIPE_TAG_RECIPE_ID + " = ?",
                new String[]{String.valueOf(recipeId)}
        );

        return rowsDeleted > 0;
    }
}
