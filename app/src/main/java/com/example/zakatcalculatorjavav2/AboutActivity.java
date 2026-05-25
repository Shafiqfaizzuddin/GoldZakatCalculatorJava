package com.example.zakatcalculatorjavav2;

import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Enable Back button in Action Bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("About Developer");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Example: Making links clickable if you have a TextView with links in your about layout
        // TextView tvRepoLink = findViewById(R.id.tvRepoLink);
        // if (tvRepoLink != null) {
        //     tvRepoLink.setMovementMethod(LinkMovementMethod.getInstance());
        // }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
