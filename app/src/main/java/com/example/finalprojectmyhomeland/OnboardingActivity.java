package com.example.finalprojectmyhomeland;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.example.finalprojectmyhomeland.databinding.ActivityOnboardingBinding;
import java.util.ArrayList;
import java.util.List;

public class OnboardingActivity extends AppCompatActivity {
    private ActivityOnboardingBinding binding;
    private OnboardingAdapter onboardingAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOnboardingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupOnboardingItems();

        binding.viewPagerOnboarding.setAdapter(onboardingAdapter);

        binding.btnNext.setOnClickListener(v -> {
            if (binding.viewPagerOnboarding.getCurrentItem() + 1 < onboardingAdapter.getItemCount()) {
                binding.viewPagerOnboarding.setCurrentItem(binding.viewPagerOnboarding.getCurrentItem() + 1);
            } else {
                startActivity(new Intent(OnboardingActivity.this, LoginActivity.class));
                finish();
            }
        });
    }

    private void setupOnboardingItems() {
        List<OnboardingItem> onboardingItems = new ArrayList<>();

        onboardingItems.add(new OnboardingItem(
                "Discover Places",
                "Find the most beautiful tourist spots across Bangladesh with detailed information.",
                android.R.drawable.ic_dialog_map
        ));

        onboardingItems.add(new OnboardingItem(
                "Plan Your Trip",
                "Schedule your travel, check transport and book hotels easily.",
                android.R.drawable.ic_menu_today
        ));

        onboardingItems.add(new OnboardingItem(
                "Cultural Analysis",
                "Explore the rich culture, food, and history of our homeland.",
                android.R.drawable.ic_menu_sort_by_size
        ));

        onboardingAdapter = new OnboardingAdapter(onboardingItems);
    }
}
