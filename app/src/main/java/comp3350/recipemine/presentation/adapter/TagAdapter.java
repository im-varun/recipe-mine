package comp3350.recipemine.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.Chip;
import comp3350.recipemine.R;
import comp3350.recipemine.objects.Tag;
import java.util.List;
import java.util.ArrayList;

/**
 * Adapter for displaying a list of tags in a RecyclerView.
 * Each tag is displayed as a non-clickable, non-checkable Chip.
 */
public class TagAdapter extends RecyclerView.Adapter<TagAdapter.TagViewHolder> {
    private List<Tag> tags;

    public TagAdapter(List<Tag> tags) {
        setTags(tags);
    }

    @NonNull
    @Override
    public TagViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tag, parent, false);
        return new TagViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TagViewHolder holder, int position) {
        Tag tag = tags.get(position);
        holder.bind(tag);
    }

    @Override
    public int getItemCount() {
        return tags.size();
    }

    /**
     * Updates the list of tags and notifies the adapter to refresh the RecyclerView.
     * @param tags The new list of tags to display; if null, an empty list will be set.
     */
    public void setTags(List<Tag> tags) {
        if (tags != null) {
            this.tags = new ArrayList<>(tags);
        } else {
            this.tags = new ArrayList<>();
        }
        notifyDataSetChanged();
    }

    /**
     * ViewHolder class for displaying a single tag as a Chip in the RecyclerView.
     */
    public static class TagViewHolder extends RecyclerView.ViewHolder {
        private final Chip chipTag;

        public TagViewHolder(@NonNull View itemView) {
            super(itemView);
            chipTag = (Chip) itemView;

            chipTag.setClickable(false);
            chipTag.setCheckable(false);
        }

        /**
         * Binds a Tag object to the Chip view, setting the text to the tag's name.
         * @param tag The Tag object to bind to the view.
         */
        public void bind(Tag tag) {
            chipTag.setText(tag.getName());
        }
    }
}
