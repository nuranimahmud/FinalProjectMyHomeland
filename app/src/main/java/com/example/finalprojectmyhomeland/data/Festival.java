package com.example.finalprojectmyhomeland.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "festivals")
public class Festival {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;
    public String date;
    public String description;

    public Festival(String name, String date, String description) {
        this.name = name;
        this.date = date;
        this.description = description;
    }
}
