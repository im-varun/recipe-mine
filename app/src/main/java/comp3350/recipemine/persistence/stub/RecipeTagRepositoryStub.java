package comp3350.recipemine.persistence.stub;

import comp3350.recipemine.persistence.interfaces.IRecipeTagRepository;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * A stub database implementation of the IRecipeTagRepository interface.
 */
public class RecipeTagRepositoryStub implements IRecipeTagRepository {
    private final Map<Integer, Set<Integer>> recipeIdToTagIds;

    public RecipeTagRepositoryStub() {
        this.recipeIdToTagIds = new HashMap<>();
    }

    @Override
    public List<Integer> getTagIdsByRecipeId(int recipeId) {
        Set<Integer> tagIds = recipeIdToTagIds.getOrDefault(recipeId, Collections.emptySet());
        return Collections.unmodifiableList(new ArrayList<>(tagIds));
    }

    @Override
    public boolean linkTagToRecipe(int recipeId, int tagId) {
        Set<Integer> tagIds = recipeIdToTagIds.computeIfAbsent(recipeId, k -> new HashSet<>());
        return tagIds.add(tagId);
    }

    @Override
    public boolean unlinkTagFromRecipe(int recipeId, int tagId) {
        Set<Integer> tagIds = recipeIdToTagIds.get(recipeId);
        return tagIds != null && tagIds.remove(tagId);
    }

    @Override
    public boolean deleteAllTagsFromRecipe(int recipeId) {
        return recipeIdToTagIds.remove(recipeId) != null;
    }
}
