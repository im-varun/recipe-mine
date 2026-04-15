package comp3350.recipemine.business.validators;

import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.exceptions.InvalidIngredientException;
import comp3350.recipemine.exceptions.InvalidRecipeException;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.devutils.NullInvariant;
import comp3350.recipemine.business.constants.BusinessExceptionStrings;
import java.util.List;

/**
 * A validator class responsible for validating Recipe objects against defined criteria.
 */
public class RecipeValidator {
    private RecipeValidator() {}

    /**
     * Validates the given recipe against defined criteria for title, servings, description, and
     * ingredients.
     * @param recipe The recipe to validate.
     * @throws IllegalArgumentException If the recipe is null.
     * @throws InvalidRecipeException If any of the recipe properties fail their respective validation
     * checks.
     */
    public static void validateRecipe(Recipe recipe) throws InvalidRecipeException {
        checkNull(recipe);
        checkTitle(recipe.getTitle());
        checkServings(recipe.getServings());
        checkDescription(recipe.getDescription());
        checkIngredients(recipe.getIngredients());
    }

    /**
     * Checks if the recipe is null.
     * @param recipe The recipe to check for nullity.
     * @throws IllegalArgumentException If the recipe is null.
     */
    private static void checkNull(Recipe recipe) {
        NullInvariant.checkNullInvariant(recipe, DeveloperExceptionStrings.RECIPE_NULL);
    }

    /**
     * Checks if the recipe title is valid by running all title-related checks.
     * @param title The recipe title to validate.
     * @throws IllegalArgumentException If the title is null.
     * @throws InvalidRecipeException If the title fails any of its validation checks.
     */
    private static void checkTitle(String title) throws InvalidRecipeException {
        checkTitleNull(title);

        String trimmedTitle = title.trim();
        checkTitleEmpty(trimmedTitle);
        checkTitleLength(trimmedTitle);
        checkTitleCharacters(trimmedTitle);
    }

    /**
     * Checks if the recipe title is null.
     * @param title The recipe title to check for nullity.
     * @throws IllegalArgumentException If the title is null.
     */
    private static void checkTitleNull(String title) {
        NullInvariant.checkNullInvariant(title, DeveloperExceptionStrings.RECIPE_TITLE_NULL);
    }

    /**
     * Checks if the recipe title is empty.
     * @param title The recipe title to check for emptiness.
     * @throws InvalidRecipeException If the title is empty.
     */
    private static void checkTitleEmpty(String title) throws InvalidRecipeException {
        if (title.isEmpty()) {
            throw new InvalidRecipeException(BusinessExceptionStrings.RECIPE_TITLE_EMPTY);
        }
    }

    /**
     * Checks if the recipe title meets the minimum and maximum length requirements.
     * @param title The recipe title to check for length.
     * @throws InvalidRecipeException If the title is too short or too long.
     */
    private static void checkTitleLength(String title) throws InvalidRecipeException {
        if (StringValidatorUtility.isTooShort(title)) {
            throw new InvalidRecipeException(BusinessExceptionStrings.RECIPE_TITLE_TOO_SHORT);
        }
        if (StringValidatorUtility.isTooLong(title)) {
            throw new InvalidRecipeException(BusinessExceptionStrings.RECIPE_TITLE_TOO_LONG);
        }
    }

    /**
     * Checks if the recipe title contains only valid characters.
     * @param title The recipe title to check for valid characters.
     * @throws InvalidRecipeException If the title contains invalid characters.
     */
    private static void checkTitleCharacters(String title) throws InvalidRecipeException {
        if (StringValidatorUtility.containsNonAlphanumeric(title)) {
            throw new InvalidRecipeException(BusinessExceptionStrings.RECIPE_TITLE_INVALID_CHARACTERS);
        }
    }

    /**
     * Checks if the number of servings is a natural number greater than 0.
     * @param servings The number of servings to check.
     * @throws InvalidRecipeException If the number of servings is less than or equal to 0.
     */
    private static void checkServings(int servings) throws InvalidRecipeException {
        if (servings <= 0) {
            throw new InvalidRecipeException(BusinessExceptionStrings.RECIPE_SERVINGS_INVALID);
        }
    }

    /**
     * Checks if the recipe description is valid by running all description-related checks.
     * @param description The description to validate.
     * @throws IllegalArgumentException If the description is null.
     * @throws InvalidRecipeException If the description fails any of its validation checks.
     */
    private static void checkDescription(String description) throws InvalidRecipeException {
        checkDescriptionNull(description);

        String trimmedDescription = description.trim();
        checkDescriptionEmpty(trimmedDescription);
    }

    /**
     * Checks if the recipe description is null.
     * @param description The description to check for nullity.
     * @throws InvalidRecipeException If the description is null.
     */
    private static void checkDescriptionNull(String description) {
        NullInvariant.checkNullInvariant(description, DeveloperExceptionStrings.RECIPE_DESCRIPTION_NULL);
    }

    /**
     * Checks if the recipe description is empty.
     * @param description The description to check for emptiness.
     * @throws InvalidRecipeException If the description is empty.
     */
    private static void checkDescriptionEmpty(String description) throws InvalidRecipeException {
        if (description.isEmpty()) {
            throw new InvalidRecipeException(BusinessExceptionStrings.RECIPE_DESCRIPTION_EMPTY);
        }
    }

    /**
     * Checks if the recipe ingredients are valid by running all ingredient-related checks.
     * @param ingredients The list of ingredients to validate.
     * @throws IllegalArgumentException If the ingredients list is null.
     * @throws InvalidRecipeException If the ingredients list fails any of its validation checks,
     * including if any individual ingredient is invalid.
     */
    private static void checkIngredients(List<Ingredient> ingredients) throws InvalidRecipeException {
        checkIngredientsNull(ingredients);
        checkIngredientsEmpty(ingredients);
        checkIngredientsAll(ingredients);
    }

    /**
     * Checks if the ingredients list is null.
     * @param ingredients The list of ingredients to check for nullity.
     * @throws IllegalArgumentException If the ingredients list is null.
     */
    private static void checkIngredientsNull(List<Ingredient> ingredients) {
        NullInvariant.checkNullInvariant(ingredients, DeveloperExceptionStrings.RECIPE_INGREDIENTS_NULL);
    }

    /**
     * Checks if the ingredients list is empty.
     * @param ingredients The list of ingredients to check for emptiness.
     * @throws InvalidRecipeException If the ingredients list is empty.
     */
    private static void checkIngredientsEmpty(List<Ingredient> ingredients) throws InvalidRecipeException {
        if (ingredients.isEmpty()) {
            throw new InvalidRecipeException(BusinessExceptionStrings.RECIPE_INGREDIENTS_EMPTY);
        }
    }

    /**
     * Validates each ingredient in the ingredients list.
     * @param ingredients The list of ingredients to validate individually.
     * @throws InvalidRecipeException If any ingredient is invalid.
     */
    private static void checkIngredientsAll(List<Ingredient> ingredients) throws InvalidRecipeException {
        for (Ingredient ingredient : ingredients) {
            try {
                IngredientValidator.validateIngredient(ingredient);
            } catch (InvalidIngredientException e) {
                throw new InvalidRecipeException(BusinessExceptionStrings.INGREDIENT_INVALID + ": " + e.getMessage());
            }
        }
    }
}