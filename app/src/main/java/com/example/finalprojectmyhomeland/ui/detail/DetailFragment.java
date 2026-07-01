package com.example.finalprojectmyhomeland.ui.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.finalprojectmyhomeland.databinding.FragmentDetailBinding;
import com.example.finalprojectmyhomeland.viewmodel.HomelandViewModel;

public class DetailFragment extends Fragment {
    private FragmentDetailBinding binding;
    private HomelandViewModel viewModel;
    private int placeId;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            placeId = getArguments().getInt("placeId");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(HomelandViewModel.class);
        
        setupUI();
    }

    private void setupUI() {
        // Load data based on placeId
        // viewModel.getPlaceById(placeId).observe(getViewLifecycleOwner(), place -> { ... });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
