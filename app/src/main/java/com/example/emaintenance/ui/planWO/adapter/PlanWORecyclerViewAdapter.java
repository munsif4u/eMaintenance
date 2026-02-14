package com.example.emaintenance.ui.planWO.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.emaintenance.databinding.PlanCardWoBinding;
import com.example.emaintenance.ui.planWO.PlanWOViewModel;
import com.example.emaintenance.ui.planWO.assetDetailsActivity;

import java.util.ArrayList;

public class PlanWORecyclerViewAdapter extends RecyclerView.Adapter<PlanWORecyclerViewAdapter.PlanWoRecycleViewHolder> {
    ArrayList<PlanWOViewModel> planWoRecycleViewHolder;

    public PlanWORecyclerViewAdapter(ArrayList<PlanWOViewModel> planWoRecycleViewHolder) {
        this.planWoRecycleViewHolder = planWoRecycleViewHolder;
    }

    @NonNull
    @Override
    public PlanWoRecycleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        PlanCardWoBinding binding = PlanCardWoBinding.inflate(inflater, parent, false);
        return new PlanWoRecycleViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PlanWoRecycleViewHolder holder, int position) {
        PlanWOViewModel model = planWoRecycleViewHolder.get(position);

        holder.binding.date.setText(model.getDate());
        holder.binding.month.setText(model.getMonth());
        holder.binding.year.setText(model.getYear());
        holder.binding.woCategory.setText(model.getWo_category());
        holder.binding.assetType.setText(model.getAsset_type());
        holder.binding.assetTypeValue.setText(model.getAsset_type_value());

        holder.binding.getRoot().setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                String category = model.getWo_category();
                Intent intent = new Intent(v.getContext(), assetDetailsActivity.class);
                v.getContext().startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return planWoRecycleViewHolder.size();
    }

    static class PlanWoRecycleViewHolder extends RecyclerView.ViewHolder {
        PlanCardWoBinding binding;

        public PlanWoRecycleViewHolder(@NonNull PlanCardWoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
