package com.example.emaintenance.ui.operations.site.createnewsite;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.emaintenance.R;
import com.example.emaintenance.databinding.ActivityCreateNewSiteBinding;

import com.example.emaintenance.data.model.Floor;
import com.example.emaintenance.ui.common.SiteDetailsActivity;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class activityCreateNewSite extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCreateNewSiteBinding binding =
                ActivityCreateNewSiteBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        CreateSiteViewModel vm = new ViewModelProvider(this).get(CreateSiteViewModel.class);

        binding.toolbar.setNavigationOnClickListener(
                v -> getOnBackPressedDispatcher().onBackPressed());
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override public void handleOnBackPressed() {
                if (!vm.previousStep()) finish();
            }
        });

        int[] labels = {R.string.step_info, R.string.step_floors, R.string.step_staff};
        vm.getStep().observe(this, step -> {
            binding.tvStepCount.setText(getString(R.string.step_count, step));
            binding.tvStepLabel.setText(labels[step - 1]);
            binding.stepProgressIndicator.setProgressCompat(step * 100 / 3, true);

            String tag = "step" + step;
            if (getSupportFragmentManager().findFragmentByTag(tag) != null) return;
            Fragment next = step == 1 ? new SiteInfoFragment()
                    : step == 2 ? new FloorMappingFragment() : new TechCategoryFragment();
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.stepContainer, next, tag).commit();
        });

        vm.getMessage().observe(this, resId -> {
            if (resId == null) return;
            Toast.makeText(this, resId, Toast.LENGTH_SHORT).show();
            vm.messageShown();
        });

        vm.getCreated().observe(this, created -> {
            if (!Boolean.TRUE.equals(created)) return;
            openSiteDetails(vm);
        });
    }
    private void openSiteDetails(CreateSiteViewModel vm) {
        Map<String, List<String>> floors = new LinkedHashMap<>();
        for (Floor floor : vm.getFloors().getValue()) {
            floors.put(floor.getName(), floor.getAreas());
        }

        startActivity(SiteDetailsActivity.newIntent(
                this,
                vm.getSiteId(),
                vm.getName(),
                vm.getAddress(),
                vm.getState(),
                floors,
                vm.getCategories().getValue()));
        finish();
    }
}
