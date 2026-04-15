package comp3350.recipemine.devutils;

/**
 * A utility class that contains constant strings for exception messages related to developer errors
 * in the application.
 */
public class DeveloperExceptionStrings {
    // strings related to uninitialized database helpers for persistence repositories
    public static final String REAL_DATABASE_HELPER_NOT_INITIALIZED = "RealDatabaseHelper must be initialized before accessing real repositories";
    public static final String STUB_DATABASE_HELPER_NOT_INITIALIZED = "StubDatabaseHelper must be initialized before accessing stub repositories";

    // strings for null checks related to recipe objects
    public static final String RECIPE_NULL = "Recipe cannot be null";
    public static final String RECIPE_TITLE_NULL = "Recipe title cannot be null";
    public static final String RECIPE_DESCRIPTION_NULL = "Recipe description cannot be null";
    public static final String RECIPE_INGREDIENTS_NULL = "Recipe ingredients cannot be null";

    // strings for null checks related to ingredient objects
    public static final String INGREDIENT_NULL = "Ingredient cannot be null";
    public static final String INGREDIENT_NAME_NULL = "Ingredient name cannot be null";
    public static final String INGREDIENT_UNIT_NULL = "Ingredient unit cannot be null";

    // strings for null checks related to tag objects
    public static final String TAG_NULL = "Tag cannot be null";
    public static final String TAG_NAME_NULL = "Tag name cannot be null";

    // strings for null checks related to search queries
    public static final String SEARCH_QUERY_NULL = "Search query cannot be null";

    private DeveloperExceptionStrings() {}
}
