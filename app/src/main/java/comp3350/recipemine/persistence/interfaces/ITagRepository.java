package comp3350.recipemine.persistence.interfaces;

import comp3350.recipemine.objects.Tag;
import java.util.List;

/**
 * Interface for managing tags in the repository.
 */
public interface ITagRepository {
    /**
     * Retrieves a list of all tags in the repository.
     * @return An unmodifiable list of all Tag objects in the repository. If there are no tags,
     * returns an empty list.
     */
    List<Tag> getAllTags();

    /**
     * Adds a new tag to the repository.
     * @param newTag The Tag object to be added to the repository; must not be null.
     * @return true if the tag was successfully added to the repository; false if the addition failed.
     * @throws IllegalArgumentException If newTag is null.
     */
    boolean addTag(Tag newTag);
}
