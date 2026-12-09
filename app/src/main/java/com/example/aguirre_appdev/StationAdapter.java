package com.example.aguirre_appdev;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.aguirre_appdev.databinding.ItemStationCardBinding;

import java.util.ArrayList;
import java.util.List;

public class StationAdapter extends RecyclerView.Adapter<StationAdapter.StationViewHolder> {

    public interface OnStationClickListener {
        void onStationClick(Workstation station);
    }

    private final List<Workstation> items = new ArrayList<>();
    private final OnStationClickListener listener;

    public StationAdapter(OnStationClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Workstation> newItems) {
        items.clear();

        if (newItems != null) {
            items.addAll(newItems);
        }

        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StationViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        ItemStationCardBinding rowBinding =
                ItemStationCardBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false
                );

        return new StationViewHolder(rowBinding);
    }

    @Override
    public void onBindViewHolder(
            @NonNull StationViewHolder holder, int position) {

        Workstation station = items.get(position);

        holder.binding.tvCardStationName.setText(
                station.getStationCode() + " · " + station.getLabRoom()
        );

        holder.binding.tvCardStatus.setText(
                "Status: " + station.getStatus()
        );

        holder.binding.tvCardNote.setText(station.getIssueNote());

        // Enhancement: color-coded workstation status
        switch (station.getStatus()) {
            case "Ready":
                holder.binding.tvCardStatus.setTextColor(
                        Color.parseColor("#4CAF50")
                );
                break;

            case "Needs Check":
                holder.binding.tvCardStatus.setTextColor(
                        Color.parseColor("#FFC107")
                );
                break;

            case "Issue Logged":
                holder.binding.tvCardStatus.setTextColor(
                        Color.parseColor("#F44336")
                );
                break;

            default:
                holder.binding.tvCardStatus.setTextColor(Color.WHITE);
                break;
        }

        holder.itemView.setOnClickListener(
                v -> listener.onStationClick(station)
        );
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class StationViewHolder extends RecyclerView.ViewHolder {

        final ItemStationCardBinding binding;

        StationViewHolder(ItemStationCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}