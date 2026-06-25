package com.example.digitalteacher;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class HomeworkActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private RecyclerView rvHomework;
    private FloatingActionButton fabAdd;
    private List<HomeworkItem> homeworkList;
    private HomeworkAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homework);

        btnBack = findViewById(R.id.btn_back);
        rvHomework = findViewById(R.id.rv_homework);
        fabAdd = findViewById(R.id.fab_add_homework);

        // Populate Mock Data
        homeworkList = new ArrayList<>();
        homeworkList.add(new HomeworkItem("Mathematics", "Solve Exercise 3.2 on Page 45", "Chapter: Linear Equations. Submit notebooks.", "Due: 20 Jun", R.drawable.ic_open_book));
        homeworkList.add(new HomeworkItem("Science", "Write Physics Lab Experiment 3", "Topic: Refraction of Light. Diagram is compulsory.", "Due: 22 Jun", R.drawable.ic_grad_cap));
        homeworkList.add(new HomeworkItem("English", "Essay on Digitalization in India", "Write in 250 words. Focus on modern benefits.", "Due: 19 Jun", R.drawable.ic_education_cap));
        homeworkList.add(new HomeworkItem("History", "Map Work: Mark Mughal Empire cities", "Use political map of India. Pin on your notebook.", "Due: 25 Jun", R.drawable.ic_homework));

        // Setup RecyclerView
        rvHomework.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HomeworkAdapter(homeworkList);
        rvHomework.setAdapter(adapter);

        // Back Action
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Add Homework Dialog trigger
        fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddHomeworkDialog();
            }
        });
    }

    private void showAddHomeworkDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Assign New Homework");

        // Inflate custom dialog layout programmatically or use basic alert elements
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_homework, null);
        final EditText etSubject = dialogView.findViewById(R.id.et_dialog_subject);
        final EditText etTitle = dialogView.findViewById(R.id.et_dialog_title);
        final EditText etDesc = dialogView.findViewById(R.id.et_dialog_desc);
        final EditText etDueDate = dialogView.findViewById(R.id.et_dialog_due);

        builder.setView(dialogView);

        builder.setPositiveButton("Assign", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String subject = etSubject.getText().toString().trim();
                String title = etTitle.getText().toString().trim();
                String desc = etDesc.getText().toString().trim();
                String due = etDueDate.getText().toString().trim();

                if (TextUtils.isEmpty(subject) || TextUtils.isEmpty(title) || TextUtils.isEmpty(due)) {
                    Toast.makeText(HomeworkActivity.this, "Please fill in all mandatory fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Add to list and notify
                int iconRes = R.drawable.ic_homework;
                if (subject.toLowerCase().contains("math")) {
                    iconRes = R.drawable.ic_open_book;
                } else if (subject.toLowerCase().contains("sci")) {
                    iconRes = R.drawable.ic_grad_cap;
                } else if (subject.toLowerCase().contains("eng")) {
                    iconRes = R.drawable.ic_education_cap;
                }

                homeworkList.add(0, new HomeworkItem(subject, title, desc, "Due: " + due, iconRes));
                adapter.notifyItemInserted(0);
                rvHomework.scrollToPosition(0);
                Toast.makeText(HomeworkActivity.this, "Homework assigned successfully!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.create().show();
    }

    // Homework Item Model Class
    private static class HomeworkItem {
        String subject;
        String title;
        String description;
        String dueDate;
        int iconRes;

        HomeworkItem(String subject, String title, String description, String dueDate, int iconRes) {
            this.subject = subject;
            this.title = title;
            this.description = description;
            this.dueDate = dueDate;
            this.iconRes = iconRes;
        }
    }

    // RecyclerView Adapter Class
    private class HomeworkAdapter extends RecyclerView.Adapter<HomeworkAdapter.ViewHolder> {

        private final List<HomeworkItem> list;

        HomeworkAdapter(List<HomeworkItem> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_homework, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            HomeworkItem hw = list.get(holder.getBindingAdapterPosition());
            holder.tvSubject.setText(hw.subject);
            holder.tvTitle.setText(hw.title);
            holder.tvDesc.setText(hw.description);
            holder.tvDue.setText(hw.dueDate);
            holder.ivIcon.setImageResource(hw.iconRes);
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            ImageView ivIcon;
            TextView tvSubject;
            TextView tvTitle;
            TextView tvDesc;
            TextView tvDue;

            ViewHolder(View itemView) {
                super(itemView);
                ivIcon = itemView.findViewById(R.id.iv_subject_icon);
                tvSubject = itemView.findViewById(R.id.tv_homework_subject);
                tvTitle = itemView.findViewById(R.id.tv_homework_title);
                tvDesc = itemView.findViewById(R.id.tv_homework_description);
                tvDue = itemView.findViewById(R.id.tv_due_date);
            }
        }
    }
}
