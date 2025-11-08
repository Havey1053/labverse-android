package com.example.labverse.ui.offline;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.labverse.R;
import com.example.labverse.data.model.OfflineDocument;

import java.util.ArrayList;
import java.util.List;

public class OfflineUnavailableAdapter extends RecyclerView.Adapter<OfflineUnavailableAdapter.OfflineUnavailableViewHolder> {
    private final List<OfflineDocument> items = new ArrayList<>();

    @NonNull
    @Override
    public OfflineUnavailableViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.item_unavailable_offline, parent, false);
        return new OfflineUnavailableAdapter.OfflineUnavailableViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OfflineUnavailableViewHolder holder, int position) {
        var item = items.get(position);
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void submitList(List<OfflineDocument> documents) {
        items.clear();
        if (documents != null) {
            items.addAll(documents);
        }
        notifyDataSetChanged();
    }

    public static class OfflineUnavailableViewHolder extends RecyclerView.ViewHolder {
        private final TextView titleView;
        private final TextView descriptionView;

        public OfflineUnavailableViewHolder(@NonNull View itemView) {
            super(itemView);
            titleView = itemView.findViewById(R.id.item_title);
            descriptionView = itemView.findViewById(R.id.item_description);
        }

        public void bind(OfflineDocument document) {
            titleView.setText(document.getTitle());
            descriptionView.setText(document.getAuthor());
        }
    }
}
