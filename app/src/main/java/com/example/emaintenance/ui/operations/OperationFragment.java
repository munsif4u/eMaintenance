package com.example.emaintenance.ui.operations;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.emaintenance.R;
import com.example.emaintenance.databinding.FragmentOperationBinding;
import com.example.emaintenance.ui.operations.MyWOs.MyWorkOrdersFragment;

public class OperationFragment extends Fragment {

    private FragmentOperationBinding binding;


    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        binding = FragmentOperationBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        // My Work Orders
        binding.cardMyWOs.setOnClickListener(v ->
                openFragment(new MyWorkOrdersFragment())
        );

        // Assigned Work Orders
        binding.cardAssignedWOs.setOnClickListener(v ->
                openFragment(new AssignedWorkOrdersFragment())
        );

        // Pending Work Orders
        binding.cardPendingWOs.setOnClickListener(v ->
                openFragment(new PendingWorkOrdersFragment())
        );

        // Work Order History
        binding.cardMyWOsHistory.setOnClickListener(v ->
                openFragment(new MyWOHistoryFragment())
        );
    }

    private void openFragment(Fragment fragment) {
        requireActivity()
                .getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .addToBackStack(null)
                .commit();
    }
}
