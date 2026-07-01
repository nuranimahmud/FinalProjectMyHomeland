package com.example.finalprojectmyhomeland.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface HomelandDao {
    // Places
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertPlace(Place place);

    @Update
    void updatePlace(Place place);

    @Delete
    void deletePlace(Place place);

    @Query("SELECT * FROM places ORDER BY name ASC")
    LiveData<List<Place>> getAllPlaces();

    @Query("SELECT * FROM places WHERE name LIKE '%' || :searchQuery || '%' OR location LIKE '%' || :searchQuery || '%'")
    LiveData<List<Place>> searchPlaces(String searchQuery);

    // Cultural Icons (Persons, Music, Films)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertIcon(CulturalIcon icon);

    @Query("SELECT * FROM cultural_icons ORDER BY category ASC")
    LiveData<List<CulturalIcon>> getAllIcons();

    // Food
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertFood(Food food);

    @Query("SELECT * FROM foods ORDER BY popularityRating DESC")
    LiveData<List<Food>> getAllFoods();

    // Analysis Queries
    @Query("SELECT season, SUM(visitorCount) as totalVisitors FROM places GROUP BY season")
    LiveData<List<SeasonAnalysis>> getVisitorCountBySeason();

    @Query("SELECT tasteProfile as category, AVG(popularityRating) as averageRating FROM foods GROUP BY tasteProfile")
    LiveData<List<TasteAnalysis>> getFoodAnalysis();
}
