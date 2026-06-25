package com.example.digitalteacher;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.List;

public class NotificationsActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private RecyclerView rvNotifications;
    private List<NotificationItem> notificationList;
    private NotificationsAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        btnBack = findViewById(R.id.btn_back);
        rvNotifications = findViewById(R.id.rv_notifications);

        // Populate Mock Data
        notificationList = new ArrayList<>();
        notificationList.add(new NotificationItem("New Homework Assigned", "Mathematics Homework for Class 10th-B has been sent.", "10 mins ago", true));
        notificationList.add(new NotificationItem("Fees Reminder Sent", "Pending term fees notification has been dispatched to parents.", "2 hours ago", true));
        notificationList.add(new NotificationItem("Staff Meeting Scheduled", "Teacher-staff coordination meeting is scheduled at 3:00 PM today in Main Hall.", "4 hours ago", false));
        notificationList.add(new NotificationItem("Results Released", "First Terminal Exam results have been compiled and declared for Class 10th-B.", "Yesterday", false));
        notificationList.add(new NotificationItem("Holiday Announcement", "School will remain closed on Monday, June 22nd due to public holiday.", "2 days ago", false));

        // Setup RecyclerView
        rvNotifications.setLayoutManager(new LinearLayoutManager(this));
        adapter = new NotificationsAdapter(notificationList);
        rvNotifications.setAdapter(adapter);

        // Back Action
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    // Notification Model Class
    private static class NotificationItem {
        String title;
        String body;
        String time;
        boolean isUnread;

        NotificationItem(String title, String body, String time, boolean isUnread) {
            this.title = title;
            this.body = body;
            this.time = time;
            this.isUnread = isUnread;
        }
    }

    // RecyclerView Adapter Class
    private class NotificationsAdapter extends RecyclerView.Adapter<NotificationsAdapter.ViewHolder> {

        private final List<NotificationItem> list;

        NotificationsAdapter(List<NotificationItem> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_notification, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            final NotificationItem item = list.get(holder.getBindingAdapterPosition());
            holder.tvTitle.setText(item.title);
            holder.tvBody.setText(item.body);
            holder.tvTime.setText(item.time);

            // Toggle dot visibility based on read/unread status
            holder.cardDot.setVisibility(item.isUnread ? View.VISIBLE : View.GONE);

            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (item.isUnread) {
                        item.isUnread = false;
                        notifyItemChanged(holder.getBindingAdapterPosition());
                        Toast.makeText(NotificationsActivity.this, "Marked as read", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(NotificationsActivity.this, item.title, View.VISIBLE).show();
                    }
                }
            });
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvTitle;
            TextView tvBody;
            TextView tvTime;
            MaterialCardView cardDot;

            ViewHolder(View itemView) {
                super(itemView);
                tvTitle = itemView.findViewById(R.id.tv_notification_title);
                tvBody = itemView.findViewById(R.id.tv_notification_body);
                tvTime = itemView.findViewById(R.id.tv_notification_time);
                cardDot = itemView.findViewById(R.id.unread_dot);
            }
        }
    }
}
