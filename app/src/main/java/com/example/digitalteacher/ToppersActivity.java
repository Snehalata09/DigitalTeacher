package com.example.digitalteacher;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ToppersActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private TextView tvRank1Name, tvRank1Percent;
    private TextView tvRank2Name, tvRank2Percent;
    private TextView tvRank3Name, tvRank3Percent;
    private RecyclerView rvToppersList;
    private List<TopperItem> otherToppers;
    private ToppersAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toppers);

        btnBack = findViewById(R.id.btn_back);
        tvRank1Name = findViewById(R.id.tv_rank1_name);
        tvRank1Percent = findViewById(R.id.tv_rank1_percent);
        tvRank2Name = findViewById(R.id.tv_rank2_name);
        tvRank2Percent = findViewById(R.id.tv_rank2_percent);
        tvRank3Name = findViewById(R.id.tv_rank3_name);
        tvRank3Percent = findViewById(R.id.tv_rank3_percent);
        rvToppersList = findViewById(R.id.rv_toppers_list);

        // Bind Podium Data (Ranks 1, 2, 3)
        tvRank1Name.setText("Rahul Verma");
        tvRank1Percent.setText("98.5%");

        tvRank2Name.setText("Priya Sharma");
        tvRank2Percent.setText("96.2%");

        tvRank3Name.setText("Karan Johar");
        tvRank3Percent.setText("95.0%");

        // Populate Ranks 4 to 10
        otherToppers = new ArrayList<>();
        otherToppers.add(new TopperItem(4, "Sonia Gandhi", "94.2%"));
        otherToppers.add(new TopperItem(5, "Deepika Padukone", "93.8%"));
        otherToppers.add(new TopperItem(6, "Sachin Tendulkar", "93.5%"));
        otherToppers.add(new TopperItem(7, "Amit Patel", "92.0%"));
        otherToppers.add(new TopperItem(8, "Sunita Williams", "91.4%"));
        otherToppers.add(new TopperItem(9, "Rohan Deshmukh", "89.5%"));
        otherToppers.add(new TopperItem(10, "Virat Kohli", "88.2%"));

        // Setup RecyclerView
        rvToppersList.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ToppersAdapter(otherToppers);
        rvToppersList.setAdapter(adapter);

        // Back Action
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    // Topper Model Class
    private static class TopperItem {
        int rank;
        String name;
        String percentage;

        TopperItem(int rank, String name, String percentage) {
            this.rank = rank;
            this.name = name;
            this.percentage = percentage;
        }
    }

    // RecyclerView Adapter Class
    private class ToppersAdapter extends RecyclerView.Adapter<ToppersAdapter.ViewHolder> {

        private final List<TopperItem> list;

        ToppersAdapter(List<TopperItem> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_topper_row, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            TopperItem topper = list.get(holder.getBindingAdapterPosition());
            holder.tvRank.setText("#" + topper.rank);
            holder.tvName.setText(topper.name);
            holder.tvPercent.setText(topper.percentage);
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvRank;
            TextView tvName;
            TextView tvPercent;

            ViewHolder(View itemView) {
                super(itemView);
                tvRank = itemView.findViewById(R.id.tv_topper_rank);
                tvName = itemView.findViewById(R.id.tv_topper_name);
                tvPercent = itemView.findViewById(R.id.tv_topper_percent);
            }
        }
    }
}
