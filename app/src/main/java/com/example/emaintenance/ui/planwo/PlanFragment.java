package com.example.emaintenance.ui.planwo;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

import com.example.emaintenance.R;
import com.example.emaintenance.ui.planwo.adapter.PlanWORecyclerViewAdapter;

import java.util.ArrayList;


public class PlanFragment extends Fragment {

    RecyclerView planRecycleView;

    ArrayList<PlanWOViewModel> planRecyclerholder;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_plan, container, false);
        planRecycleView = view.findViewById(R.id.plan_recycler_view); // ✅ Cast to RecyclerView
        planRecycleView.setLayoutManager(new LinearLayoutManager(getContext())); // ✅ Now works

        planRecyclerholder = new ArrayList<>();
        planRecyclerholder.add(new PlanWOViewModel("May", "29", "2025", "HVAC", "Asset Type", "Split Type"));
        planRecyclerholder.add(new PlanWOViewModel("Jun", "30", "2025", "Electrical", "Asset Type", "Panel Board"));
        planRecyclerholder.add(new PlanWOViewModel("Apr", "09", "2025", "Plumbing", "Asset Type", "Water Heater"));
        planRecyclerholder.add(new PlanWOViewModel("Mar", "03", "2025", "Elevator", "Asset Type", "Elevator"));
        planRecyclerholder.add(new PlanWOViewModel("Feb", "08", "2025", "HVAC", "Asset Type", "AHU"));
        planRecyclerholder.add(new PlanWOViewModel("Dec", "15", "2025", "Electrical", "Asset Type", "DB"));
        planRecyclerholder.add(new PlanWOViewModel("Aug", "16", "2025", "HVAC", "Asset Type", "Floor Mounted"));
        planRecyclerholder.add(new PlanWOViewModel("Jan", "17", "2025", "Electrical", "Asset Type", "Cassette Type"));
        planRecyclerholder.add(new PlanWOViewModel("Oct", "23", "2025", "Plumbing", "Asset Type", "RO Plant"));
        planRecyclerholder.add(new PlanWOViewModel("Sep", "23", "2025", "Electrical", "Asset Type", "DB"));
        planRecyclerholder.add(new PlanWOViewModel("May", "12", "2025", "Plumbing", "Asset Type", "Pump"));
        planRecyclerholder.add(new PlanWOViewModel("Feb", "21", "2025", "HVAC", "Asset Type", "AHU"));
        planRecyclerholder.add(new PlanWOViewModel("Mar", "24", "2025", "Plumbing", "Asset Type", "Water Pump"));
        planRecyclerholder.add(new PlanWOViewModel("Jan", "12", "2025", "Electrical", "Asset Type", "DB"));
        planRecyclerholder.add(new PlanWOViewModel("Dec", "17", "2025", "HVAC", "Asset Type", "VRV"));
        planRecyclerholder.add(new PlanWOViewModel("Apr", "26", "2025", "Plumbing", "Asset Type", "Pressure Pump"));



        PlanWORecyclerViewAdapter adapter = new PlanWORecyclerViewAdapter(planRecyclerholder);
        planRecycleView.setAdapter(adapter);

        return view;
    }
}