package com.example.finalprojectmyhomeland.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "hotels")
public class Hotel {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public int placeId; // Reference to Place
    public String name;
    public String description;
    public String address;
    public float rating;
    public String priceRange;
    public String imageUrl;

    public Hotel(int placeId, String name, String address, float rating, String priceRange) {
        this.placeId = placeId;
        this.name = name;
        this.address = address;
        this.rating = rating;
        this.priceRange = priceRange;
    }
}
