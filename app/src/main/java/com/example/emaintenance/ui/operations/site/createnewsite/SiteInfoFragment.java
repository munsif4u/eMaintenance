package com.example.emaintenance.ui.operations.site.createnewsite;

import android.os.Bundle;
import android.view.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.emaintenance.databinding.FragmentStep1AddSiteInfoBinding;

public class SiteInfoFragment extends Fragment {
    private FragmentStep1AddSiteInfoBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentStep1AddSiteInfoBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        CreateSiteViewModel vm =
                new ViewModelProvider(requireActivity()).get(CreateSiteViewModel.class);
        binding.etSiteID.setText(vm.getSiteId());
        binding.etSiteName.setText(vm.getName());
        binding.etSiteAddress.setText(vm.getAddress());
        binding.etStateProvince.setText(vm.getState());
        binding.btnNextFloor.setOnClickListener(v -> vm.submitInfo(
                String.valueOf(binding.etSiteName.getText()),
                String.valueOf(binding.etSiteAddress.getText()),
                String.valueOf(binding.etStateProvince.getText())));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
