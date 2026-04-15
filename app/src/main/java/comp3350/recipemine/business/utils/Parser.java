package comp3350.recipemine.business.utils;

/**
 * A utility class for parsing strings to numeric types with error handling.
 */
public class Parser {
    private Parser() {}

    /**
     * Parses a string to an integer. If the string is not a valid integer or is null, it returns 0.
     * @param str The string to be parsed.
     * @return The integer value of the string, or 0 if parsing fails.
     */
    public static int parseStringToInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException | NullPointerException e) {
            return 0;
        }
    }

    /**
     * Parses a string to a double. If the string is not a valid double or is null, it returns 0.0.
     * @param str The string to be parsed.
     * @return The double value of the string, or 0.0 if parsing fails.
     */
    public static double parseStringToDouble(String str) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException | NullPointerException e) {
            return 0.0;
        }
    }
}
