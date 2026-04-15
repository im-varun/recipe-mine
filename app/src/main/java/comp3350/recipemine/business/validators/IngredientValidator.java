package comp3350.recipemine.business.validators;

import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.IngredientUnitType;
import comp3350.recipemine.exceptions.InvalidIngredientException;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.devutils.NullInvariant;
import comp3350.recipemine.business.constants.BusinessExceptionStrings;
import java.util.List;

/**
 * A validator class responsible for validating Ingredient objects against defined criteria.
 */
public class IngredientValidator {
    private IngredientValidator() {}

    /**
     * Validates the given ingredient against defined criteria.
     * @param ingredient The ingredient to validate.
     * @throws IllegalArgumentException If the ingredient is null.
     * @throws InvalidIngredientException If the ingredient fails any of the validation checks.
     */
    public static void validateIngredient(Ingredient ingredient) throws InvalidIngredientException {
        checkNull(ingredient);
        checkName(ingredient.getName());
        checkUnit(ingredient.getUnit());
        checkQuantity(ingredient.getQuantity());
    }

    /**
     * Checks if the ingredient is null.
     * @param ingredient The ingredient to check for nullity.
     * @throws IllegalArgumentException If the ingredient is null.
     */
    private static void checkNull(Ingredient ingredient) {
        NullInvariant.checkNullInvariant(ingredient, DeveloperExceptionStrings.INGREDIENT_NULL);
    }

    /**
     * Checks the given ingredient name against defined criteria.
     * @param name The ingredient's name to check.
     * @throws IllegalArgumentException If the name is null.
     * @throws InvalidIngredientException If the name fails any of its validation checks.
     */
    private static void checkName(String name) throws InvalidIngredientException {
        checkNameNull(name);

        String trimmedName = name.trim();
        checkNameEmpty(trimmedName);
        checkNameLength(trimmedName);
        checkNameCharacters(trimmedName);
    }

    /**
     * Checks if the ingredient's name is null.
     * @param name The ingredient's name to check for null.
     * @throws IllegalArgumentException If the ingredient's name is null.
     */
    private static void checkNameNull(String name) {
        NullInvariant.checkNullInvariant(name, DeveloperExceptionStrings.INGREDIENT_NAME_NULL);
    }

    /**
     * Checks if the ingredient's name is empty.
     * @param name The ingredient's name to check for emptiness.
     * @throws InvalidIngredientException If the ingredient's name is empty.
     */
    private static void checkNameEmpty(String name) throws InvalidIngredientException {
        if (name.isEmpty()) {
            throw new InvalidIngredientException(BusinessExceptionStrings.INGREDIENT_NAME_EMPTY);
        }
    }

    /**
     * Checks if the ingredient's name meets the minimum and maximum length requirements.
     * @param name The ingredient's name to check for length.
     * @throws InvalidIngredientException If the ingredient's name is too short or too long.
     */
    private static void checkNameLength(String name) throws InvalidIngredientException {
        if (StringValidatorUtility.isTooShort(name)) {
            throw new InvalidIngredientException(BusinessExceptionStrings.INGREDIENT_NAME_TOO_SHORT);
        }
        if (StringValidatorUtility.isTooLong(name)) {
            throw new InvalidIngredientException(BusinessExceptionStrings.INGREDIENT_NAME_TOO_LONG);
        }
    }

    /**
     * Checks if the ingredient's name contains only valid characters (letters, numbers, and spaces).
     * @param name The ingredient's name to check for valid characters.
     * @throws InvalidIngredientException If the ingredient's name contains invalid characters.
     */
    private static void checkNameCharacters(String name) throws InvalidIngredientException {
        if(StringValidatorUtility.containsNonAlphanumeric(name)) {
            throw new InvalidIngredientException(BusinessExceptionStrings.INGREDIENT_NAME_INVALID_CHARACTERS);
        }
    }

    /**
     * Checks the given ingredient unit against defined criteria.
     * @param unit The ingredient's unit to check.
     * @throws InvalidIngredientException If the ingredient's unit fails any of its validation checks.
     */
    private static void checkUnit(String unit) throws InvalidIngredientException {
        checkUnitNull(unit);
        checkUnitType(unit);
    }

    /**
     * Checks if the ingredient's unit is null.
     * @param unit The ingredient's unit to check for nullity.
     * @throws IllegalArgumentException If the ingredient's unit is null.
     */
    private static void checkUnitNull(String unit) {
        NullInvariant.checkNullInvariant(unit, DeveloperExceptionStrings.INGREDIENT_UNIT_NULL);
    }

    /**
     * Checks if the ingredient's unit is a valid unit type defined in the IngredientUnitType model.
     * @param unit The ingredient's unit to check for validity.
     * @throws InvalidIngredientException If the ingredient's unit is not a valid unit type defined
     * in the IngredientUnitType model.
     */
    private static void checkUnitType(String unit) throws InvalidIngredientException {
        List<String> validUnits = IngredientUnitType.getAllUnits();
        if (!validUnits.contains(unit)) {
            throw new InvalidIngredientException(BusinessExceptionStrings.INGREDIENT_UNIT_TYPE_INVALID);
        }
    }

    /**
     * Checks if the ingredient's quantity is positive.
     * @param quantity The ingredient's quantity to check to be positive.
     * @throws InvalidIngredientException If the ingredient's quantity is not positive.
     */
    private static void checkQuantity(double quantity) throws InvalidIngredientException {
        if (quantity <= 0) {
            throw new InvalidIngredientException(BusinessExceptionStrings.INGREDIENT_QUANTITY_INVALID);
        }
    }
}
