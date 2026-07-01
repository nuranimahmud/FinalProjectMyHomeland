package com.example.finalprojectmyhomeland.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.util.List;

@Entity(tableName = "places")
public class Place {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;
    public String description;
    public String location;
    public double latitude;
    public double longitude;
    public int visitorCount;
    public String season;
    public float rating;
    public String entryFee;
    public String bestTimeToVisit;
    public String category; // e.g., Beach, Hill, Historical
    public String imageUrls; // Comma separated URLs for slider
    public boolean isFavorite;

    public Place(String name, String description, String location, int visitorCount, String season) {
        this.name = name;
        this.description = description;
        this.location = location;
        this.visitorCount = visitorCount;
        this.season = season;
        this.rating = 0.0f;
        this.isFavorite = false;
    }
}
