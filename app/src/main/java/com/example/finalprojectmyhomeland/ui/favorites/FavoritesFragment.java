package com.example.finalprojectmyhomeland.ui.favorites;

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
import com.example.finalprojectmyhomeland.databinding.FragmentFavoritesBinding;
import com.example.finalprojectmyhomeland.ui.home.ModernPlaceAdapter;
import com.example.finalprojectmyhomeland.viewmodel.HomelandViewModel;

public class FavoritesFragment extends Fragment {
    private FragmentFavoritesBinding binding;
    private HomelandViewModel viewModel;
    private ModernPlaceAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentFavoritesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(HomelandViewModel.class);

        adapter = new ModernPlaceAdapter(false, place -> {
            Bundle bundle = new Bundle();
            bundle.putInt("placeId", place.id);
            Navigation.findNavController(requireView()).navigate(R.id.action_explore_to_detail, bundle);
        });

        binding.rvFavorites.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvFavorites.setAdapter(adapter);

        viewModel.getFavoritePlaces().observe(getViewLifecycleOwner(), places -> {
            if (places != null) {
                adapter.submitList(places);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
