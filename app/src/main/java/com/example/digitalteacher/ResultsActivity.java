package com.example.digitalteacher;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ResultsActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private EditText etSearch;
    private RecyclerView rvResults;
    private List<StudentResult> resultList;
    private List<StudentResult> filteredList;
    private ResultsAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        btnBack = findViewById(R.id.btn_back);
        etSearch = findViewById(R.id.et_search_student);
        rvResults = findViewById(R.id.rv_students_results);

        // Populate Mock Results
        resultList = new ArrayList<>();
        resultList.add(new StudentResult("Amit Patel", 1, 92, "Grade: A+"));
        resultList.add(new StudentResult("Rahul Verma", 2, 98, "Grade: O"));
        resultList.add(new StudentResult("Priya Sharma", 3, 96, "Grade: O"));
        resultList.add(new StudentResult("Karan Johar", 4, 45, "Grade: C"));
        resultList.add(new StudentResult("Sonia Gandhi", 5, 88, "Grade: A"));
        resultList.add(new StudentResult("Deepika Padukone", 6, 91, "Grade: A+"));
        resultList.add(new StudentResult("Sachin Tendulkar", 7, 99, "Grade: O"));
        resultList.add(new StudentResult("Virat Kohli", 8, 74, "Grade: B+"));
        resultList.add(new StudentResult("Sunita Williams", 9, 85, "Grade: A"));
        resultList.add(new StudentResult("Rohan Deshmukh", 10, 79, "Grade: B"));

        filteredList = new ArrayList<>(resultList);

        // Setup RecyclerView
        rvResults.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ResultsAdapter(filteredList);
        rvResults.setAdapter(adapter);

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
            filteredList.addAll(resultList);
        } else {
            for (StudentResult r : resultList) {
                if (r.name.toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(r);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    // Result Model Class
    private static class StudentResult {
        String name;
        int rollNo;
        int marks;
        String grade;

        StudentResult(String name, int rollNo, int marks, String grade) {
            this.name = name;
            this.rollNo = rollNo;
            this.marks = marks;
            this.grade = grade;
        }
    }

    // RecyclerView Adapter Class
    private class ResultsAdapter extends RecyclerView.Adapter<ResultsAdapter.ViewHolder> {

        private final List<StudentResult> list;

        ResultsAdapter(List<StudentResult> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student_result, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            StudentResult res = list.get(holder.getBindingAdapterPosition());
            holder.tvName.setText(res.name);
            holder.tvRoll.setText("Roll No: " + res.rollNo);
            holder.tvMarks.setText(res.marks + "/100");
            holder.tvGrade.setText(res.grade);
            holder.progressBar.setProgress(res.marks);
            holder.tvPercent.setText(res.marks + "%");
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvName;
            TextView tvRoll;
            TextView tvMarks;
            TextView tvGrade;
            TextView tvPercent;
            ProgressBar progressBar;

            ViewHolder(View itemView) {
                super(itemView);
                tvName = itemView.findViewById(R.id.tv_result_student_name);
                tvRoll = itemView.findViewById(R.id.tv_result_student_roll);
                tvMarks = itemView.findViewById(R.id.tv_result_marks);
                tvGrade = itemView.findViewById(R.id.tv_result_grade);
                tvPercent = itemView.findViewById(R.id.tv_result_percent);
                progressBar = itemView.findViewById(R.id.progress_score);
            }
        }
    }
}
