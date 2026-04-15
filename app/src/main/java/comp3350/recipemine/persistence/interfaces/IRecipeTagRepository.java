package comp3350.recipemine.persistence.interfaces;

import java.util.List;

/**
 * Interface for managing recipe-tag relationships in the repository.
 */
public interface IRecipeTagRepository {
    /**
     * Retrieves a list of tag IDs associated with a specific recipe ID.
     * @param recipeId The unique identifier of the recipe for which to retrieve tag IDs.
     * @return An unmodifiable list of tag IDs associated with the specified recipe ID. If there are
     * no tags for the given recipe ID, returns an empty list.
     */
    List<Integer> getTagIdsByRecipeId(int recipeId);

    /**
     * Links a tag to a recipe by their respective IDs.
     * @param recipeId The unique identifier of the recipe to which the tag will be linked.
     * @param tagId The unique identifier of the tag to be linked to the specified recipe.
     * @return true if the tag was successfully linked to the recipe, or false if the tag could not
     * be linked.
     */
    boolean linkTagToRecipe(int recipeId, int tagId);

    /**
     * Unlinks a tag from a recipe by their respective IDs.
     * @param recipeId The unique identifier of the recipe from which the tag will be unlinked.
     * @param tagId The unique identifier of the tag to be unlinked from the specified recipe.
     * @return true if the tag was successfully unlinked from the recipe, or false if the tag could
     * not be unlinked.
     */
    boolean unlinkTagFromRecipe(int recipeId, int tagId);

    /**
     * Deletes all tags associated with a specific recipe ID.
     * @param recipeId The unique identifier of the recipe for which to delete all associated tags.
     * @return true if all tags were successfully deleted from the recipe, or false if the tags could
     * not be deleted.
     */
    boolean deleteAllTagsFromRecipe(int recipeId);
}
