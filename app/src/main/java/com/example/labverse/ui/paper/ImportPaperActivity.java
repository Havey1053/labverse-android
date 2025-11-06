package com.example.labverse.ui.paper;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.labverse.R;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ImportPaperActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_import_paper);

        setupToolbar();
        setupFragmentContainer();

        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new ImportPaperFragment())
                    .commit();
        }
    }

    private void setupToolbar() {
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar == null) {
            android.view.View topAppBar = findViewById(R.id.top_app_bar);
            if (topAppBar != null) {
                toolbar = topAppBar.findViewById(R.id.toolbar);
            }
        }

        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setDisplayShowTitleEnabled(false);
            }

            android.widget.TextView title = toolbar.findViewById(R.id.toolbar_title);
            if (title != null) {
                title.setText(R.string.import_paper);
            }
        }
    }

    private void setupFragmentContainer() {
        android.view.View fragmentContainer = findViewById(R.id.fragment_container);
        if (fragmentContainer != null) {
            ViewCompat.setOnApplyWindowInsetsListener(fragmentContainer, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(0, 0, 0, systemBars.bottom);
                return insets;
            });
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
