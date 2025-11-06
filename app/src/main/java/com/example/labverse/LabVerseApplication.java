package com.example.labverse;

import android.app.Application;
import android.util.Log;
import android.content.res.AssetManager;

import dagger.hilt.android.HiltAndroidApp;
import com.compdfkit.core.document.CPDFSdk;

@HiltAndroidApp
public class LabVerseApplication extends Application {
    private static final String TAG = "LabVerseApplication";
    private static final String LICENSE_PATH = "assets://license.xml";

    @Override
    public void onCreate() {
        super.onCreate();
        initializeComPDFKit();
    }

    private void initializeComPDFKit() {
        try {
            AssetManager am = getAssets();
            try {
                am.open("license.xml").close();
            } catch (Exception e) {
                Log.e(TAG, "ComPDF init: license asset MISSING or unreadable at assets/license.xml", e);
            }
        } catch (Exception e) {
            Log.e(TAG, "ComPDF init: pre-checks failed", e);
        }

        CPDFSdk.initWithPath(this, LICENSE_PATH, (verifyCode, verifyMsg) -> {
            if (verifyCode != CPDFSdk.VERIFY_SUCCESS) {
                Log.e(TAG, "ComPDFKit SDK initialization failed. code=" + verifyCode + ", msg=" + verifyMsg);
            }
        });
    }
}
