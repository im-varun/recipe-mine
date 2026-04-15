package comp3350.recipemine.business.managers;

import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.objects.SelectableTag;
import comp3350.recipemine.exceptions.InvalidIdException;
import comp3350.recipemine.exceptions.RecipeTagStorageException;
import comp3350.recipemine.business.constants.BusinessExceptionStrings;
import comp3350.recipemine.business.validators.IdValidator;
import comp3350.recipemine.persistence.interfaces.ITagRepository;
import comp3350.recipemine.persistence.interfaces.IRecipeTagRepository;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Manages the association between recipes and tags.
 */
public class RecipeTagManager {
    private final ITagRepository tagRepository;
    private final IRecipeTagRepository recipeTagRepository;

    public RecipeTagManager(ITagRepository tagRepository, IRecipeTagRepository recipeTagRepository) {
        this.tagRepository = tagRepository;
        this.recipeTagRepository = recipeTagRepository;
    }

    /**
     * Retrieves all tags and indicates which ones are currently assigned to the specified recipe.
     * @param recipeId The ID of the recipe for which to retrieve tag associations.
     * @return An unmodifiable list of SelectableTag objects representing all tags and their assigned
     * status for the recipe.
     * @throws InvalidIdException If the provided recipe ID is invalid (e.g., negative).
     */
    public List<SelectableTag> getSelectableTagsByRecipeId(int recipeId) throws InvalidIdException {
        IdValidator.validateId(recipeId);

        List<Tag> allTags = tagRepository.getAllTags();
        List<Integer> recipeTagIds = recipeTagRepository.getTagIdsByRecipeId(recipeId);

        List<SelectableTag> selectableTags = new ArrayList<>();
        for (Tag tag : allTags) {
            boolean isAssigned = recipeTagIds.contains(tag.getId());
            selectableTags.add(new SelectableTag(new Tag(tag), isAssigned));
        }

        return Collections.unmodifiableList(selectableTags);
    }

    /**
     * Toggles the association of a tag with a recipe based on the desired assigned status.
     * @param recipeId The ID of the recipe for which to toggle the tag association.
     * @param tagId The ID of the tag to be toggled.
     * @param shouldBeAssigned Indicates whether the tag should be assigned to the recipe (true) or
     *                         unassigned (false).
     * @throws InvalidIdException If either the provided recipe ID or tag ID is invalid (e.g., negative).
     * @throws RecipeTagStorageException If there is an error while updating the tag association.
     */
    public void toggleTagForRecipe(int recipeId, int tagId, boolean shouldBeAssigned) throws InvalidIdException, RecipeTagStorageException {
        IdValidator.validateId(recipeId);
        IdValidator.validateId(tagId);

        List<Integer> recipeTagIds = recipeTagRepository.getTagIdsByRecipeId(recipeId);
        boolean isCurrentlyAssigned = recipeTagIds.contains(tagId);

        boolean toggleSuccess = true;
        if (shouldBeAssigned && !isCurrentlyAssigned) {
            toggleSuccess = recipeTagRepository.linkTagToRecipe(recipeId, tagId);
        } else if (!shouldBeAssigned && isCurrentlyAssigned) {
            toggleSuccess = recipeTagRepository.unlinkTagFromRecipe(recipeId, tagId);
        }

        if (!toggleSuccess) {
            throw new RecipeTagStorageException(BusinessExceptionStrings.RECIPE_TAG_TOGGLE_FAILED);
        }
    }
}
