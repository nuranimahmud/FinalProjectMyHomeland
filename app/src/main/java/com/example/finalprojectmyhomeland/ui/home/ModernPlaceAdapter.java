package com.example.finalprojectmyhomeland.ui.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.finalprojectmyhomeland.R;
import com.example.finalprojectmyhomeland.data.Place;
import java.util.Locale;

public class ModernPlaceAdapter extends ListAdapter<Place, ModernPlaceAdapter.ViewHolder> {
    private final boolean isHorizontal;
    private final OnPlaceClickListener listener;

    public interface OnPlaceClickListener {
        void onPlaceClick(Place place);
    }

    public ModernPlaceAdapter(boolean isHorizontal, OnPlaceClickListener listener) {
        super(DIFF_CALLBACK);
        this.isHorizontal = isHorizontal;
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
                   oldItem.isFavorite == newItem.isFavorite &&
                   oldItem.rating == newItem.rating;
        }
    };

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutId = isHorizontal ? R.layout.item_place_card : R.layout.item_place_vertical;
        View view = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(getItem(position), listener);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivPlace;
        private final TextView tvName, tvLocation, tvRating, tvPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPlace = itemView.findViewById(R.id.iv_place);
            tvName = itemView.findViewById(R.id.tv_place_name);
            tvLocation = itemView.findViewById(R.id.tv_location);
            tvRating = itemView.findViewById(R.id.tv_rating);
            tvPrice = itemView.findViewById(R.id.tv_price);
        }

        public void bind(Place place, OnPlaceClickListener listener) {
            tvName.setText(place.name);
            tvLocation.setText(place.location);
            tvRating.setText(String.format(Locale.getDefault(), "⭐ %.1f", place.rating > 0 ? place.rating : 4.5f));
            tvPrice.setText(place.entryFee != null ? place.entryFee : "Free");

            if (place.imageUrls != null && !place.imageUrls.isEmpty()) {
                String firstImage = place.imageUrls.split(",")[0];
                Glide.with(ivPlace.getContext())
                        .load(firstImage)
                        .placeholder(android.R.drawable.ic_dialog_map)
                        .into(ivPlace);
            }

            itemView.setOnClickListener(v -> listener.onPlaceClick(place));
        }
    }
}
