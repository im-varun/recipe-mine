package comp3350.recipemine.persistence.real;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.persistence.seed.RecipeSeedData;
import comp3350.recipemine.persistence.seed.TagSeedData;
import java.util.List;

/**
 * A helper class to manage the creation and seeding of the real (SQLite) database with initial data
 * for tags and recipes.
 */
public class RealDatabaseHelper extends SQLiteOpenHelper {
    public static final int DB_VERSION = 1;

    public static final String TABLE_RECIPES = "recipes";
    public static final String TABLE_INGREDIENTS = "ingredients";
    public static final String TABLE_TAGS = "tags";
    public static final String TABLE_RECIPE_TAGS = "recipe_tags";

    public static final String COL_ID = "id";

    public static final String COL_RECIPE_TITLE = "title";
    public static final String COL_RECIPE_SERVINGS = "servings";
    public static final String COL_RECIPE_DESCRIPTION = "description";
    public static final String COL_RECIPE_IS_FAVORITE = "is_favorite";

    public static final String COL_INGREDIENT_RECIPE_ID = "recipe_id";
    public static final String COL_INGREDIENT_NAME = "name";
    public static final String COL_INGREDIENT_UNIT = "unit";
    public static final String COL_INGREDIENT_QUANTITY = "quantity";

    public static final String COL_TAG_NAME = "name";

    public static final String COL_RECIPE_TAG_RECIPE_ID = "recipe_id";
    public static final String COL_RECIPE_TAG_TAG_ID = "tag_id";

    public RealDatabaseHelper(Context context, String dbName) {
        super(context, dbName, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        createTables(db);
        seedDatabase(db);
    }

    /**
     * Creates the necessary tables for the application.
     * @param db The SQLiteDatabase instance to execute the table creation statements on.
     */
    private void createTables(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_RECIPES + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_RECIPE_TITLE + " TEXT, " +
                COL_RECIPE_SERVINGS + " INTEGER, " +
                COL_RECIPE_DESCRIPTION + " TEXT, " +
                COL_RECIPE_IS_FAVORITE + " INTEGER)");

        db.execSQL("CREATE TABLE " + TABLE_INGREDIENTS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_INGREDIENT_RECIPE_ID + " INTEGER, " +
                COL_INGREDIENT_NAME + " TEXT, " +
                COL_INGREDIENT_UNIT + " TEXT, " +
                COL_INGREDIENT_QUANTITY + " REAL, " +
                "FOREIGN KEY(" + COL_INGREDIENT_RECIPE_ID + ") REFERENCES " + TABLE_RECIPES + "(" + COL_ID + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + TABLE_TAGS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TAG_NAME + " TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_RECIPE_TAGS + " (" +
                COL_RECIPE_TAG_RECIPE_ID + " INTEGER, " +
                COL_RECIPE_TAG_TAG_ID + " INTEGER, " +
                "PRIMARY KEY (" + COL_RECIPE_TAG_RECIPE_ID + ", " + COL_RECIPE_TAG_TAG_ID + "), " +
                "FOREIGN KEY(" + COL_RECIPE_TAG_RECIPE_ID + ") REFERENCES " + TABLE_RECIPES + "(" + COL_ID + ") ON DELETE CASCADE, " +
                "FOREIGN KEY(" + COL_RECIPE_TAG_TAG_ID + ") REFERENCES " + TABLE_TAGS + "(" + COL_ID + ") ON DELETE CASCADE)");
    }

    /**
     * Seeds the database with initial data for tags and recipes.
     * @param db The SQLiteDatabase instance to execute the seeding operations on.
     */
    private void seedDatabase(SQLiteDatabase db) {
        db.beginTransaction();
        try {
            seedTags(db);
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }

        db.beginTransaction();
        try {
            seedRecipes(db);
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    /**
     * Seeds the tags table with initial data from the TagSeedData class.
     * @param db The SQLiteDatabase instance to execute the seeding operations on.
     */
    private void seedTags(SQLiteDatabase db) {
        List<Tag> tags = TagSeedData.getSeedTags();
        for (Tag tag : tags) {
            ContentValues values = RealDataMapper.tagToContentValues(tag);
            db.insert(TABLE_TAGS, null, values);
        }
    }

    /**
     * Seeds the recipes table with initial data from the RecipeSeedData class, and also seeds the
     * ingredients for each recipe.
     * @param db The SQLiteDatabase instance to execute the seeding operations on.
     */
    private void seedRecipes(SQLiteDatabase db) {
        List<Recipe> recipes = RecipeSeedData.getSeedRecipes();
        for (Recipe recipe : recipes) {
            ContentValues values = RealDataMapper.recipeToContentValues(recipe);
            long recipeId = db.insert(TABLE_RECIPES, null, values);
            seedIngredientsForRecipe(db, (int) recipeId, recipe.getIngredients());
        }
    }

    /**
     * Seeds the ingredients for a specific recipe by inserting them into the ingredients table with a
     * foreign key reference to the recipe.
     * @param db The SQLiteDatabase instance to execute the seeding operations on.
     * @param recipeId The ID of the recipe to which the ingredients belong.
     * @param ingredients The list of ingredients to be seeded for the specified recipe.
     */
    private void seedIngredientsForRecipe(SQLiteDatabase db, int recipeId, List<Ingredient> ingredients) {
        for (Ingredient ingredient : ingredients) {
            ContentValues values = RealDataMapper.ingredientToContentValues(recipeId, ingredient);
            db.insert(TABLE_INGREDIENTS, null, values);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        dropTables(db);
        onCreate(db);
    }

    /**
     * Drops all existing tables in the database to prepare for an upgrade.
     * @param db The SQLiteDatabase instance to execute the table dropping statements on.
     */
    private void dropTables(SQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECIPE_TAGS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INGREDIENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TAGS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECIPES);
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        db.execSQL("PRAGMA foreign_keys=ON;");
    }
}
