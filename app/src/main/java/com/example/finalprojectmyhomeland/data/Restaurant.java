package com.example.finalprojectmyhomeland.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "restaurants")
public class Restaurant {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public int placeId;
    public String name;
    public String cuisineType;
    public String address;
    public float rating;
    public String priceLevel;
    public String imageUrl;

    public Restaurant(int placeId, String name, String cuisineType, String address, float rating) {
        this.placeId = placeId;
        this.name = name;
        this.cuisineType = cuisineType;
        this.address = address;
        this.rating = rating;
    }
}
