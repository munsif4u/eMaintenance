package com.example.emaintenance.ui.operations.site.createnewsite;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.TextUtils;
import android.view.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.emaintenance.R;
import com.example.emaintenance.data.model.Floor;
import com.example.emaintenance.databinding.FragmentStep2AddFloorMappingBinding;
import com.example.emaintenance.databinding.ItemReviewFloorBinding;

import java.util.List;

public class FloorMappingFragment extends Fragment {
    private FragmentStep2AddFloorMappingBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentStep2AddFloorMappingBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        CreateSiteViewModel vm =
                new ViewModelProvider(requireActivity()).get(CreateSiteViewModel.class);
        binding.etFloorName.setText(vm.getFloorNameDraft());
        binding.etFloorName.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void afterTextChanged(Editable s) {
                vm.setFloorNameDraft(s.toString());
            }
        });
        ChipBinder.onSuggestionClick(binding.chipGroupSuggested, vm::addArea);
        vm.getAreas().observe(getViewLifecycleOwner(), areas ->
                ChipBinder.render(binding.chipGroupAddedAreas, areas, vm::removeArea));
        vm.getFloors().observe(getViewLifecycleOwner(), floors -> renderReview(vm, floors));
        vm.getEditIndex().observe(getViewLifecycleOwner(), index ->
                binding.btnSaveNextFloor.setText(index >= 0
                        ? R.string.update_floor : R.string.save_next_floor));
        binding.btnAddArea.setOnClickListener(v -> {
            vm.addArea(String.valueOf(binding.etCustomArea.getText()));
            binding.etCustomArea.setText("");
        });
        binding.btnSaveNextFloor.setOnClickListener(v -> {
            if (vm.saveFloor(floorName())) binding.etFloorName.setText("");
        });
        binding.btnNextFloor.setOnClickListener(v -> vm.finishFloors(floorName()));
    }

    private void renderReview(CreateSiteViewModel vm, List<Floor> floors) {
        binding.cardReview.setVisibility(floors.isEmpty() ? View.GONE : View.VISIBLE);
        binding.tvReviewSite.setText(vm.getName());
        binding.containerFloors.removeAllViews();
        for (int i = 0; i < floors.size(); i++) {
            Floor floor = floors.get(i);
            int index = i;
            ItemReviewFloorBinding item = ItemReviewFloorBinding.inflate(
                    getLayoutInflater(), binding.containerFloors, true);
            item.tvReviewFloor.setText(floor.getName());
            item.tvReviewAreas.setText("• " + TextUtils.join("\n• ", floor.getAreas()));
            item.btnEditFloor.setOnClickListener(v -> {
                if (!vm.editFloor(index)) return;
                binding.etFloorName.setText(vm.getFloorNameDraft());
                binding.etFloorName.requestFocus();
            });
        }
    }

    private String floorName() {
        return String.valueOf(binding.etFloorName.getText());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
