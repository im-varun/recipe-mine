package comp3350.recipemine.business.validators;

/**
 * A utility class that provides common string validation methods for other validators.
 */
public class StringValidatorUtility {
    private static final int MIN_STRING_LENGTH = 2;
    private static final int MAX_STRING_LENGTH = 255;
    private static final String ALPHANUMERIC_SPACE_REGEX = "^[a-zA-Z0-9\\s]+$";

    private StringValidatorUtility() {}

    /**
     * Checks if the provided string is too short based on the defined minimum length.
     * @param str The string to check for minimum length.
     * @return true If the string is too short, false otherwise.
     */
    public static boolean isTooShort(String str) {
        return str.length() < MIN_STRING_LENGTH;
    }

    /**
     * Checks if the provided string is too long based on the defined maximum length.
     * @param str The string to check for maximum length.
     * @return true If the string is too long, false otherwise.
     */
    public static boolean isTooLong(String str) {
        return str.length() > MAX_STRING_LENGTH;
    }

    /**
     * Checks if the provided string contains only alphanumeric characters and spaces based on the
     * defined regex.
     * @param str The string to check for valid characters.
     * @return true If the string contains non-alphanumeric characters (excluding spaces), false otherwise.
     */
    public static boolean containsNonAlphanumeric(String str) {
        return !str.matches(ALPHANUMERIC_SPACE_REGEX);
    }
}
