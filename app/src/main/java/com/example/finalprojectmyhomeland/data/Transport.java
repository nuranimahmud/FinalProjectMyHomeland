package com.example.finalprojectmyhomeland.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "transport")
public class Transport {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public int placeId;
    public String type; // Bus, Train, Air, Launch
    public String companyName;
    public String route;
    public String costRange;
    public String schedule;

    public Transport(int placeId, String type, String companyName, String route, String costRange) {
        this.placeId = placeId;
        this.type = type;
        this.companyName = companyName;
        this.route = route;
        this.costRange = costRange;
    }
}
