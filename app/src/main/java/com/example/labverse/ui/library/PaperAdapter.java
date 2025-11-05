package com.example.labverse.ui.library;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.labverse.R;
import com.example.labverse.data.model.Paper;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class PaperAdapter extends RecyclerView.Adapter<PaperAdapter.PaperViewHolder> {

    private final List<Paper> items = new ArrayList<>();
    private final Consumer<Paper> onClick;

    public PaperAdapter(Consumer<Paper> onClick) {
        this.onClick = onClick;
    }

    public void submitList(List<Paper> list) {
        items.clear();
        if (list != null) items.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PaperViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_paper, parent, false);
        return new PaperViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PaperViewHolder holder, int position) {
        Paper item = items.get(position);
        holder.title.setText(item.getTitle());
        String authors = String.join(", ", item.getAuthors());
        holder.subtitle.setText(authors + " • " + item.getJournal());

        // Status badge based on readingStatus percent
        if (item.getReadingStatus() >= 100) {
            holder.status.setText("Read");
            holder.status.setBackgroundResource(R.drawable.pill_success);
            holder.status.setTextColor(holder.itemView.getResources().getColor(R.color.semanticSuccess));
        } else if (item.getReadingStatus() == 0) {
            holder.status.setText("New");
            holder.status.setBackgroundResource(R.drawable.pill_info);
            holder.status.setTextColor(holder.itemView.getResources().getColor(R.color.semanticInfo));
        } else {
            holder.status.setText(item.getReadingStatus() + "%");
            holder.status.setBackgroundResource(R.drawable.pill_primary);
            holder.status.setTextColor(holder.itemView.getResources().getColor(R.color.colorPrimary));
        }

        // Priority chip
        holder.priority.setText(item.getPriority());
        switch (item.getPriority()) {
            case "High":
                holder.priority.setBackgroundResource(R.drawable.pill_error);
                holder.priority.setTextColor(holder.itemView.getResources().getColor(R.color.semanticError));
                break;
            case "Med":
                holder.priority.setBackgroundResource(R.drawable.pill_warning);
                holder.priority.setTextColor(holder.itemView.getResources().getColor(R.color.semanticWarning));
                break;
            default:
                holder.priority.setBackgroundResource(R.drawable.pill_neutral);
                holder.priority.setTextColor(holder.itemView.getResources().getColor(R.color.black_3));
                break;
        }

        holder.itemView.setOnClickListener(v -> onClick.accept(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class PaperViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView subtitle;
        TextView status;
        TextView priority;

        PaperViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tv_title);
            subtitle = itemView.findViewById(R.id.tv_subtitle);
            status = itemView.findViewById(R.id.tv_status_badge);
            priority = itemView.findViewById(R.id.tv_priority_chip);
        }
    }
}


