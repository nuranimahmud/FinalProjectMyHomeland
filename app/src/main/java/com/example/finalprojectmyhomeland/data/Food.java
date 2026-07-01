package com.example.finalprojectmyhomeland.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "foods")
public class Food {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;
    public String description;
    public String tasteProfile; // Sweet, Spicy, Savory, etc.
    public int popularityRating; // 1-10

    public Food(String name, String description, String tasteProfile, int popularityRating) {
        this.name = name;
        this.description = description;
        this.tasteProfile = tasteProfile;
        this.popularityRating = popularityRating;
    }
}
