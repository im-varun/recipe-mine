package comp3350.recipemine.persistence.real;

import android.content.ContentValues;
import android.database.Cursor;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.objects.Tag;

/**
 * A utility class that provides methods to convert between database records (Cursor) and domain
 * objects (Recipe, Ingredient, Tag), as well as methods to convert domain objects into ContentValues
 * for database insertion or update.
 */
public class RealDataMapper {
    private RealDataMapper() {}

    /**
     * Converts a Cursor pointing to an ingredient record into an Ingredient object.
     * @param cursor The Cursor containing the ingredient data, positioned at the correct record.
     * @return An Ingredient object populated with the data from the cursor.
     */
    public static Ingredient cursorToIngredient(Cursor cursor) {
        String name = cursor.getString(cursor.getColumnIndexOrThrow(RealDatabaseHelper.COL_INGREDIENT_NAME));
        String unit = cursor.getString(cursor.getColumnIndexOrThrow(RealDatabaseHelper.COL_INGREDIENT_UNIT));
        double quantity = cursor.getDouble(cursor.getColumnIndexOrThrow(RealDatabaseHelper.COL_INGREDIENT_QUANTITY));
        return new Ingredient(name, unit, quantity);
    }

    /**
     * Converts an Ingredient object into ContentValues for database insertion or update.
     * @param recipeId The ID of the recipe this ingredient belongs to, used to maintain the
     *                 relationship in the database.
     * @param ingredient The Ingredient object to be converted into ContentValues for database
     *                   insertion or update.
     * @return ContentValues containing the ingredient data, ready for insertion or update in the database.
     */
    public static ContentValues ingredientToContentValues(int recipeId, Ingredient ingredient) {
        ContentValues values = new ContentValues();
        values.put(RealDatabaseHelper.COL_INGREDIENT_RECIPE_ID, recipeId);
        values.put(RealDatabaseHelper.COL_INGREDIENT_NAME, ingredient.getName());
        values.put(RealDatabaseHelper.COL_INGREDIENT_UNIT, ingredient.getUnit());
        values.put(RealDatabaseHelper.COL_INGREDIENT_QUANTITY, ingredient.getQuantity());
        return values;
    }

    /**
     * Converts a Cursor pointing to a recipe record into a Recipe object.
     * @param cursor The Cursor containing the recipe data, positioned at the correct record.
     * @return A Recipe object populated with the data from the cursor.
     */
    public static Recipe cursorToRecipe(Cursor cursor) {
        int id = cursor.getInt(cursor.getColumnIndexOrThrow(RealDatabaseHelper.COL_ID));
        String title = cursor.getString(cursor.getColumnIndexOrThrow(RealDatabaseHelper.COL_RECIPE_TITLE));
        int servings = cursor.getInt(cursor.getColumnIndexOrThrow(RealDatabaseHelper.COL_RECIPE_SERVINGS));
        String description = cursor.getString(cursor.getColumnIndexOrThrow(RealDatabaseHelper.COL_RECIPE_DESCRIPTION));
        boolean isFavorite = cursor.getInt(cursor.getColumnIndexOrThrow(RealDatabaseHelper.COL_RECIPE_IS_FAVORITE)) == 1;
        return new Recipe(id, title, servings, description, isFavorite);
    }

    /**
     * Converts a Recipe object into ContentValues for database insertion or update.
     * @param recipe The Recipe object to be converted into ContentValues for database insertion or update.
     * @return ContentValues containing the recipe data, ready for insertion or update in the database.
     */
    public static ContentValues recipeToContentValues(Recipe recipe) {
        ContentValues values = new ContentValues();
        values.put(RealDatabaseHelper.COL_RECIPE_TITLE, recipe.getTitle());
        values.put(RealDatabaseHelper.COL_RECIPE_SERVINGS, recipe.getServings());
        values.put(RealDatabaseHelper.COL_RECIPE_DESCRIPTION, recipe.getDescription());
        values.put(RealDatabaseHelper.COL_RECIPE_IS_FAVORITE, recipe.isFavorite() ? 1 : 0);
        return values;
    }

    /**
     * Converts a Cursor pointing to a tag record into a Tag object.
     * @param cursor The Cursor containing the tag data, positioned at the correct record.
     * @return A Tag object populated with the data from the cursor.
     */
    public static Tag cursorToTag(Cursor cursor) {
        int id = cursor.getInt(cursor.getColumnIndexOrThrow(RealDatabaseHelper.COL_ID));
        String name = cursor.getString(cursor.getColumnIndexOrThrow(RealDatabaseHelper.COL_TAG_NAME));
        return new Tag(id, name);
    }

    /**
     * Converts a Tag object into ContentValues for database insertion.
     * @param tag The Tag object to be converted into ContentValues for database insertion.
     * @return ContentValues containing the tag data, ready for insertion in the database.
     */
    public static ContentValues tagToContentValues(Tag tag) {
        ContentValues values = new ContentValues();
        values.put(RealDatabaseHelper.COL_TAG_NAME, tag.getName());
        return values;
    }

    /**
     * Converts a recipe ID and tag ID into ContentValues for insertion into the recipe_tags junction table.
     * @param recipeId The ID of the recipe to be linked to the tag.
     * @param tagId The ID of the tag to be linked to the recipe.
     * @return ContentValues containing the recipe ID and tag ID, ready for insertion into the
     * recipe_tags junction table.
     */
    public static ContentValues recipeIdTagIdToContentValues(int recipeId, int tagId) {
        ContentValues values = new ContentValues();
        values.put(RealDatabaseHelper.COL_RECIPE_TAG_RECIPE_ID, recipeId);
        values.put(RealDatabaseHelper.COL_RECIPE_TAG_TAG_ID, tagId);

        return values;
    }
}
