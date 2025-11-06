package com.example.labverse.ui.library;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.labverse.R;
import com.example.labverse.data.model.Paper;
import com.example.labverse.data.model.ReadingProgress;
import com.example.labverse.data.model.Assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class PaperAdapter extends RecyclerView.Adapter<PaperAdapter.PaperViewHolder> {

    private final List<PaperDisplayItem> items = new ArrayList<>();
    private final Consumer<Paper> onClick;

    public PaperAdapter(Consumer<Paper> onClick) {
        this.onClick = onClick;
    }

    public void submitList(List<PaperDisplayItem> list) {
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
        PaperDisplayItem displayItem = items.get(position);
        Paper paper = displayItem.getPaper();
        ReadingProgress progress = displayItem.getReadingProgress();
        Assignment assignment = displayItem.getAssignment();

        holder.title.setText(paper.getTitle());
        String authors = String.join(", ", paper.getAuthors());
        holder.subtitle.setText(authors + " • " + paper.getJournal());

        // Status badge based on reading progress
        if (progress != null) {
            int progressPercentage = progress.getProgressPercentage();
            String status = progress.getStatus();
            
            if ("completed".equals(status) || progressPercentage >= 100) {
                holder.status.setText("Read");
                holder.status.setBackgroundResource(R.drawable.pill_success);
                holder.status.setTextColor(holder.itemView.getResources().getColor(R.color.semanticSuccess));
            } else if ("unread".equals(status) || progressPercentage == 0) {
                holder.status.setText("New");
                holder.status.setBackgroundResource(R.drawable.pill_info);
                holder.status.setTextColor(holder.itemView.getResources().getColor(R.color.semanticInfo));
            } else {
                holder.status.setText(progressPercentage + "%");
                holder.status.setBackgroundResource(R.drawable.pill_primary);
                holder.status.setTextColor(holder.itemView.getResources().getColor(R.color.colorPrimary));
            }
        } else {
            // Default to "New" if no progress data
            holder.status.setText("New");
            holder.status.setBackgroundResource(R.drawable.pill_info);
            holder.status.setTextColor(holder.itemView.getResources().getColor(R.color.semanticInfo));
        }

        // Priority chip from assignment
        if (assignment != null) {
            String priority = assignment.getPriority();
            holder.priority.setVisibility(View.VISIBLE);
            
            String displayPriority = priority.substring(0, 1).toUpperCase() + priority.substring(1);
            holder.priority.setText(displayPriority);
            
            switch (priority.toLowerCase()) {
                case "high":
                case "critical":
                    holder.priority.setBackgroundResource(R.drawable.pill_error);
                    holder.priority.setTextColor(holder.itemView.getResources().getColor(R.color.semanticError));
                    break;
                case "medium":
                    holder.priority.setBackgroundResource(R.drawable.pill_warning);
                    holder.priority.setTextColor(holder.itemView.getResources().getColor(R.color.semanticWarning));
                    break;
                case "low":
                default:
                    holder.priority.setBackgroundResource(R.drawable.pill_neutral);
                    holder.priority.setTextColor(holder.itemView.getResources().getColor(R.color.black_3));
                    break;
            }
        } else {
            // Hide priority chip if no assignment
            holder.priority.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> onClick.accept(paper));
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


