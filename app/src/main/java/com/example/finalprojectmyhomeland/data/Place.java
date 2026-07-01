package com.example.finalprojectmyhomeland.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "places")
public class Place {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;
    public String description;
    public String location;
    public int visitorCount;
    public String season; // Peak season

    public Place(String name, String description, String location, int visitorCount, String season) {
        this.name = name;
        this.description = description;
        this.location = location;
        this.visitorCount = visitorCount;
        this.season = season;
    }
}
