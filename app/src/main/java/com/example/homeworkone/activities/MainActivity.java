package com.example.homeworkone.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.homeworkone.R;
import com.example.homeworkone.activities.adapters.AppsAdapter;
import com.example.homeworkone.models.AppInfo;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    RecyclerView rv;
    ArrayList<AppInfo> appInfoArrayList;
    AppsAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rv = findViewById(R.id.apps_rv);

        appInfoArrayList = new ArrayList<>();
        appInfoArrayList.add(new AppInfo(1, R.drawable.img1, "The first Game", "Puzzle  Block  Casual Offline", "4.5", "161 MB", null));
        appInfoArrayList.add(new AppInfo(2, R.drawable.img2, "The Second Game", "Board Puzzle  Mahjong solitaire", "4.6", "142 MB", null));
        appInfoArrayList.add(new AppInfo(3, R.drawable.img3, "The Theird Game", "Puzzle", "4.3", "71 MB", null));
        appInfoArrayList.add(new AppInfo(4, R.drawable.img4, "The Fourth Game", "Puzzle  Match 3  Casual  Offline", "4.5", null, "Event"));
        appInfoArrayList.add(new AppInfo(5, R.drawable.img5, "The Fifth Game", "Casual", "4.7", "174 MB", null));
        appInfoArrayList.add(new AppInfo(6, R.drawable.img6, "Roblox", "Adventure  Simulation  Sandbox", "4.4", null, "Event "));

        adapter = new AppsAdapter(appInfoArrayList);

        rv.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        rv.setAdapter(adapter);
    }
}