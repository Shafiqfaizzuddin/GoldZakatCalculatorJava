package com.example.zakatcalculatorjavav2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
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

        TextView tvGithubLink = findViewById(R.id.tvGithubLink);
        if (tvGithubLink != null) {
            tvGithubLink.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/Shafiqfaizzuddin/GoldZakatCalculatorJava"));
                    startActivity(intent);
                }
            });
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
