package com.example.emaintenance.ui.home.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.emaintenance.databinding.HomeCardWoBinding;
import com.example.emaintenance.ui.home.HomeViewModel;
import com.example.emaintenance.ui.home.HomeWODetailsActivity;

import java.util.ArrayList;

public class HomeRecyclerViewAdapter extends RecyclerView.Adapter<HomeRecyclerViewAdapter.HomeRecyclerViewHolder> {

    ArrayList<HomeViewModel> homeRecyclerholder;

    public HomeRecyclerViewAdapter(ArrayList<HomeViewModel> homeRecyclerholder) {
        this.homeRecyclerholder = homeRecyclerholder;
    }

    @NonNull
    @Override
    public HomeRecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        HomeCardWoBinding binding = HomeCardWoBinding.inflate(inflater, parent, false);
        return new HomeRecyclerViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull HomeRecyclerViewHolder holder, int position) {
        HomeViewModel model = homeRecyclerholder.get(position);

        holder.binding.woPriority.setText(model.getWo_priority());
        holder.binding.woTime.setText(model.getWo_time());
        holder.binding.woStatus.setText(model.getWo_status());
        holder.binding.woCategory.setText(model.getWo_category());
        holder.binding.woDescription.setText(model.getWo_description());
        holder.binding.woStatus.setText(model.getUser());
        holder.binding.departmentName.setText(model.getDepartment());
        holder.binding.floorName.setText(model.getFloor());

        holder.binding.getRoot().setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                String category = model.getWo_category();
                Intent intent = new Intent(v.getContext(), HomeWODetailsActivity.class);
                v.getContext().startActivity(intent);
                Toast.makeText(v.getContext(), "Clicked: " + category, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return homeRecyclerholder.size();
    }

    static class HomeRecyclerViewHolder extends RecyclerView.ViewHolder {
        HomeCardWoBinding binding;

        public HomeRecyclerViewHolder(@NonNull HomeCardWoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
