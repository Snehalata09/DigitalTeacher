package com.example.digitalteacher;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DashboardActivity extends AppCompatActivity {

    private MaterialCardView tileAttendance;
    private MaterialCardView tileResults;
    private MaterialCardView tileFees;
    private MaterialCardView tileHomework;
    private MaterialCardView tileStudents;
    private MaterialCardView tileToppers;
    private ImageButton btnNotifications;
    private ImageButton btnProfile;
    private TextView tvDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Find Dashboard tiles
        tileAttendance = findViewById(R.id.tile_attendance);
        tileResults = findViewById(R.id.tile_results);
        tileFees = findViewById(R.id.tile_fees);
        tileHomework = findViewById(R.id.tile_homework);
        tileStudents = findViewById(R.id.tile_students);
        tileToppers = findViewById(R.id.tile_toppers);
        btnNotifications = findViewById(R.id.btn_dashboard_notifications);
        btnProfile = findViewById(R.id.btn_dashboard_profile);
        tvDate = findViewById(R.id.tv_dashboard_date);

        // Dynamic Date display
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, MMMM dd, yyyy", Locale.getDefault());
        tvDate.setText(sdf.format(new Date()));

        // Grid Cards click listeners
        tileAttendance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, AttendanceActivity.class));
            }
        });

        tileResults.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, ResultsActivity.class));
            }
        });

        tileFees.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, FeesActivity.class));
            }
        });

        tileHomework.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, HomeworkActivity.class));
            }
        });

        tileStudents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, StudentsListActivity.class));
            }
        });

        tileToppers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, ToppersActivity.class));
            }
        });

        // Top Action click listeners
        btnNotifications.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, NotificationsActivity.class));
            }
        });

        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, ProfileActivity.class));
            }
        });
    }
}
