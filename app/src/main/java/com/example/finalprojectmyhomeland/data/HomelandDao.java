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

    @Query("SELECT * FROM places WHERE id = :id LIMIT 1")
    LiveData<Place> getPlaceById(int id);

    @Query("SELECT * FROM places WHERE name LIKE '%' || :searchQuery || '%' OR location LIKE '%' || :searchQuery || '%'")
    LiveData<List<Place>> searchPlaces(String searchQuery);

    @Query("SELECT * FROM places WHERE isFavorite = 1")
    LiveData<List<Place>> getFavoritePlaces();

    // Hotels
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertHotel(Hotel hotel);

    @Query("SELECT * FROM hotels WHERE placeId = :placeId")
    LiveData<List<Hotel>> getHotelsForPlace(int placeId);

    // Restaurants
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertRestaurant(Restaurant restaurant);

    @Query("SELECT * FROM restaurants WHERE placeId = :placeId")
    LiveData<List<Restaurant>> getRestaurantsForPlace(int placeId);

    // Food
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertFood(Food food);

    @Query("SELECT * FROM foods ORDER BY popularityRating DESC")
    LiveData<List<Food>> getAllFoods();

    // Cultural Icons
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertIcon(CulturalIcon icon);

    @Query("SELECT * FROM cultural_icons ORDER BY category ASC")
    LiveData<List<CulturalIcon>> getAllIcons();

    // Users
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertUser(User user);

    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    User login(String email, String password);

    // Analysis Queries
    @Query("SELECT season, SUM(visitorCount) as totalVisitors FROM places GROUP BY season")
    LiveData<List<SeasonAnalysis>> getVisitorCountBySeason();

    @Query("SELECT tasteProfile as category, AVG(popularityRating) as averageRating FROM foods GROUP BY tasteProfile")
    LiveData<List<TasteAnalysis>> getFoodAnalysis();
}
