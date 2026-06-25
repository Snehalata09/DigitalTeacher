package com.example.digitalteacher;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class LanguageSelectionActivity extends AppCompatActivity {

    private MaterialCardView cardEnglish;
    private MaterialCardView cardMarathi;
    private RadioButton radioEnglish;
    private RadioButton radioMarathi;
    private MaterialButton btnContinue;
    private boolean isEnglishSelected = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language_selection);

        cardEnglish = findViewById(R.id.card_english);
        cardMarathi = findViewById(R.id.card_marathi);
        radioEnglish = findViewById(R.id.radio_english);
        radioMarathi = findViewById(R.id.radio_marathi);
        btnContinue = findViewById(R.id.btn_continue);

        // English Card Selected
        cardEnglish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectEnglish();
            }
        });

        // Marathi Card Selected
        cardMarathi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectMarathi();
            }
        });

        // Continue Button Click
        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Save selection in SharedPreferences
                SharedPreferences prefs = getSharedPreferences("dt_prefs", MODE_PRIVATE);
                prefs.edit().putString("language", isEnglishSelected ? "en" : "mr").apply();

                // Start Login Screen
                Intent intent = new Intent(LanguageSelectionActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void selectEnglish() {
        isEnglishSelected = true;
        radioEnglish.setChecked(true);
        radioMarathi.setChecked(false);

        // Update Card Styles
        cardEnglish.setStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.primary)));
        cardEnglish.setStrokeWidth(dpToPx(2));
        cardMarathi.setStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.divider)));
        cardMarathi.setStrokeWidth(dpToPx(1));
    }

    private void selectMarathi() {
        isEnglishSelected = false;
        radioEnglish.setChecked(false);
        radioMarathi.setChecked(true);

        // Update Card Styles
        cardMarathi.setStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.primary)));
        cardMarathi.setStrokeWidth(dpToPx(2));
        cardEnglish.setStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.divider)));
        cardEnglish.setStrokeWidth(dpToPx(1));
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round((float) dp * density);
    }
}
