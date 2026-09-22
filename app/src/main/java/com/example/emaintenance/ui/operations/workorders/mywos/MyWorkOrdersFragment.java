package com.example.emaintenance.ui.operations.workorders.mywos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.emaintenance.databinding.MyWorkOrderFragmentBinding;

public class MyWorkOrdersFragment extends Fragment {

    private MyWOsViewModel viewModel;
    private MyWorkOrderFragmentBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        binding = MyWorkOrderFragmentBinding.inflate(
                inflater,
                container,
                false
        );

        return binding.getRoot();
    }
    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this)
                .get(MyWOsViewModel.class);
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
