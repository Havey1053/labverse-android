package com.example.labverse.ui.search;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.labverse.R;
import com.example.labverse.data.model.Paper;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

public class PaperAdapter extends RecyclerView.Adapter<PaperAdapter.PaperViewHolder> {

    private List<Paper> papers = new ArrayList<>();
    private final Context context;

    public PaperAdapter(Context context) {
        this.context = context;
    }

    public void setPapers(List<Paper> newPapers) {
        this.papers.clear();
        this.papers.addAll(newPapers);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PaperViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_search_paper, parent, false);
        return new PaperViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PaperViewHolder holder, int position) {
        Paper paper = papers.get(position);
        holder.bind(paper);
    }

    @Override
    public int getItemCount() {
        return papers.size();
    }

    class PaperViewHolder extends RecyclerView.ViewHolder {

        TextView title, paperDetails;
        ChipGroup tagsChipGroup;
        Button addToLibraryButton;

        public PaperViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.paper_title);

            paperDetails = itemView.findViewById(R.id.paper_details);

            tagsChipGroup = itemView.findViewById(R.id.paper_tags_chip_group);
            addToLibraryButton = itemView.findViewById(R.id.btn_add_to_library);
        }

        void bind(Paper paper) {
            title.setText(paper.getTitle());

            String authorText = TextUtils.join(", ", paper.getAuthors());
            String journalText = String.format("%s, %d", paper.getJournal(), paper.getYear());

            paperDetails.setText(authorText + " \u2022 " + journalText);

            tagsChipGroup.removeAllViews();
            for (String tag : paper.getTags()) {
                Chip chip = new Chip(context);
                chip.setText(tag);
                chip.setClickable(false);
                chip.setCheckable(false);
                 chip.setChipBackgroundColorResource(R.color.light_blue_bg);
                 chip.setTextColor(ContextCompat.getColor(context, R.color.dark_blue_text));
                tagsChipGroup.addView(chip);
            }

            addToLibraryButton.setOnClickListener(v -> {
                Toast.makeText(context, "Added " + paper.getTitle(), Toast.LENGTH_SHORT).show();
            });
        }
    }
}