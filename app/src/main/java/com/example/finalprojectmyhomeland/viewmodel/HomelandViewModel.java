package com.example.finalprojectmyhomeland.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.finalprojectmyhomeland.data.CulturalIcon;
import com.example.finalprojectmyhomeland.data.Food;
import com.example.finalprojectmyhomeland.data.Hotel;
import com.example.finalprojectmyhomeland.data.HomelandRepository;
import com.example.finalprojectmyhomeland.data.Place;
import com.example.finalprojectmyhomeland.data.Restaurant;
import com.example.finalprojectmyhomeland.data.SeasonAnalysis;
import com.example.finalprojectmyhomeland.data.TasteAnalysis;
import com.example.finalprojectmyhomeland.data.User;
import java.util.List;

public class HomelandViewModel extends AndroidViewModel {
    private final HomelandRepository repository;
    private final LiveData<List<Place>> allPlaces;
    private final LiveData<List<Food>> allFoods;
    private final LiveData<List<CulturalIcon>> allIcons;

    public HomelandViewModel(@NonNull Application application) {
        super(application);
        repository = new HomelandRepository(application);
        allPlaces = repository.getAllPlaces();
        allFoods = repository.getAllFoods();
        allIcons = repository.getAllIcons();
    }

    public LiveData<List<Place>> getAllPlaces() { return allPlaces; }
    public LiveData<List<Place>> getFavoritePlaces() { return repository.getFavoritePlaces(); }
    public LiveData<Place> getPlaceById(int id) { return repository.getPlaceById(id); }

    public void insertPlace(Place place) { repository.insertPlace(place); }
    public void updatePlace(Place place) { repository.updatePlace(place); }
    public void deletePlace(Place place) { repository.deletePlace(place); }

    public LiveData<List<Place>> searchPlaces(String query) { return repository.searchPlaces(query); }

    public void insertHotel(Hotel hotel) { repository.insertHotel(hotel); }
    public LiveData<List<Hotel>> getHotelsForPlace(int placeId) { return repository.getHotelsForPlace(placeId); }

    public void insertRestaurant(Restaurant restaurant) { repository.insertRestaurant(restaurant); }
    public LiveData<List<Restaurant>> getRestaurantsForPlace(int placeId) { return repository.getRestaurantsForPlace(placeId); }

    public void insertUser(User user) { repository.insertUser(user); }
    public User login(String email, String password) { return repository.login(email, password); }

    public LiveData<List<SeasonAnalysis>> getSeasonAnalysis() { return repository.getSeasonAnalysis(); }
    public LiveData<List<TasteAnalysis>> getFoodAnalysis() { return repository.getFoodAnalysis(); }
}
