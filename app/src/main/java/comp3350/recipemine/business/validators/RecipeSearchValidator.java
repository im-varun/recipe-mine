package comp3350.recipemine.business.validators;

import comp3350.recipemine.exceptions.InvalidSearchException;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.devutils.NullInvariant;
import comp3350.recipemine.business.constants.BusinessExceptionStrings;


/**
 * A validator class for validating recipe search queries.
 */
public class RecipeSearchValidator {
    private RecipeSearchValidator() {}

    /**
     * Validates the given search query against defined criteria.
     * @param query The search query to validate.
     * @throws IllegalArgumentException If the search query is null.
     * @throws InvalidSearchException If the search query is invalid based on the defined criteria.
     */
    public static void validateSearch(String query) throws InvalidSearchException {
        checkNull(query);

        String trimmedQuery = query.trim();
        checkEmpty(trimmedQuery);
        checkLength(trimmedQuery);
        checkCharacters(trimmedQuery);
    }

    /**
     * Checks if the search query is null.
     * @param query The search query to check for nullity.
     * @throws IllegalArgumentException If the search query is null.
     */
    private static void checkNull(String query) {
        NullInvariant.checkNullInvariant(query, DeveloperExceptionStrings.SEARCH_QUERY_NULL);
    }

    /**
     * Checks if the search query is empty.
     * @param query The search query to check for emptiness.
     * @throws InvalidSearchException If the search query is empty.
     */
    private static void checkEmpty(String query) throws InvalidSearchException {
        if (query.isEmpty()) {
            throw new InvalidSearchException(BusinessExceptionStrings.SEARCH_EMPTY);
        }
    }

    /**
     * Checks if the search query meets the minimum and maximum length requirements.
     * @param query The search query to check for length.
     * @throws InvalidSearchException If the search query is too short or too long.
     */
    private static void checkLength(String query) throws InvalidSearchException {
        if (StringValidatorUtility.isTooShort(query)) {
            throw new InvalidSearchException(BusinessExceptionStrings.SEARCH_TOO_SHORT);
        }
        if (StringValidatorUtility.isTooLong(query)) {
            throw new InvalidSearchException(BusinessExceptionStrings.SEARCH_TOO_LONG);
        }
    }

    /**
     * Checks if the search query contains only valid characters (letters, numbers, and spaces).
     * @param query The search query to check for valid characters.
     * @throws InvalidSearchException If the search query contains invalid characters.
     */
    private static void checkCharacters(String query) throws InvalidSearchException {
        if (StringValidatorUtility.containsNonAlphanumeric(query)) {
            throw new InvalidSearchException(BusinessExceptionStrings.SEARCH_INVALID_CHARACTERS);
        }
    }
}
