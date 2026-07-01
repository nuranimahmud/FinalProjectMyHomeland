package com.example.finalprojectmyhomeland.data;

import android.app.Application;
import androidx.lifecycle.LiveData;
import java.util.List;

public class HomelandRepository {
    private final HomelandDao homelandDao;
    private final LiveData<List<Place>> allPlaces;
    private final LiveData<List<Food>> allFoods;
    private final LiveData<List<CulturalIcon>> allIcons;

    public HomelandRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        homelandDao = db.homelandDao();
        allPlaces = homelandDao.getAllPlaces();
        allFoods = homelandDao.getAllFoods();
        allIcons = homelandDao.getAllIcons();
    }

    public LiveData<List<Place>> getAllPlaces() { return allPlaces; }
    public LiveData<List<Food>> getAllFoods() { return allFoods; }
    public LiveData<List<CulturalIcon>> getAllIcons() { return allIcons; }

    public void insertPlace(Place place) {
        AppDatabase.databaseWriteExecutor.execute(() -> homelandDao.insertPlace(place));
    }

    public void updatePlace(Place place) {
        AppDatabase.databaseWriteExecutor.execute(() -> homelandDao.updatePlace(place));
    }

    public void deletePlace(Place place) {
        AppDatabase.databaseWriteExecutor.execute(() -> homelandDao.deletePlace(place));
    }

    public LiveData<Place> getPlaceById(int id) {
        return homelandDao.getPlaceById(id);
    }

    public LiveData<List<Place>> searchPlaces(String query) {
        return homelandDao.searchPlaces(query);
    }

    public LiveData<List<Place>> getFavoritePlaces() {
        return homelandDao.getFavoritePlaces();
    }

    public void insertFood(Food food) {
        AppDatabase.databaseWriteExecutor.execute(() -> homelandDao.insertFood(food));
    }

    public void insertIcon(CulturalIcon icon) {
        AppDatabase.databaseWriteExecutor.execute(() -> homelandDao.insertIcon(icon));
    }

    public void insertHotel(Hotel hotel) {
        AppDatabase.databaseWriteExecutor.execute(() -> homelandDao.insertHotel(hotel));
    }

    public LiveData<List<Hotel>> getHotelsForPlace(int placeId) {
        return homelandDao.getHotelsForPlace(placeId);
    }

    public void insertRestaurant(Restaurant restaurant) {
        AppDatabase.databaseWriteExecutor.execute(() -> homelandDao.insertRestaurant(restaurant));
    }

    public LiveData<List<Restaurant>> getRestaurantsForPlace(int placeId) {
        return homelandDao.getRestaurantsForPlace(placeId);
    }

    public void insertUser(User user) {
        AppDatabase.databaseWriteExecutor.execute(() -> homelandDao.insertUser(user));
    }

    public User login(String email, String password) {
        return homelandDao.login(email, password);
    }

    public LiveData<List<SeasonAnalysis>> getSeasonAnalysis() {
        return homelandDao.getVisitorCountBySeason();
    }

    public LiveData<List<TasteAnalysis>> getFoodAnalysis() {
        return homelandDao.getFoodAnalysis();
    }
}
