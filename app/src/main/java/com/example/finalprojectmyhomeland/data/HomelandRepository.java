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

    public LiveData<List<Place>> searchPlaces(String query) {
        return homelandDao.searchPlaces(query);
    }

    public void insertFood(Food food) {
        AppDatabase.databaseWriteExecutor.execute(() -> homelandDao.insertFood(food));
    }

    public void insertIcon(CulturalIcon icon) {
        AppDatabase.databaseWriteExecutor.execute(() -> homelandDao.insertIcon(icon));
    }

    public LiveData<List<SeasonAnalysis>> getSeasonAnalysis() {
        return homelandDao.getVisitorCountBySeason();
    }

    public LiveData<List<TasteAnalysis>> getFoodAnalysis() {
        return homelandDao.getFoodAnalysis();
    }
}
