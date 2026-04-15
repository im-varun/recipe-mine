package comp3350.recipemine.persistence.stub;

import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.devutils.NullInvariant;
import comp3350.recipemine.persistence.interfaces.ITagRepository;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;

/**
 * A stub database implementation of the ITagRepository interface.
 */
public class TagRepositoryStub implements ITagRepository {
    private final List<Tag> tags;
    private int nextId;

    public TagRepositoryStub(List<Tag> seedTags) {
        tags = new ArrayList<>();
        nextId = 1;

        if (seedTags != null) {
            for (Tag tag : seedTags) {
                tags.add(new Tag(nextId++, tag.getName()));
            }
        }
    }

    @Override
    public List<Tag> getAllTags() {
        List<Tag> allTags = new ArrayList<>();
        for (Tag tag : tags) {
            allTags.add(new Tag(tag));
        }

        return Collections.unmodifiableList(allTags);
    }

    @Override
    public boolean addTag(Tag newTag) {
        NullInvariant.checkNullInvariant(newTag, DeveloperExceptionStrings.TAG_NULL);

        Tag tagToAdd = new Tag(nextId++, newTag.getName());
        boolean addSuccess = tags.add(tagToAdd);
        if (!addSuccess) {
            nextId--;
            return false;
        }

        return true;
    }
}
