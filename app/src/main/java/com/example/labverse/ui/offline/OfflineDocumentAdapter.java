package com.example.labverse.ui.offline;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.labverse.R;
import com.example.labverse.data.model.OfflineDocument;
import com.example.labverse.domain.entities.CollectionEntity;
import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;
import java.util.List;

public class OfflineDocumentAdapter extends RecyclerView.Adapter<OfflineDocumentAdapter.DocumentViewHolder> {

    private final List<CollectionEntity> items = new ArrayList<>();

    @NonNull
    @Override
    public DocumentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.item_offline_document, parent, false);
        return new DocumentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DocumentViewHolder holder, int position) {
        var document = items.get(position);
        holder.bind(document);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void submitList(List<CollectionEntity> documents) {
        items.clear();
        if (documents != null) {
            items.addAll(documents);
        }
        notifyDataSetChanged();
    }

    public static class DocumentViewHolder extends RecyclerView.ViewHolder {

        private final TextView titleView;
        private final TextView descriptionView;

        DocumentViewHolder(@NonNull View itemView) {
            super(itemView);
            titleView = itemView.findViewById(R.id.item_title);
            descriptionView = itemView.findViewById(R.id.item_description);
        }

        void bind(CollectionEntity document) {
            var currentUser = FirebaseAuth.getInstance().getCurrentUser();
            assert currentUser != null;
            titleView.setText(document.getName());
            descriptionView.setText(currentUser.getDisplayName());
        }
    }
}
