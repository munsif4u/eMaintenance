package com.example.emaintenance.ui.home;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.example.emaintenance.ui.home.adapter.HomeRecyclerViewAdapter;
import com.example.emaintenance.utils.FilterBottomSheet;
import com.example.emaintenance.R;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    RecyclerView recycleView;
    ArrayList<HomeViewModel> homeRecyclerholder;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recycleView = view.findViewById(R.id.home_recycler_view);
        recycleView.setLayoutManager(new LinearLayoutManager(getContext()));

        // ✔️ CREATE LIST FIRST (important)
        homeRecyclerholder = new ArrayList<>();

        // ✔️ ADD ITEMS
        homeRecyclerholder.add(new HomeViewModel("Medium", "02:00 PM",
                "Close", "HVAC", "High Cooling Issue in the office.",
                "Munsif Khan", "Admin", "1st Floor"));

        homeRecyclerholder.add(new HomeViewModel("Medium", "03:30 PM", "In Progress", "Plumbing",
                "Water leakage in the restroom.", "Sara Khan", "Facilities", "Ground Floor"));

        homeRecyclerholder.add(new HomeViewModel("High", "10:00 AM", "Open", "Electrical",
                "Power outage in the server room.", "Ali Ahmed", "IT", "2nd Floor"));

        homeRecyclerholder.add(new HomeViewModel("Low", "08:45 AM", "Closed", "Carpentry",
                "Broken desk in the conference room.", "John Doe", "Admin", "3rd Floor"));

        homeRecyclerholder.add(new HomeViewModel("High", "01:15 PM", "Open", "HVAC",
                "AC not working in the executive office.", "Fatima Ali", "Operations", "5th Floor"));

        homeRecyclerholder.add(new HomeViewModel("Medium", "09:00 AM", "In Progress", "Security",
                "CCTV camera malfunction in the lobby.", "Ahmed Raza", "Security", "12th Floo"));

        homeRecyclerholder.add(new HomeViewModel("Low", "04:50 PM", "Closed", "Cleaning",
                "Spill in the cafeteria.", "Ayesha Malik", "Housekeeping", "13th Floor"));

        homeRecyclerholder.add(new HomeViewModel("High", "11:30 AM", "Open", "IT",
                "Network connectivity issues in the finance department.", "Usman Khan", "IT", "4th Floor"));

        homeRecyclerholder.add(new HomeViewModel("Medium", "02:45 PM", "In Progress", "Electrical",
                "Flickering lights in the hallway.", "Zainab Ahmed", "Facilities", "1st Floor"));

        homeRecyclerholder.add(new HomeViewModel("Low", "10:00 AM", "Closed", "Plumbing",
                "Clogged sink in the pantry.", "Bilal Hassan", "Maintenance", "10th Floor"));

        // ✔️ SET ADAPTER AFTER LIST IS READY
        recycleView.setAdapter(new HomeRecyclerViewAdapter(homeRecyclerholder));

        // ✔️ FILTER BUTTON
        ImageView ivFilter = view.findViewById(R.id.filterIcon);
        ivFilter.setOnClickListener(v -> {
            FilterBottomSheet bottomSheet = new FilterBottomSheet();
            bottomSheet.show(getParentFragmentManager(), "FilterBottomSheet");
        });

        return view;
    }
}
