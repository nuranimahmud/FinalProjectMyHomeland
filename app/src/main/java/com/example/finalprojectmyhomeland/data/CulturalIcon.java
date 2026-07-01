package com.example.finalprojectmyhomeland.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "cultural_icons")
public class CulturalIcon {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;
    public String category; // Person, Music, Film
    public String description;

    public CulturalIcon(String name, String category, String description) {
        this.name = name;
        this.category = category;
        this.description = description;
    }
}
