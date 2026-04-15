package comp3350.recipemine.business.formatters;

import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.devutils.NullInvariant;

/**
 * A utility class for formatting Ingredient objects into a readable string format.
 */
public class IngredientFormatter {
    private static final String BULLET = "•";
    private static final String OF = "of";
    private static final String NEWLINE = "\n";

    private IngredientFormatter() {}

    /**
     * Formats an Ingredient object into a readable string format.
     * @param ingredient The Ingredient object to format.
     * @return A formatted string representing the ingredient.
     * @throws IllegalArgumentException if the ingredient is null.
     */
    public static String formatIngredient(Ingredient ingredient) {
        NullInvariant.checkNullInvariant(ingredient, DeveloperExceptionStrings.INGREDIENT_NULL);

        StringBuilder sb = new StringBuilder();

        sb.append(BULLET)
                .append(" ")
                .append(ingredient.getQuantity())
                .append(" ")
                .append(ingredient.getUnit())
                .append(" ")
                .append(OF)
                .append(" ")
                .append(ingredient.getName())
                .append(NEWLINE);

        return sb.toString();
    }
}
