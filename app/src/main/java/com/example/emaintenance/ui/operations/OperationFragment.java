package com.example.emaintenance.ui.operations;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.emaintenance.R;
import com.example.emaintenance.databinding.FragmentOperationBinding;
import com.example.emaintenance.ui.operations.site.MyTeamFragment;
import com.example.emaintenance.ui.operations.site.TeamMemberFragment;
import com.example.emaintenance.ui.operations.site.createnewsite.activityCreateNewSite;
import com.example.emaintenance.ui.operations.workorders.AssignedWorkOrdersFragment;
import com.example.emaintenance.ui.operations.workorders.MyWOHistoryFragment;
import com.example.emaintenance.ui.operations.workorders.WorkOrderApprovalFragment;
import com.example.emaintenance.ui.operations.workorders.mywos.MyWorkOrdersFragment;

public class OperationFragment extends Fragment {

    private FragmentOperationBinding binding;


    @Override
    public View onCreateView(
            @NonNull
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

        super.onViewCreated(view,
                savedInstanceState);

        setupClickListeners();

    }

        private void setupClickListeners(){

            // My Work Orders
            binding.cardMyWOs.setOnClickListener(v ->
                    openFragment(new MyWorkOrdersFragment()));
            //Assign Work Order
            binding.cardAssignedWOs.setOnClickListener(v ->
                    openFragment(new AssignedWorkOrdersFragment()));

            // Approval Work Orders
            binding.cardApproval.setOnClickListener(v ->
                    openFragment(new WorkOrderApprovalFragment()));

            // Work Orders History
            binding.myWOsHistory.setOnClickListener(v ->
                    openFragment(new MyWOHistoryFragment()));

            //Join Team
            /*binding.JoinTeam.setOnClickListener(v ->
                    openFragment(new activityCreateNewSite()));*/
            //My Team
            binding.cardMySite.setOnClickListener(v ->
                    openFragment(new MyTeamFragment()));
            //Team Member
            binding.cardSiteStaff.setOnClickListener(v ->
                    openFragment(new TeamMemberFragment()));

            //Creat Team
            binding.cardCreateSite.setOnClickListener(v -> {
                Intent intent = new Intent(requireContext(), activityCreateNewSite.class);
                startActivity(intent);
            });

        }



    private void openFragment(Fragment fragment) {
        requireActivity()
                .getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
