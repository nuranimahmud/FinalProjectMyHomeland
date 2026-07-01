package com.example.finalprojectmyhomeland;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalprojectmyhomeland.data.Place;
import com.google.android.material.chip.Chip;

import java.util.Locale;

public class PlaceAdapter extends ListAdapter<Place, PlaceAdapter.PlaceViewHolder> {

    private final OnItemEventListener listener;

    public interface OnItemEventListener {
        void onDeleteClick(Place place);
        void onEditClick(Place place);
    }

    public PlaceAdapter(OnItemEventListener listener) {
        super(DIFF_CALLBACK);
        this.listener = listener;
    }

    private static final DiffUtil.ItemCallback<Place> DIFF_CALLBACK = new DiffUtil.ItemCallback<Place>() {
        @Override
        public boolean areItemsTheSame(@NonNull Place oldItem, @NonNull Place newItem) {
            return oldItem.id == newItem.id;
        }

        @Override
        public boolean areContentsTheSame(@NonNull Place oldItem, @NonNull Place newItem) {
            return oldItem.name.equals(newItem.name) &&
                    oldItem.description.equals(newItem.description) &&
                    oldItem.location.equals(newItem.location) &&
                    oldItem.visitorCount == newItem.visitorCount &&
                    oldItem.season.equals(newItem.season);
        }
    };

    @NonNull
    @Override
    public PlaceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_place, parent, false);
        return new PlaceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaceViewHolder holder, int position) {
        holder.bind(getItem(position), listener);
    }

    static class PlaceViewHolder extends RecyclerView.ViewHolder {
        private final TextView textName, textLocation, textDescription;
        private final Chip chipVisitors, chipSeason;
        private final ImageButton btnDelete, btnEdit;

        public PlaceViewHolder(@NonNull View itemView) {
            super(itemView);
            textName = itemView.findViewById(R.id.text_name);
            textLocation = itemView.findViewById(R.id.text_location);
            textDescription = itemView.findViewById(R.id.text_description);
            chipVisitors = itemView.findViewById(R.id.chip_visitors);
            chipSeason = itemView.findViewById(R.id.chip_season);
            btnDelete = itemView.findViewById(R.id.btn_delete);
            btnEdit = itemView.findViewById(R.id.btn_edit);
        }

        public void bind(Place place, OnItemEventListener listener) {
            textName.setText(place.name);
            textLocation.setText(place.location);
            textDescription.setText(place.description);
            chipVisitors.setText(String.format(Locale.getDefault(), "%,d visitors", place.visitorCount));
            chipSeason.setText(place.season);

            btnDelete.setOnClickListener(v -> listener.onDeleteClick(place));
            btnEdit.setOnClickListener(v -> listener.onEditClick(place));
        }
    }
}
