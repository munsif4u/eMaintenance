package com.example.emaintenance.ui.operations.site.createnewsite;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.List;
import java.util.function.Consumer;

final class ChipBinder {
    static void onSuggestionClick(ChipGroup group, Consumer<String> action) {
        for (int i = 0; i < group.getChildCount(); i++) {
            Chip chip = (Chip) group.getChildAt(i);
            chip.setOnClickListener(v -> action.accept(chip.getText().toString()));
        }
    }

    static void render(ChipGroup group, List<String> items, Consumer<String> onRemove) {
        group.removeAllViews();
        for (String item : items) {
            Chip chip = new Chip(group.getContext());
            chip.setText(item);
            chip.setCloseIconVisible(true);
            chip.setOnCloseIconClickListener(v -> onRemove.accept(item));
            group.addView(chip);
        }
    }
}
