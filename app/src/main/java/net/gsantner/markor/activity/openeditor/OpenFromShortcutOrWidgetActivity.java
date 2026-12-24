package net.gsantner.markor.activity.openeditor;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import net.gsantner.markor.activity.DocumentActivity;
import net.gsantner.markor.model.Document;

import java.io.File;

/**
 * This Activity exists solely to launch activities with the correct intent
 * it is necessary as widget and shortcut intents do not respect MultipleTask etc
 */
public class OpenFromShortcutOrWidgetActivity extends AppCompatActivity {

    @Override
    protected void onCreate(final Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        finish();

        // Widget list items pass the file as a plain String path, since some launchers
        // (e.g. HyperOS) drop Serializable extras when merging fill-in intents
        final Intent intent = getIntent();
        final String path = intent.getStringExtra(Document.EXTRA_FILE_PATH);
        if (path != null && !intent.hasExtra(Document.EXTRA_FILE)) {
            intent.putExtra(Document.EXTRA_FILE, new File(path));
        }
        DocumentActivity.launch(this, intent);
    }
}