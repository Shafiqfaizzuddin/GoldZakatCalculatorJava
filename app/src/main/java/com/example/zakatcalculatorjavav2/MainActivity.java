package com.example.zakatcalculatorjavav2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etWeight, etGoldValue;
    private RadioGroup rgGoldType;
    private RadioButton rbKeep, rbWear;
    private TextView tvTotalValue, tvPayableValue, tvTotalZakat;
    private Toolbar toolbar;

    // Fallback URL required for assignment share capabilities
    private final String GITHUB_URL = "https://github.com/Shafiqfaizzuddin/GoldZakatCalculatorJava";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setup Toolbar as Action Bar
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Initialize Views
        etWeight = findViewById(R.id.etWeight);
        etGoldValue = findViewById(R.id.etGoldValue);
        rgGoldType = findViewById(R.id.rgGoldType);
        rbKeep = findViewById(R.id.rbKeep);
        rbWear = findViewById(R.id.rbWear);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvPayableValue = findViewById(R.id.tvPayableValue);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);

        Button btnCalculate = findViewById(R.id.btnCalculate);
        Button btnClear = findViewById(R.id.btnClear);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateZakat();
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFields();
            }
        });
    }

    private void calculateZakat() {
        // Robust Form Validation (Good Design Practice Element)
        String weightStr = etWeight.getText().toString().trim();
        String valueStr = etGoldValue.getText().toString().trim();

        if (weightStr.isEmpty()) {
            etWeight.setError("Please enter the gold weight in grams.");
            return;
        }
        if (valueStr.isEmpty()) {
            etGoldValue.setError("Please enter the current gold price per gram.");
            return;
        }

        try {
            double weight = Double.parseDouble(weightStr);
            double valuePerGram = Double.parseDouble(valueStr);

            // Determine Uruf threshold value (X) based on selected category
            double urufThreshold = rbKeep.isChecked() ? 85.0 : 200.0;

            // Step 1: Compute total static gold value
            double totalGoldValue = weight * valuePerGram;

            // Step 2: Compute zakat payable metrics handling edge negative values gracefully
            double netWeightMinusUruf = weight - urufThreshold;
            double zakatPayableValue = 0.0;
            double totalZakat = 0.0;

            if (netWeightMinusUruf > 0) {
                zakatPayableValue = netWeightMinusUruf * valuePerGram;
                totalZakat = zakatPayableValue * 0.025; // 2.5% Zakat Rate
            } else {
                // If weight does not exceed the Uruf limit, no Zakat is due
                Toast.makeText(this, "Weight does not exceed Uruf limit. Zakat is RM 0.00", Toast.LENGTH_LONG).show();
            }

            // Step 3: Update Interactive User Interfaces elegantly
            tvTotalValue.setText(String.format(Locale.getDefault(), "Total Gold Value: RM %.2f", totalGoldValue));
            tvPayableValue.setText(String.format(Locale.getDefault(), "Zakat Payable Value: RM %.2f", zakatPayableValue));
            tvTotalZakat.setText(String.format(Locale.getDefault(), "Total Zakat: RM %.2f", totalZakat));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid numeric structural input. Check parameters.", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearFields() {
        etWeight.setText("");
        etGoldValue.setText("");
        rbKeep.setChecked(true);
        tvTotalValue.setText("Total Gold Value: RM 0.00");
        tvPayableValue.setText("Zakat Payable Value: RM 0.00");
        tvTotalZakat.setText("Total Zakat: RM 0.00");
        etWeight.clearFocus();
        etGoldValue.clearFocus();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        
        // Update the theme icon based on current mode
        MenuItem themeItem = menu.findItem(R.id.action_theme);
        int nightMode = AppCompatDelegate.getDefaultNightMode();
        
        if (nightMode == AppCompatDelegate.MODE_NIGHT_YES) {
            themeItem.setIcon(R.drawable.ic_light_mode);
            themeItem.setTitle("Switch to Light Mode");
        } else {
            themeItem.setIcon(R.drawable.ic_dark_mode);
            themeItem.setTitle("Switch to Dark Mode");
        }
        
        return true;
    }

    // Managing Global Toolbar Interactions
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_theme) {
            // Toggle Theme Logic
            int nightMode = AppCompatDelegate.getDefaultNightMode();
            if (nightMode == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            }
            return true;
        } else if (id == R.id.action_share) {
            // Intent instantiation for dynamic URL profile sharing
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            String shareMessage = "Check out my Mobile Gold Zakat Application here: " + GITHUB_URL;
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            startActivity(Intent.createChooser(shareIntent, "Share app link using:"));
            return true;
        } else if (id == R.id.action_about) {
            // Context swap redirection to the dedicated About Screen activity
            Intent aboutIntent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(aboutIntent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}