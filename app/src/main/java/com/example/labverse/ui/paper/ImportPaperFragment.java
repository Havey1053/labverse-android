package com.example.labverse.ui.paper;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.labverse.R;
import com.example.labverse.data.model.Paper;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ImportPaperFragment extends Fragment {

    private static final int REQ_PICK_PDF = 4010;

    private Uri pickedPdf;
    private String selectedCollection;
    private final List<String> tags = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_import_paper, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        View uploadArea = view.findViewById(R.id.upload_area);
        TextView tvUploadTitle = view.findViewById(R.id.tv_upload_title);
        TextView tvUploadHint = view.findViewById(R.id.tv_upload_hint);

        TextInputEditText etCollection = view.findViewById(R.id.et_collection);
        ChipGroup chipGroup = view.findViewById(R.id.chip_group_tags);
        TextInputEditText etTagInput = view.findViewById(R.id.et_tag_input);

        view.findViewById(R.id.btn_import).setOnClickListener(v -> onImport());
        view.findViewById(R.id.btn_cancel).setOnClickListener(v -> requireActivity().onBackPressed());

        selectedCollection = getString(R.string.my_library);
        etCollection.setText(selectedCollection);
        etCollection.setOnClickListener(v -> showCollectionDialog(etCollection));

        uploadArea.setOnClickListener(v -> openPdfPicker());

        etTagInput.setOnEditorActionListener((textView, actionId, keyEvent) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                addTagFromInput(etTagInput, chipGroup);
                return true;
            }
            return false;
        });
        etTagInput.setOnKeyListener((v, keyCode, event) -> {
            if (event.getAction() == KeyEvent.ACTION_DOWN &&
                    (keyCode == KeyEvent.KEYCODE_ENTER || keyCode == KeyEvent.KEYCODE_COMMA)) {
                addTagFromInput(etTagInput, chipGroup);
                return true;
            }
            return false;
        });
    }

    private void openPdfPicker() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("application/pdf");
        startActivityForResult(intent, REQ_PICK_PDF);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_PICK_PDF && resultCode == Activity.RESULT_OK && data != null) {
            pickedPdf = data.getData();
            TextView title = requireView().findViewById(R.id.tv_upload_title);
            TextView hint = requireView().findViewById(R.id.tv_upload_hint);
            if (pickedPdf != null) {
                title.setText(getString(R.string.upload_pdf));
                hint.setText(lastPathSegmentSafe(pickedPdf));
            }
        }
    }

    private String lastPathSegmentSafe(Uri uri) {
        String s = uri.getLastPathSegment();
        if (s == null) return uri.toString();
        int idx = s.lastIndexOf('/');
        return idx >= 0 ? s.substring(idx + 1) : s;
    }

    private void showCollectionDialog(TextInputEditText et) {
        final String[] items = new String[]{
                getString(R.string.my_library),
                "Favorites",
                "Read Later"
        };
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.select_collection)
                .setItems(items, (dialog, which) -> {
                    selectedCollection = items[which];
                    et.setText(selectedCollection);
                })
                .show();
    }

    private void addTagFromInput(TextInputEditText etTagInput, ChipGroup group) {
        String text = etTagInput.getText() != null ? etTagInput.getText().toString().trim() : "";
        if (TextUtils.isEmpty(text)) return;
        // split on commas if user pasted multiple
        List<String> parts = Arrays.asList(text.split(","));
        for (String raw : parts) {
            String tag = raw.trim();
            if (tag.isEmpty()) continue;
            if (tags.contains(tag.toLowerCase())) continue;
            tags.add(tag.toLowerCase());
            Chip chip = new Chip(requireContext());
            chip.setText(tag);
            chip.setCloseIconVisible(true);
            chip.setOnCloseIconClickListener(v -> {
                tags.remove(tag.toLowerCase());
                group.removeView(chip);
            });
            group.addView(chip);
        }
        etTagInput.setText("");
    }

    private void onImport() {
        // Build a temporary Paper; currently PaperDetail uses mock data.
        Paper temp = new Paper(
                "imported_" + System.currentTimeMillis(),
                "Imported Paper",
                new ArrayList<>(),
                selectedCollection,
                2024,
                0,
                0,
                "",
                "",
                "",
                pickedPdf != null ? pickedPdf.toString() : "",
                new ArrayList<>(tags)
        );

        // In future, pass via intent/serialization. For now just navigate.
        Intent i = new Intent(requireContext(), PaperDetailActivity.class);
        // i.putExtra("paper_uri", pickedPdf != null ? pickedPdf.toString() : null);
        startActivity(i);
        requireActivity().finish();
    }
}
