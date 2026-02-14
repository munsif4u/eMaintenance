package com.example.emaintenance.ui.operations.MyWOs;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

public class MyWorkOrdersFragment extends Fragment {

    private MyWorkOrdersViewModel viewModel;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this)
                .get(MyWOsViewModel.class);

        viewModel.getWorkOrders().observe(this, workOrders -> {
            // Update UI with work orders
        });

        viewModel.getWorkOrderStats().observe(this, workOrderStats -> {
            // Update UI with work order stats
        }
        return binding.getRoot();
    }
}
