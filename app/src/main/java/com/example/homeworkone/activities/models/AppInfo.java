package com.example.homeworkone.models;

public class AppInfo {
    int rank;
    int icon;
    String name;
    String category;
    String rating;
    String size;
    String eventInfo;

    public AppInfo(int rank, int icon, String name, String category, String rating, String size, String eventInfo) {
        this.rank = rank;
        this.icon = icon;
        this.name = name;
        this.category = category;
        this.rating = rating;
        this.size = size;
        this.eventInfo = eventInfo;
    }
    public int getRank() { return rank; }
    public int getIcon() { return icon; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getRating() { return rating; }
    public String getSize() { return size; }
    public String getEventInfo() { return eventInfo; }
}