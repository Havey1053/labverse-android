package com.example.labverse.ui.paper;

import android.content.Intent;
import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.io.InputStream;
import java.io.OutputStream;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.compdfkit.tools.common.pdf.CPDFDocumentFragment;
import com.compdfkit.tools.common.pdf.config.CPDFConfiguration;
import com.example.labverse.R;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class PdfViewerActivity extends AppCompatActivity {

    private static final String TAG = "PdfViewerActivity";
    private static final int PICK_PDF_FILE_REQUEST_CODE = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf_viewer);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("PDF Viewer");
        }

        handleIntentOrPick();
        setupOnBackPressed();
    }

    private void handleIntentOrPick() {
        Intent intent = getIntent();
        Uri pdfUri = intent != null ? intent.getData() : null;
        if (pdfUri != null) {
            showDocumentFragment(pdfUri);
        } else {
            launchFilePicker();
        }
    }

    private void launchFilePicker() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("application/pdf");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        intent.addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        startActivityForResult(intent, PICK_PDF_FILE_REQUEST_CODE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_PDF_FILE_REQUEST_CODE && resultCode == RESULT_OK && data != null && data.getData() != null) {
            final Uri uri = data.getData();
            try {
                final int takeFlags = data.getFlags() & (Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                getContentResolver().takePersistableUriPermission(uri, takeFlags);
            } catch (Exception e) {
                Log.w(TAG, "takePersistableUriPermission failed", e);
            }
            showDocumentFragment(uri);
        } else if (requestCode == PICK_PDF_FILE_REQUEST_CODE) {
            finish();
        }
    }

    private void showDocumentFragment(Uri uri) {
        try {
            // Copy SAF Uri to a local cache path to avoid realPath resolution issues inside SDK
            String cachedPath = copyUriToCache(uri);
            Log.i(TAG, "Using cached path for fragment: " + cachedPath);

            CPDFConfiguration configuration = null; // Use SDK defaults or asset-based config if desired
            CPDFDocumentFragment fragment = CPDFDocumentFragment.newInstance(cachedPath, "", configuration);
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.document_fragment_container, fragment, "cpdf_doc_fragment")
                    .commitAllowingStateLoss();
        } catch (Exception e) {
            Log.e(TAG, "Failed to load document fragment", e);
            finish();
        }
    }

    private String copyUriToCache(Uri uri) {
        if (uri == null) return null;
        ContentResolver resolver = getContentResolver();
        String fileName = "picked_" + System.currentTimeMillis() + ".pdf";
        java.io.File outFile = new java.io.File(getCacheDir(), fileName);
        try (InputStream in = resolver.openInputStream(uri); OutputStream out = new java.io.FileOutputStream(outFile)) {
            if (in == null) return null;
            byte[] buf = new byte[8192];
            int len;
            while ((len = in.read(buf)) > 0) {
                out.write(buf, 0, len);
            }
            return outFile.getAbsolutePath();
        } catch (Exception e) {
            Log.e(TAG, "copyUriToCache failed", e);
            return null;
        }
    }

    private void setupOnBackPressed() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                setEnabled(false);
                finish();
            }
        });
    }
}
