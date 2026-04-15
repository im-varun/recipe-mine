package comp3350.recipemine.business.formatters;

import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.objects.Ingredient;
import comp3350.recipemine.objects.Recipe;
import comp3350.recipemine.devutils.NullInvariant;

/**
 * A utility class for formatting Recipe objects into a readable string format.
 */
public class RecipeFormatter {
    private static final String RECIPE_EMOJI = "🍳";
    private static final String SERVES = "Serves:";
    private static final String INGREDIENTS_HEADER = "🛒 INGREDIENTS:\n";
    private static final String DESCRIPTION_HEADER = "📝 DESCRIPTION:\n";
    private static final String NEWLINE = "\n";

    private RecipeFormatter() {}

    /**
     * Formats a Recipe object into a readable string format.
     * @param recipe The Recipe object to format.
     * @return A formatted string representing the recipe.
     * @throws IllegalArgumentException if the recipe is null.
     */
    public static String formatRecipe(Recipe recipe) {
        NullInvariant.checkNullInvariant(recipe, DeveloperExceptionStrings.RECIPE_NULL);

        StringBuilder sb = new StringBuilder();

        sb.append(RECIPE_EMOJI)
                .append(" ")
                .append(recipe.getTitle())
                .append(NEWLINE);

        sb.append(NEWLINE);

        sb.append(SERVES)
                .append(" ")
                .append(recipe.getServings())
                .append(NEWLINE);

        sb.append(NEWLINE);

        sb.append(INGREDIENTS_HEADER);
        for (Ingredient ingredient : recipe.getIngredients()) {
            sb.append(IngredientFormatter.formatIngredient(ingredient));
        }

        sb.append(NEWLINE);

        sb.append(DESCRIPTION_HEADER);
        sb.append(recipe.getDescription());

        return sb.toString();
    }
}
