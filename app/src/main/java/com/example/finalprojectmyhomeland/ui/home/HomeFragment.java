package com.example.finalprojectmyhomeland.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.finalprojectmyhomeland.R;
import com.example.finalprojectmyhomeland.data.Place;
import com.example.finalprojectmyhomeland.databinding.FragmentHomeBinding;
import com.example.finalprojectmyhomeland.viewmodel.HomelandViewModel;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {
    private FragmentHomeBinding binding;
    private HomelandViewModel viewModel;
    private ModernPlaceAdapter popularAdapter;
    private ModernPlaceAdapter recommendedAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(HomelandViewModel.class);

        setupRecyclerViews();
        observeData();
        insertDummyDataIfNeeded();
    }

    private void setupRecyclerViews() {
        popularAdapter = new ModernPlaceAdapter(true, place -> {
            Bundle bundle = new Bundle();
            bundle.putInt("placeId", place.id);
            Navigation.findNavController(requireView()).navigate(R.id.action_home_to_detail, bundle);
        });
        binding.rvPopular.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.rvPopular.setAdapter(popularAdapter);

        recommendedAdapter = new ModernPlaceAdapter(false, place -> {
            Bundle bundle = new Bundle();
            bundle.putInt("placeId", place.id);
            Navigation.findNavController(requireView()).navigate(R.id.action_home_to_detail, bundle);
        });
        binding.rvRecommended.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvRecommended.setAdapter(recommendedAdapter);
    }

    private void observeData() {
        viewModel.getAllPlaces().observe(getViewLifecycleOwner(), places -> {
            if (places != null && !places.isEmpty()) {
                popularAdapter.submitList(new ArrayList<>(places));
                recommendedAdapter.submitList(new ArrayList<>(places));
            }
        });
    }

    private void insertDummyDataIfNeeded() {
        viewModel.getAllPlaces().observe(getViewLifecycleOwner(), places -> {
            if (places == null || places.isEmpty()) {
                Place p1 = new Place("Cox's Bazar", "Longest sea beach in the world.", "Chittagong", 1000000, "Winter");
                p1.rating = 4.8f;
                p1.entryFee = "Free";
                p1.imageUrls = "https://images.unsplash.com/photo-1580192986396-d86895c29202?q=80&w=2070&auto=format&fit=crop";
                
                Place p2 = new Place("Sajek Valley", "The Queen of Hills.", "Rangamati", 500000, "Monsoon");
                p2.rating = 4.9f;
                p2.entryFee = "৳ 50";
                p2.imageUrls = "https://images.unsplash.com/photo-1623943939634-8c83e2060012?q=80&w=1974&auto=format&fit=crop";

                Place p3 = new Place("Sundarbans", "Home of the Royal Bengal Tiger.", "Khulna", 300000, "Winter");
                p3.rating = 4.7f;
                p3.entryFee = "৳ 200";
                p3.imageUrls = "https://images.unsplash.com/photo-1608933250390-50d4d7cf8954?q=80&w=2070&auto=format&fit=crop";

                viewModel.insertPlace(p1);
                viewModel.insertPlace(p2);
                viewModel.insertPlace(p3);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
