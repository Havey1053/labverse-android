package com.example.labverse.ui.offline;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.labverse.R;
import com.example.labverse.data.model.OfflineSyncItem;

import java.util.ArrayList;
import java.util.List;

public class OfflineSyncAdapter extends RecyclerView.Adapter<OfflineSyncAdapter.SyncViewHolder> {

    private final List<OfflineSyncItem> items = new ArrayList<>();

    @NonNull
    @Override
    public SyncViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.item_pending_sync, parent, false);
        return new SyncViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SyncViewHolder holder, int position) {
        var item = items.get(position);
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void submitList(List<OfflineSyncItem> syncItems) {
        items.clear();
        if (syncItems != null) {
            items.addAll(syncItems);
        }
        notifyDataSetChanged();
    }

    public static class SyncViewHolder extends RecyclerView.ViewHolder {
        private final TextView pendingTitle;

        public SyncViewHolder(@NonNull View view) {
            super(view);
            pendingTitle = view.findViewById(R.id.pending_title);
        }

        public void bind(OfflineSyncItem item) {
            pendingTitle.setText(item.getTitle());
        }
    }
}
