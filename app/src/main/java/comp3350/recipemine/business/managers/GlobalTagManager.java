package comp3350.recipemine.business.managers;

import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.exceptions.InvalidTagException;
import comp3350.recipemine.exceptions.TagStorageException;
import comp3350.recipemine.business.constants.BusinessExceptionStrings;
import comp3350.recipemine.business.validators.TagValidator;
import comp3350.recipemine.persistence.interfaces.ITagRepository;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Manages operations and interactions related to (global) tags.
 */
public class GlobalTagManager {
    private final ITagRepository tagRepository;

    public GlobalTagManager(ITagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    /**
     * Retrieves all tags from the repository.
     * @return A list of all tags.
     */
    public List<Tag> getAllTags() {
        List<Tag> allTags = tagRepository.getAllTags();

        List<Tag> allTagsCopy = new ArrayList<>();
        for (Tag tag : allTags) {
            allTagsCopy.add(new Tag(tag));
        }

        return Collections.unmodifiableList(allTagsCopy);
    }

    /**
     * Adds a new tag to the repository.
     * @param tag The tag to be added.
     * @throws IllegalArgumentException If the tag is null.
     * @throws InvalidTagException If the tag fails validation checks.
     * @throws TagStorageException If there is an issue storing the tag in the repository.
     */
    public void addTag(Tag tag) throws InvalidTagException, TagStorageException {
        TagValidator.validateTag(tag);

        boolean addSuccess = tagRepository.addTag(tag);
        if (!addSuccess) {
            throw new TagStorageException(BusinessExceptionStrings.TAG_ADD_FAILED);
        }
    }
}
