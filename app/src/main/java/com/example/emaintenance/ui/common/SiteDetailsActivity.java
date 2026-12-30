package com.example.emaintenance.ui.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.emaintenance.databinding.ActivitySiteDetailsBinding;
import com.example.emaintenance.databinding.ItemFloorSummaryBinding;
import com.google.android.material.chip.Chip;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SiteDetailsActivity extends AppCompatActivity {

    private static final String EXTRA_ID = "site_id";
    private static final String EXTRA_NAME = "site_name";
    private static final String EXTRA_ADDRESS = "site_address";
    private static final String EXTRA_STATE = "site_state";
    private static final String EXTRA_FLOORS = "floor_names";
    private static final String EXTRA_AREAS = "floor_areas";
    private static final String EXTRA_CATEGORIES = "categories";

    public static Intent newIntent(Context context, String id, String name,
                                   String address, String state,
                                   Map<String, List<String>> floors,
                                   List<String> categories) {
        // Two parallel lists keep the floor order. A Map extra can lose it.
        ArrayList<String> floorNames = new ArrayList<>();
        ArrayList<String> floorAreas = new ArrayList<>();
        for (Map.Entry<String, List<String>> floor : floors.entrySet()) {
            floorNames.add(floor.getKey());
            floorAreas.add(String.join(", ", floor.getValue()));
        }

        return new Intent(context, SiteDetailsActivity.class)
                .putExtra(EXTRA_ID, id)
                .putExtra(EXTRA_NAME, name)
                .putExtra(EXTRA_ADDRESS, address)
                .putExtra(EXTRA_STATE, state)
                .putStringArrayListExtra(EXTRA_FLOORS, floorNames)
                .putStringArrayListExtra(EXTRA_AREAS, floorAreas)
                .putStringArrayListExtra(EXTRA_CATEGORIES, new ArrayList<>(categories));
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySiteDetailsBinding binding =
                ActivitySiteDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Intent intent = getIntent();
        binding.tvSiteName.setText(intent.getStringExtra(EXTRA_NAME));
        binding.tvSiteId.setText(intent.getStringExtra(EXTRA_ID));
        binding.tvSiteAddress.setText(intent.getStringExtra(EXTRA_ADDRESS));
        binding.tvSiteState.setText(intent.getStringExtra(EXTRA_STATE));

        ArrayList<String> names = intent.getStringArrayListExtra(EXTRA_FLOORS);
        ArrayList<String> areas = intent.getStringArrayListExtra(EXTRA_AREAS);
        if (names != null && areas != null) {
            for (int i = 0; i < names.size(); i++) {
                ItemFloorSummaryBinding row = ItemFloorSummaryBinding.inflate(
                        getLayoutInflater(), binding.llFloors, true);
                row.tvFloorName.setText(names.get(i));
                row.tvFloorAreas.setText(areas.get(i));
            }
        }

        ArrayList<String> categories = intent.getStringArrayListExtra(EXTRA_CATEGORIES);
        if (categories != null) {
            for (String category : categories) {
                Chip chip = new Chip(this);
                chip.setText(category);
                chip.setClickable(false);
                binding.chipGroupCategories.addView(chip);
            }
        }

        binding.btnFinish.setOnClickListener(v -> finish());
    }
}