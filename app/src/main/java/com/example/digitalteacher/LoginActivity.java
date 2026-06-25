package com.example.digitalteacher;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import android.widget.TextView;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilTeacherId;
    private TextInputLayout tilPassword;
    private TextInputEditText etTeacherId;
    private TextInputEditText etPassword;
    private MaterialButton btnLogin;
    private MaterialButton btnLanguageSwitch;
    private TextView tvForgotPassword;
    private TextView tvRegisterLink;
    private boolean isEnglish = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tilTeacherId = findViewById(R.id.til_teacher_id);
        tilPassword = findViewById(R.id.til_password);
        etTeacherId = findViewById(R.id.et_teacher_id);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);
        btnLanguageSwitch = findViewById(R.id.btn_language_switch);
        tvForgotPassword = findViewById(R.id.tv_forgot_password);
        tvRegisterLink = findViewById(R.id.tv_register_link);

        // Load language preference
        SharedPreferences prefs = getSharedPreferences("dt_prefs", MODE_PRIVATE);
        String savedLang = prefs.getString("language", "en");
        isEnglish = savedLang.equals("en");
        updateLanguageUI();

        // Login Action
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String teacherId = etTeacherId.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                tilTeacherId.setError(null);
                tilPassword.setError(null);

                if (TextUtils.isEmpty(teacherId)) {
                    tilTeacherId.setError(isEnglish ? "Please enter Teacher ID or Mobile Number" : "कृपया शिक्षक आयडी किंवा मोबाईल नंबर प्रविष्ट करा");
                    return;
                }

                if (TextUtils.isEmpty(password)) {
                    tilPassword.setError(isEnglish ? "Please enter your password" : "कृपया आपला पासवर्ड प्रविष्ट करा");
                    return;
                }

                // Successful login mock
                Toast.makeText(LoginActivity.this, isEnglish ? "Login Successful!" : "लॉगिन यशस्वी!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // Language Switch
        btnLanguageSwitch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isEnglish = !isEnglish;
                getSharedPreferences("dt_prefs", MODE_PRIVATE).edit()
                        .putString("language", isEnglish ? "en" : "mr").apply();
                updateLanguageUI();
            }
        });

        // Forgot Password
        tvForgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, 
                        isEnglish ? "Password reset link sent to your registered mobile/email." 
                                  : "तुमच्या नोंदणीकृत मोबाईल/ईमेलवर पासवर्ड रीसेट लिंक पाठवली आहे.", 
                        Toast.LENGTH_LONG).show();
            }
        });

        // Register Link Click
        tvRegisterLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }

    private void updateLanguageUI() {
        if (isEnglish) {
            btnLanguageSwitch.setText("Switch to मराठी");
            tilTeacherId.setHint("Teacher ID / Mobile Number");
            tilPassword.setHint("Password");
            btnLogin.setText("Login");
            tvForgotPassword.setText("Forgot Password?");
            tvRegisterLink.setText("Don\'t have an account? Create one");
        } else {
            btnLanguageSwitch.setText("Switch to English");
            tilTeacherId.setHint("शिक्षक आयडी / मोबाईल नंबर");
            tilPassword.setHint("पासवर्ड");
            btnLogin.setText("लॉगिन करा");
            tvForgotPassword.setText("पासवर्ड विसरलात?");
            tvRegisterLink.setText("खाते नाही? नवीन तयार करा");
        }
    }
}
