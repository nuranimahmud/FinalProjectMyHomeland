package com.example.finalprojectmyhomeland;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.finalprojectmyhomeland.data.CulturalIcon;
import com.example.finalprojectmyhomeland.data.Food;
import com.example.finalprojectmyhomeland.data.Place;
import com.example.finalprojectmyhomeland.data.SeasonAnalysis;
import com.example.finalprojectmyhomeland.data.TasteAnalysis;
import com.example.finalprojectmyhomeland.databinding.ActivityMainBinding;
import com.example.finalprojectmyhomeland.viewmodel.HomelandViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private HomelandViewModel viewModel;
    private PlaceAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        viewModel = new ViewModelProvider(this).get(HomelandViewModel.class);

        setupRecyclerView();
        observeData();
        setupListeners();
    }

    private void setupRecyclerView() {
        adapter = new PlaceAdapter(new PlaceAdapter.OnItemEventListener() {
            @Override
            public void onDeleteClick(Place place) {
                new MaterialAlertDialogBuilder(MainActivity.this)
                        .setTitle("Delete Landmark")
                        .setMessage("Do you want to delete '" + place.name + "'?")
                        .setPositiveButton("Delete", (dialog, which) -> {
                            viewModel.deletePlace(place);
                            Toast.makeText(MainActivity.this, "Entry removed", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            }

            @Override
            public void onEditClick(Place place) {
                showEditPlaceDialog(place);
            }
        });
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);
    }

    private void observeData() {
        viewModel.getAllPlaces().observe(this, places -> {
            adapter.submitList(places);
        });

        viewModel.getSeasonAnalysis().observe(this, this::updateSeasonAnalysisUI);
        viewModel.getFoodAnalysis().observe(this, this::updateFoodAnalysisUI);
    }

    private void updateSeasonAnalysisUI(List<SeasonAnalysis> analysisList) {
        if (analysisList == null || analysisList.isEmpty()) {
            binding.analysisText.setText("Add landmarks to analyze peak season travel.");
            return;
        }

        StringBuilder sb = new StringBuilder("📊 Tourist Numbers (Peak Season):\n");
        for (SeasonAnalysis analysis : analysisList) {
            sb.append("• ").append(analysis.season)
              .append(": ").append(String.format(Locale.getDefault(), "%,d", analysis.totalVisitors))
              .append(" tourists\n");
        }
        binding.analysisText.setText(sb.toString());
    }

    private void updateFoodAnalysisUI(List<TasteAnalysis> analysisList) {
        if (analysisList == null || analysisList.isEmpty()) {
            binding.foodAnalysisText.setText("Add local foods to compare taste popularity.");
            return;
        }

        StringBuilder sb = new StringBuilder("🍕 Taste Popularity (Avg Rating):\n");
        for (TasteAnalysis analysis : analysisList) {
            sb.append("• ").append(analysis.category)
              .append(": ").append(String.format(Locale.getDefault(), "%.1f", analysis.averageRating))
              .append("/10\n");
        }
        binding.foodAnalysisText.setText(sb.toString());
    }

    private void setupListeners() {
        binding.searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.searchPlaces(s.toString()).observe(MainActivity.this, places -> {
                    adapter.submitList(places);
                });
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        binding.fabAdd.setOnClickListener(v -> showAddOptionDialog());
    }

    private void showAddOptionDialog() {
        String[] options = {"Place / Landmark", "Traditional Food", "Cultural Icon"};
        new MaterialAlertDialogBuilder(this)
                .setTitle("Add New Content")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) showAddPlaceDialog();
                    else if (which == 1) showAddFoodDialog();
                    else showAddIconDialog();
                })
                .show();
    }

    private void showAddPlaceDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_place, null);
        TextInputEditText editName = view.findViewById(R.id.edit_name);
        TextInputEditText editLoc = view.findViewById(R.id.edit_location);
        TextInputEditText editDesc = view.findViewById(R.id.edit_description);
        TextInputEditText editVis = view.findViewById(R.id.edit_visitors);
        AutoCompleteTextView editSea = view.findViewById(R.id.edit_season);

        String[] seasons = {"Spring", "Summer", "Autumn", "Winter"};
        editSea.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, seasons));

        new MaterialAlertDialogBuilder(this)
                .setTitle("Add Landmark")
                .setView(view)
                .setPositiveButton("Save", (dialog, which) -> {
                    String name = editName.getText().toString();
                    String visitStr = editVis.getText().toString();
                    if (!name.isEmpty() && !visitStr.isEmpty()) {
                        viewModel.insertPlace(new Place(name, editDesc.getText().toString(),
                                editLoc.getText().toString(), Integer.parseInt(visitStr), editSea.getText().toString()));
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showEditPlaceDialog(Place place) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_place, null);
        TextInputEditText editName = view.findViewById(R.id.edit_name);
        TextInputEditText editLoc = view.findViewById(R.id.edit_location);
        TextInputEditText editDesc = view.findViewById(R.id.edit_description);
        TextInputEditText editVis = view.findViewById(R.id.edit_visitors);
        AutoCompleteTextView editSea = view.findViewById(R.id.edit_season);

        editName.setText(place.name);
        editLoc.setText(place.location);
        editDesc.setText(place.description);
        editVis.setText(String.valueOf(place.visitorCount));
        editSea.setText(place.season);

        String[] seasons = {"Spring", "Summer", "Autumn", "Winter"};
        editSea.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, seasons));

        new MaterialAlertDialogBuilder(this)
                .setTitle("Edit Landmark")
                .setView(view)
                .setPositiveButton("Update", (dialog, which) -> {
                    place.name = editName.getText().toString();
                    place.location = editLoc.getText().toString();
                    place.description = editDesc.getText().toString();
                    place.visitorCount = Integer.parseInt(editVis.getText().toString());
                    place.season = editSea.getText().toString();
                    viewModel.updatePlace(place);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showAddFoodDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_food, null);
        TextInputEditText editName = view.findViewById(R.id.edit_food_name);
        TextInputEditText editTaste = view.findViewById(R.id.edit_taste);
        TextInputEditText editRate = view.findViewById(R.id.edit_rating);

        new MaterialAlertDialogBuilder(this)
                .setTitle("Add Traditional Food")
                .setView(view)
                .setPositiveButton("Save", (dialog, which) -> {
                    String name = editName.getText().toString();
                    String rateStr = editRate.getText().toString();
                    if (!name.isEmpty() && !rateStr.isEmpty()) {
                        viewModel.insertFood(new Food(name, "Traditional dish", editTaste.getText().toString(), Integer.parseInt(rateStr)));
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showAddIconDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_icon, null);
        TextInputEditText editName = view.findViewById(R.id.edit_icon_name);
        AutoCompleteTextView editCat = view.findViewById(R.id.edit_category);
        TextInputEditText editDesc = view.findViewById(R.id.edit_icon_description);

        String[] cats = {"Person", "Music", "Film", "Festival"};
        editCat.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, cats));

        new MaterialAlertDialogBuilder(this)
                .setTitle("Add Cultural Icon")
                .setView(view)
                .setPositiveButton("Save", (dialog, which) -> {
                    String name = editName.getText().toString();
                    if (!name.isEmpty()) {
                        viewModel.insertIcon(new CulturalIcon(name, editCat.getText().toString(), editDesc.getText().toString()));
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
