package com.example.emaintenance.ui.operations.site.createnewsite;

import android.os.Bundle;
import android.view.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.emaintenance.R;
import com.example.emaintenance.databinding.FragmentStep3AddTechnicalStaffCategoryBinding;
import com.example.emaintenance.databinding.ItemReviewCategoryBinding;

import java.util.List;

public class TechCategoryFragment extends Fragment {
    private FragmentStep3AddTechnicalStaffCategoryBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentStep3AddTechnicalStaffCategoryBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        CreateSiteViewModel vm =
                new ViewModelProvider(requireActivity()).get(CreateSiteViewModel.class);
        ChipBinder.onSuggestionClick(binding.chipGroupSuggestedCategories, vm::addCategory);
        vm.getCategories().observe(getViewLifecycleOwner(), items -> renderReview(vm, items));
        vm.getCategoryEditIndex().observe(getViewLifecycleOwner(), index ->
                binding.btnAddCategory.setText(index >= 0 ? R.string.update : R.string.add));
        binding.btnAddCategory.setOnClickListener(v -> {
            if (vm.saveCategory(input())) binding.etCustomCategory.setText("");
        });
        vm.getLoading().observe(getViewLifecycleOwner(),
                loading -> binding.btnNextFloor.setEnabled(!loading));
        binding.btnNextFloor.setOnClickListener(v -> vm.launchSite(input()));
    }

    private String input() {
        return String.valueOf(binding.etCustomCategory.getText());
    }

    private void renderReview(CreateSiteViewModel vm, List<String> items) {
        binding.cardReview.setVisibility(items.isEmpty() ? View.GONE : View.VISIBLE);
        binding.tvReviewSite.setText(vm.getName());
        binding.containerCategories.removeAllViews();
        for (int i = 0; i < items.size(); i++) {
            int index = i;
            ItemReviewCategoryBinding item = ItemReviewCategoryBinding.inflate(
                    getLayoutInflater(), binding.containerCategories, true);
            item.tvReviewCategory.setText(items.get(i));
            item.btnEditCategory.setOnClickListener(v -> {
                String value = vm.editCategory(index, input());
                if (value == null) return;
                binding.etCustomCategory.setText(value);
                binding.etCustomCategory.requestFocus();
            });
            item.btnRemoveCategory.setOnClickListener(v -> {
                if (vm.removeCategory(index)) binding.etCustomCategory.setText("");
            });
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
