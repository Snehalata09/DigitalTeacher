package com.example.digitalteacher;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.ArrayList;
import java.util.List;

public class StudentsListActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private EditText etSearch;
    private RecyclerView rvStudents;
    private List<StudentProfile> studentList;
    private List<StudentProfile> filteredList;
    private StudentsAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_students_list);

        btnBack = findViewById(R.id.btn_back);
        etSearch = findViewById(R.id.et_search_student);
        rvStudents = findViewById(R.id.rv_students_directory);

        // Populate Mock Profiles
        studentList = new ArrayList<>();
        studentList.add(new StudentProfile("Amit Patel", 1, "Class: 10th - B", "9876543210"));
        studentList.add(new StudentProfile("Rahul Verma", 2, "Class: 10th - B", "9876543211"));
        studentList.add(new StudentProfile("Priya Sharma", 3, "Class: 10th - B", "9876543212"));
        studentList.add(new StudentProfile("Karan Johar", 4, "Class: 10th - B", "9876543213"));
        studentList.add(new StudentProfile("Sonia Gandhi", 5, "Class: 10th - B", "9876543214"));
        studentList.add(new StudentProfile("Deepika Padukone", 6, "Class: 10th - B", "9876543215"));
        studentList.add(new StudentProfile("Sachin Tendulkar", 7, "Class: 10th - B", "9876543216"));
        studentList.add(new StudentProfile("Virat Kohli", 8, "Class: 10th - B", "9876543217"));
        studentList.add(new StudentProfile("Sunita Williams", 9, "Class: 10th - B", "9876543218"));
        studentList.add(new StudentProfile("Rohan Deshmukh", 10, "Class: 10th - B", "9876543219"));

        filteredList = new ArrayList<>(studentList);

        // Setup RecyclerView
        rvStudents.setLayoutManager(new LinearLayoutManager(this));
        adapter = new StudentsAdapter(filteredList);
        rvStudents.setAdapter(adapter);

        // Back Action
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
    }

    private void filterList(String query) {
        filteredList.clear();
        if (query.isEmpty()) {
            filteredList.addAll(studentList);
        } else {
            for (StudentProfile sp : studentList) {
                if (sp.name.toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(sp);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    // Student Profile Model Class
    private static class StudentProfile {
        String name;
        int rollNo;
        String classInfo;
        String phone;

        StudentProfile(String name, int rollNo, String classInfo, String phone) {
            this.name = name;
            this.rollNo = rollNo;
            this.classInfo = classInfo;
            this.phone = phone;
        }
    }

    // RecyclerView Adapter Class
    private class StudentsAdapter extends RecyclerView.Adapter<StudentsAdapter.ViewHolder> {

        private final List<StudentProfile> list;

        StudentsAdapter(List<StudentProfile> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student_profile, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            final StudentProfile student = list.get(holder.getBindingAdapterPosition());
            holder.tvName.setText(student.name);
            holder.tvRollClass.setText("Roll No: " + student.rollNo + "  |  " + student.classInfo);

            holder.btnCall.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(Intent.ACTION_DIAL);
                    intent.setData(Uri.parse("tel:" + student.phone));
                    startActivity(intent);
                }
            });
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            ShapeableImageView ivPhoto;
            TextView tvName;
            TextView tvRollClass;
            ImageButton btnCall;

            ViewHolder(View itemView) {
                super(itemView);
                ivPhoto = itemView.findViewById(R.id.iv_student_photo);
                tvName = itemView.findViewById(R.id.tv_student_name);
                tvRollClass = itemView.findViewById(R.id.tv_student_roll);
                btnCall = itemView.findViewById(R.id.btn_contact);
            }
        }
    }
}
