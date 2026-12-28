package com.example.emaintenance.ui.operations.workorders.mywos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.emaintenance.databinding.ActivitySignUpBinding;
import com.example.emaintenance.databinding.MyWorkOrderFragmentBinding;
import com.example.emaintenance.ui.auth.SignUpViewModel;

public class MyWorkOrdersFragment extends Fragment {

    private MyWOsViewModel viewModel;
    private MyWorkOrderFragmentBinding binding;

    @Override
    public View onCreateView(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = MyWorkOrderFragmentBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this).get(MyWOsViewModel.class);
    }

    private void setContentView(ConstraintLayout root) {
    }

}
