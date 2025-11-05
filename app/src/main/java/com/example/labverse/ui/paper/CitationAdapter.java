package com.example.labverse.ui.paper;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.example.labverse.data.model.Citation;
import com.example.labverse.databinding.ItemCitationBinding;

public class CitationAdapter extends ListAdapter<Citation, CitationAdapter.CitationViewHolder> {

    protected CitationAdapter() {
        super(DIFF_CALLBACK);
    }

    @NonNull
    @Override
    public CitationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCitationBinding binding = ItemCitationBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new CitationViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CitationViewHolder holder, int position) {
        Citation citation = getItem(position);
        holder.bind(citation);
    }

    static class CitationViewHolder extends RecyclerView.ViewHolder {
        private final ItemCitationBinding binding;
        private String currentCitationText = "";

        public CitationViewHolder(@NonNull ItemCitationBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Citation citation) {
            updateCitationPreview(citation, binding.toggleGroup.getCheckedButtonId());

            binding.toggleGroup.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
                if (isChecked) {
                    updateCitationPreview(citation, checkedId);
                }
            });

            binding.copyButton.setOnClickListener(v -> {
                ClipboardManager clipboard = (ClipboardManager) v.getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("citation", currentCitationText);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(v.getContext(), "Copied to clipboard", Toast.LENGTH_SHORT).show();
            });
        }

        private void updateCitationPreview(Citation p, int checkedId) {
            TextView preview = binding.citationPreview;
            if (checkedId == binding.mlaButton.getId()) {
                currentCitationText = generateMLA(p);
                preview.setTypeface(Typeface.DEFAULT);
                preview.setText(currentCitationText);
            } else if (checkedId == binding.bibtexButton.getId()) {
                currentCitationText = generateBibTeX(p);
                preview.setTypeface(Typeface.MONOSPACE);
                preview.setText(currentCitationText);
            } else { // APA by default
                currentCitationText = generateAPA(p);
                preview.setTypeface(Typeface.DEFAULT);
                preview.setText(currentCitationText);
            }
        }
        
        private String generateAPA(Citation p) {
            return String.format("%s, et al. (%d). %s. %s, %s. https://doi.org/%s",
                    p.getAuthors().get(0).split(",")[0], p.getYear(), p.getTitle(), p.getJournal(), p.getVolume(), p.getDoi());
        }

        private String generateMLA(Citation p) {
            return String.format("%s, et al. \"%s.\" %s, vol. %s, %d.",
                    p.getAuthors().get(0), p.getTitle(), p.getJournal(), p.getVolume(), p.getYear());
        }

        private String generateBibTeX(Citation p) {
            return String.format("@article{ref%d,\n  title={%s},\n  author={%s and others},\n  journal={%s},\n  volume={%s},\n  year={%d}\n}",
                    getAdapterPosition(), p.getTitle(), p.getAuthors().get(0), p.getJournal(), p.getVolume(), p.getYear());
        }
    }

    private static final DiffUtil.ItemCallback<Citation> DIFF_CALLBACK = new DiffUtil.ItemCallback<Citation>() {
        @Override
        public boolean areItemsTheSame(@NonNull Citation oldItem, @NonNull Citation newItem) {
            return oldItem.getDoi().equals(newItem.getDoi());
        }

        @Override
        public boolean areContentsTheSame(@NonNull Citation oldItem, @NonNull Citation newItem) {
            return oldItem.getTitle().equals(newItem.getTitle());
        }
    };
}
