package comp3350.recipemine.objects;

/**
 * Represents a tag that can be selected or deselected in the UI. It is a wrapper around the Tag object,
 * adding a boolean field to indicate whether the tag is currently selected.
 */
public class SelectableTag {
    private final Tag tag;
    private boolean isSelected;

    public SelectableTag(Tag tag, boolean isSelected) {
        this.tag = tag;
        this.isSelected = isSelected;
    }

    public Tag getTag() {
        return tag;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
