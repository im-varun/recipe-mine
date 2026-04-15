package comp3350.recipemine.business.constants;


/**
 * A class containing constant strings for exceptions thrown by the business layer of the application.
 */
public class BusinessExceptionStrings {
    // strings for exceptions related to search query validation
    public static final String SEARCH_EMPTY = "Search query cannot be empty";
    public static final String SEARCH_TOO_SHORT = "Search query is too short";
    public static final String SEARCH_TOO_LONG = "Search query is too long";
    public static final String SEARCH_INVALID_CHARACTERS = "Search query contains invalid characters";

    // strings for exceptions related to recipe validation
    public static final String RECIPE_TITLE_EMPTY = "Recipe title cannot be empty";
    public static final String RECIPE_TITLE_TOO_SHORT = "Recipe title is too short";
    public static final String RECIPE_TITLE_TOO_LONG = "Recipe title is too long";
    public static final String RECIPE_TITLE_INVALID_CHARACTERS = "Recipe title contains invalid characters";
    public static final String RECIPE_SERVINGS_INVALID = "Recipe servings must be greater than zero";
    public static final String RECIPE_DESCRIPTION_EMPTY = "Recipe description cannot be empty";
    public static final String RECIPE_INGREDIENTS_EMPTY = "Recipe must contain at least one ingredient";

    // strings for exceptions related to ingredient validation
    public static final String INGREDIENT_INVALID = "Ingredient is invalid";
    public static final String INGREDIENT_NAME_EMPTY = "Ingredient name cannot be empty";
    public static final String INGREDIENT_NAME_TOO_SHORT = "Ingredient name is too short";
    public static final String INGREDIENT_NAME_TOO_LONG = "Ingredient name is too long";
    public static final String INGREDIENT_NAME_INVALID_CHARACTERS = "Ingredient name contains invalid characters";
    public static final String INGREDIENT_UNIT_TYPE_INVALID = "Ingredient unit type is invalid";
    public static final String INGREDIENT_QUANTITY_INVALID = "Ingredient quantity must be greater than zero";

    // strings for exceptions related to ingredients scaling validation
    public static final String SCALING_INGREDIENTS_EMPTY = "Ingredients list is empty";
    public static final String SCALING_SERVINGS_INVALID = "Servings must be greater than zero";

    // strings for exceptions related to tag validation
    public static final String TAG_NAME_EMPTY = "Tag name cannot be empty";
    public static final String TAG_NAME_TOO_SHORT = "Tag name is too short";
    public static final String TAG_NAME_TOO_LONG = "Tag name is too long";
    public static final String TAG_NAME_INVALID_CHARACTERS = "Tag name contains invalid characters";

    // strings for exceptions related to recipe database operations and failures
    public static final String RECIPE_NOT_FOUND = "Recipe not found";
    public static final String RECIPE_ADD_FAILED = "Failed to add recipe";
    public static final String RECIPE_UPDATE_FAILED = "Failed to update recipe";
    public static final String RECIPE_DELETE_FAILED = "Failed to delete recipe";
    public static final String RECIPE_CLEANUP_FAILED = "Failed to clean up recipe after ingredient add failure";

    // strings for exceptions related to ingredient database operations and failures
    public static final String INGREDIENTS_ADD_FAILED = "Failed to add ingredients";
    public static final String INGREDIENTS_UPDATE_FAILED = "Failed to update ingredients";
    public static final String INGREDIENTS_DELETE_FAILED = "Failed to delete ingredients";

    // strings for exceptions related to tag database operations and failures
    public static final String TAG_ADD_FAILED = "Failed to add tag";

    // strings for exceptions related to recipe-tag association database operations and failures
    public static final String RECIPE_TAG_TOGGLE_FAILED = "Failed to toggle tag for recipe";

    // strings for exceptions related to ID validation
    public static final String ID_INVALID = "ID must be greater than zero";

    private BusinessExceptionStrings() {}
}
