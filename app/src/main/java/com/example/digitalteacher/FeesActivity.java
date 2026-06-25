package com.example.digitalteacher;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FeesActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private TextView tvTotal;
    private TextView tvPaid;
    private TextView tvPending;
    private RecyclerView rvFees;
    private List<StudentFee> feeList;
    private FeesAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fees);

        btnBack = findViewById(R.id.btn_back);
        tvTotal = findViewById(R.id.tv_total_fees);
        tvPaid = findViewById(R.id.tv_paid_fees);
        tvPending = findViewById(R.id.tv_pending_fees);
        rvFees = findViewById(R.id.rv_students_fees);

        // Populate Mock Data
        feeList = new ArrayList<>();
        feeList.add(new StudentFee("Amit Patel", 1, 15000, true));
        feeList.add(new StudentFee("Rahul Verma", 2, 15000, true));
        feeList.add(new StudentFee("Priya Sharma", 3, 15000, true));
        feeList.add(new StudentFee("Karan Johar", 4, 15000, false));
        feeList.add(new StudentFee("Sonia Gandhi", 5, 15000, true));
        feeList.add(new StudentFee("Deepika Padukone", 6, 15000, false));
        feeList.add(new StudentFee("Sachin Tendulkar", 7, 15000, true));
        feeList.add(new StudentFee("Virat Kohli", 8, 15000, false));
        feeList.add(new StudentFee("Sunita Williams", 9, 15000, true));
        feeList.add(new StudentFee("Rohan Deshmukh", 10, 15000, true));

        // Calculate Overview Stats
        calculateSummary();

        // Setup RecyclerView
        rvFees.setLayoutManager(new LinearLayoutManager(this));
        adapter = new FeesAdapter(feeList);
        rvFees.setAdapter(adapter);

        // Back Action
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void calculateSummary() {
        int total = 0;
        int paid = 0;
        int pending = 0;

        for (StudentFee f : feeList) {
            total += f.amount;
            if (f.isPaid) {
                paid += f.amount;
            } else {
                pending += f.amount;
            }
        }

        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
        formatter.setMaximumFractionDigits(0);

        tvTotal.setText(formatter.format(total));
        tvPaid.setText(formatter.format(paid));
        tvPending.setText(formatter.format(pending));
    }

    // Fee Model Class
    private static class StudentFee {
        String name;
        int rollNo;
        int amount;
        boolean isPaid;

        StudentFee(String name, int rollNo, int amount, boolean isPaid) {
            this.name = name;
            this.rollNo = rollNo;
            this.amount = amount;
            this.isPaid = isPaid;
        }
    }

    // RecyclerView Adapter Class
    private class FeesAdapter extends RecyclerView.Adapter<FeesAdapter.ViewHolder> {

        private final List<StudentFee> list;

        FeesAdapter(List<StudentFee> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student_fee, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            final StudentFee fee = list.get(holder.getBindingAdapterPosition());
            holder.tvName.setText(fee.name);
            holder.tvRoll.setText("Roll No: " + fee.rollNo);

            NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
            formatter.setMaximumFractionDigits(0);
            holder.tvAmount.setText(formatter.format(fee.amount));

            if (fee.isPaid) {
                holder.tvStatus.setText("Paid");
                holder.tvStatus.setTextColor(ContextCompat.getColor(FeesActivity.this, R.color.status_paid));
                holder.cardStatus.setCardBackgroundColor(ContextCompat.getColor(FeesActivity.this, R.color.status_paid_bg));
            } else {
                holder.tvStatus.setText("Pending");
                holder.tvStatus.setTextColor(ContextCompat.getColor(FeesActivity.this, R.color.status_pending));
                holder.cardStatus.setCardBackgroundColor(ContextCompat.getColor(FeesActivity.this, R.color.status_pending_bg));
            }

            // Let teacher toggle payment status on click
            holder.cardStatus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    fee.isPaid = !fee.isPaid;
                    notifyItemChanged(holder.getBindingAdapterPosition());
                    calculateSummary();
                }
            });
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvName;
            TextView tvRoll;
            TextView tvAmount;
            TextView tvStatus;
            MaterialCardView cardStatus;

            ViewHolder(View itemView) {
                super(itemView);
                tvName = itemView.findViewById(R.id.tv_fee_student_name);
                tvRoll = itemView.findViewById(R.id.tv_fee_student_roll);
                tvAmount = itemView.findViewById(R.id.tv_fee_amount);
                tvStatus = itemView.findViewById(R.id.tv_fee_status_text);
                cardStatus = itemView.findViewById(R.id.card_fee_status);
            }
        }
    }
}
