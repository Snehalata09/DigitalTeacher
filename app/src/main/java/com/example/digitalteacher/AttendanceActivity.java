package com.example.digitalteacher;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class AttendanceActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private EditText etSearch;
    private RecyclerView rvStudents;
    private FloatingActionButton fabSave;
    private List<Student> studentList;
    private List<Student> filteredList;
    private AttendanceAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        btnBack = findViewById(R.id.btn_back);
        etSearch = findViewById(R.id.et_search_student);
        rvStudents = findViewById(R.id.rv_students_attendance);
        fabSave = findViewById(R.id.fab_save_attendance);

        // Populate Mock Data
        studentList = new ArrayList<>();
        studentList.add(new Student("Amit Patel", 1, true));
        studentList.add(new Student("Rahul Verma", 2, true));
        studentList.add(new Student("Priya Sharma", 3, true));
        studentList.add(new Student("Karan Johar", 4, false));
        studentList.add(new Student("Sonia Gandhi", 5, true));
        studentList.add(new Student("Deepika Padukone", 6, true));
        studentList.add(new Student("Sachin Tendulkar", 7, true));
        studentList.add(new Student("Virat Kohli", 8, false));
        studentList.add(new Student("Sunita Williams", 9, true));
        studentList.add(new Student("Rohan Deshmukh", 10, true));

        filteredList = new ArrayList<>(studentList);

        // Setup RecyclerView
        rvStudents.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AttendanceAdapter(filteredList);
        rvStudents.setAdapter(adapter);

        // Back action
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Search Filter
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterList(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Save Action
        fabSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int presentCount = 0;
                for (Student s : studentList) {
                    if (s.isPresent) presentCount++;
                }
                String msg = "Attendance Saved: " + presentCount + " Present, " + (studentList.size() - presentCount) + " Absent";
                Toast.makeText(AttendanceActivity.this, msg, Toast.LENGTH_LONG).show();
                finish();
            }
        });
    }

    private void filterList(String query) {
        filteredList.clear();
        if (query.isEmpty()) {
            filteredList.addAll(studentList);
        } else {
            for (Student s : studentList) {
                if (s.name.toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(s);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    // Student Model Class
    private static class Student {
        String name;
        int rollNo;
        boolean isPresent;

        Student(String name, int rollNo, boolean isPresent) {
            this.name = name;
            this.rollNo = rollNo;
            this.isPresent = isPresent;
        }
    }

    // RecyclerView Adapter Class
    private class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.ViewHolder> {

        private final List<Student> list;

        AttendanceAdapter(List<Student> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student_attendance, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            final Student student = list.get(holder.getBindingAdapterPosition());
            holder.tvName.setText(student.name);
            holder.tvRoll.setText("Roll No: " + student.rollNo);

            // Set Initials
            String[] parts = student.name.split(" ");
            String initials = parts.length > 1 ? "" + parts[0].charAt(0) + parts[1].charAt(0) : "" + student.name.charAt(0);
            holder.tvInitials.setText(initials.toUpperCase());

            updateStatusUI(holder, student.isPresent);

            holder.btnToggle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    student.isPresent = !student.isPresent;
                    updateStatusUI(holder, student.isPresent);
                }
            });
        }

        private void updateStatusUI(ViewHolder holder, boolean isPresent) {
            if (isPresent) {
                holder.tvStatusText.setText("Present");
                holder.tvStatusText.setTextColor(ContextCompat.getColor(AttendanceActivity.this, R.color.status_present));
                holder.btnToggle.setCardBackgroundColor(ContextCompat.getColor(AttendanceActivity.this, R.color.status_present_bg));
            } else {
                holder.tvStatusText.setText("Absent");
                holder.tvStatusText.setTextColor(ContextCompat.getColor(AttendanceActivity.this, R.color.status_absent));
                holder.btnToggle.setCardBackgroundColor(ContextCompat.getColor(AttendanceActivity.this, R.color.status_absent_bg));
            }
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvInitials;
            TextView tvName;
            TextView tvRoll;
            TextView tvStatusText;
            MaterialCardView btnToggle;

            ViewHolder(View itemView) {
                super(itemView);
                tvInitials = itemView.findViewById(R.id.tv_avatar_initials);
                tvName = itemView.findViewById(R.id.tv_student_name);
                tvRoll = itemView.findViewById(R.id.tv_student_roll);
                tvStatusText = itemView.findViewById(R.id.tv_status_text);
                btnToggle = itemView.findViewById(R.id.btn_status_toggle);
            }
        }
    }
}
