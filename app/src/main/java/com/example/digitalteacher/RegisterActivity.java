package com.example.digitalteacher;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class RegisterActivity extends AppCompatActivity {

    private TextInputLayout tilName;
    private TextInputLayout tilMobile;
    private TextInputLayout tilPassword;
    private TextInputLayout tilConfirmPassword;
    private TextInputEditText etName;
    private TextInputEditText etMobile;
    private TextInputEditText etPassword;
    private TextInputEditText etConfirmPassword;
    private MaterialButton btnRegister;
    private TextView tvLoginLink;
    private TextView tvRegisterTitle;
    private TextView tvRegisterSubtitle;
    private boolean isEnglish = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        tilName = findViewById(R.id.til_reg_name);
        tilMobile = findViewById(R.id.til_reg_mobile);
        tilPassword = findViewById(R.id.til_reg_password);
        tilConfirmPassword = findViewById(R.id.til_reg_confirm_password);

        etName = findViewById(R.id.et_reg_name);
        etMobile = findViewById(R.id.et_reg_mobile);
        etPassword = findViewById(R.id.et_reg_password);
        etConfirmPassword = findViewById(R.id.et_reg_confirm_password);

        btnRegister = findViewById(R.id.btn_register);
        tvLoginLink = findViewById(R.id.tv_login_link);
        tvRegisterTitle = findViewById(R.id.tv_register_title);
        tvRegisterSubtitle = findViewById(R.id.tv_register_subtitle);

        // Load language preference
        SharedPreferences prefs = getSharedPreferences("dt_prefs", MODE_PRIVATE);
        String savedLang = prefs.getString("language", "en");
        isEnglish = savedLang.equals("en");
        updateLanguageUI();

        // Register action click
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String mobile = etMobile.getText().toString().trim();
                String password = etPassword.getText().toString().trim();
                String confirmPassword = etConfirmPassword.getText().toString().trim();

                tilName.setError(null);
                tilMobile.setError(null);
                tilPassword.setError(null);
                tilConfirmPassword.setError(null);

                if (TextUtils.isEmpty(name)) {
                    tilName.setError(isEnglish ? "Please enter your full name" : "कृपया आपले पूर्ण नाव प्रविष्ट करा");
                    return;
                }

                if (TextUtils.isEmpty(mobile)) {
                    tilMobile.setError(isEnglish ? "Please enter your mobile number" : "कृपया आपला मोबाईल नंबर प्रविष्ट करा");
                    return;
                }

                if (TextUtils.isEmpty(password)) {
                    tilPassword.setError(isEnglish ? "Please enter a password" : "कृपया पासवर्ड प्रविष्ट करा");
                    return;
                }

                if (TextUtils.isEmpty(confirmPassword)) {
                    tilConfirmPassword.setError(isEnglish ? "Please confirm your password" : "कृपया पासवर्डची पुष्टी करा");
                    return;
                }

                if (!password.equals(confirmPassword)) {
                    tilConfirmPassword.setError(isEnglish ? "Passwords do not match" : "पासवर्ड जुळत नाहीत");
                    return;
                }

                // Show success prompt and redirect
                Toast.makeText(RegisterActivity.this, 
                        isEnglish ? "Registration Successful! Please login." 
                                  : "नोंदणी यशस्वी झाली! कृपया लॉगिन करा.", 
                        Toast.LENGTH_LONG).show();

                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // Redirect to Login
        tvLoginLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void updateLanguageUI() {
        if (isEnglish) {
            tvRegisterTitle.setText(R.string.register_title);
            tvRegisterSubtitle.setText("Join the smart teaching platform today");
            tilName.setHint(R.string.full_name);
            tilMobile.setHint(R.string.mobile_number);
            tilPassword.setHint(R.string.password);
            tilConfirmPassword.setHint(R.string.confirm_password);
            btnRegister.setText(R.string.register);
            tvLoginLink.setText("Already have an account? Login");
        } else {
            tvRegisterTitle.setText(R.string.register_title);
            tvRegisterSubtitle.setText("आजच स्मार्ट टीचिंग प्लॅटफॉर्मवर सामील व्हा");
            tilName.setHint(R.string.full_name);
            tilMobile.setHint(R.string.mobile_number);
            tilPassword.setHint(R.string.password);
            tilConfirmPassword.setHint(R.string.confirm_password);
            btnRegister.setText(R.string.register);
            tvLoginLink.setText("आधीच खाते आहे? लॉगिन करा");
        }
    }
}
