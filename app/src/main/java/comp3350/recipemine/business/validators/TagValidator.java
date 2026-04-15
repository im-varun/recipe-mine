package comp3350.recipemine.business.validators;

import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.exceptions.InvalidTagException;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.devutils.NullInvariant;
import comp3350.recipemine.business.constants.BusinessExceptionStrings;

/**
 * A validator class for validating Tag objects.
 */
public class TagValidator {
    private TagValidator() {}

    /**
     * Validates a Tag object.
     * @param tag The Tag object to validate.
     * @throws IllegalArgumentException If the Tag object is null.
     * @throws InvalidTagException If the Tag object is invalid.
     */
    public static void validateTag(Tag tag) throws InvalidTagException {
        checkNull(tag);
        checkName(tag.getName());
    }

    /**
     * Checks if the Tag object is null.
     * @param tag The Tag object to check.
     * @throws IllegalArgumentException If the Tag object is null.
     */
    private static void checkNull(Tag tag) {
        NullInvariant.checkNullInvariant(tag, DeveloperExceptionStrings.TAG_NULL);
    }

    /**
     * Checks if the Tag name is valid.
     * @param name The name of the Tag to check.
     * @throws IllegalArgumentException If the name is null.
     * @throws InvalidTagException If the name is empty, too short, too long, or contains invalid characters.
     */
    private static void checkName(String name) throws InvalidTagException {
        checkNameNull(name);

        String trimmedName = name.trim();
        checkNameEmpty(trimmedName);
        checkNameLength(trimmedName);
        checkNameCharacters(trimmedName);
    }

    /**
     * Checks if the name is null.
     * @param name The name to check.
     * @throws IllegalArgumentException If the name is null.
     */
    private static void checkNameNull(String name) {
        NullInvariant.checkNullInvariant(name, DeveloperExceptionStrings.TAG_NAME_NULL);
    }

    /**
     * Checks if the name is empty.
     * @param name The name to check.
     * @throws InvalidTagException If the name is empty.
     */
    private static void checkNameEmpty(String name) throws InvalidTagException {
        if (name.isEmpty()) {
            throw new InvalidTagException(BusinessExceptionStrings.TAG_NAME_EMPTY);
        }
    }

    /**
     * Checks if the name is too short or too long.
     * @param name The name to check.
     * @throws InvalidTagException If the name is too short or too long.
     */
    private static void checkNameLength(String name) throws InvalidTagException {
        if (StringValidatorUtility.isTooShort(name)) {
            throw new InvalidTagException(BusinessExceptionStrings.TAG_NAME_TOO_SHORT);
        }
        if (StringValidatorUtility.isTooLong(name)) {
            throw new InvalidTagException(BusinessExceptionStrings.TAG_NAME_TOO_LONG);
        }
    }

    /**
     * Checks if the name contains invalid characters.
     * @param name The name to check.
     * @throws InvalidTagException If the name contains invalid characters.
     */
    private static void checkNameCharacters(String name) throws InvalidTagException {
        if (StringValidatorUtility.containsNonAlphanumeric(name)) {
            throw new InvalidTagException(BusinessExceptionStrings.TAG_NAME_INVALID_CHARACTERS);
        }
    }
}
