package com.example.homeworkone.activities.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.homeworkone.R;
import com.example.homeworkone.models.AppInfo;
import java.util.ArrayList;

public class AppsAdapter extends RecyclerView.Adapter<AppsAdapter.ViewHolderClass> {
    ArrayList<AppInfo> appList;
    public AppsAdapter(ArrayList<AppInfo> appList) {
        this.appList = appList;
    }
    @NonNull
    @Override
    public ViewHolderClass onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_app, parent, false);
        return new ViewHolderClass(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolderClass holder, int position) {
        AppInfo app = appList.get(position);
        holder.rank.setText(String.valueOf(app.getRank()));
        holder.icon.setImageResource(app.getIcon());
        holder.name.setText(app.getName());
        holder.category.setText(app.getCategory());
        holder.rating.setText(app.getRating());
        holder.size.setText(app.getSize());
        if (app.getEventInfo() != null) {
            holder.event.setVisibility(View.VISIBLE);
            holder.event.setText(app.getEventInfo());
        } else {
            holder.event.setVisibility(View.GONE);
        }
    }
    @Override
    public int getItemCount() {
        return appList.size();
    }
    public static class ViewHolderClass extends RecyclerView.ViewHolder {
        public TextView rank;
        public ImageView icon;
        public TextView name;
        public TextView category;
        public TextView rating;
        public TextView size;
        public TextView event;
        public ViewHolderClass(@NonNull View itemView) {
            super(itemView);
            rank = itemView.findViewById(R.id.rank_text);
            icon = itemView.findViewById(R.id.app_icon);
            name = itemView.findViewById(R.id.app_name);
            category = itemView.findViewById(R.id.app_category);
            rating = itemView.findViewById(R.id.app_rating);
            size = itemView.findViewById(R.id.app_size);
            event = itemView.findViewById(R.id.event_info);
        }
    }
}