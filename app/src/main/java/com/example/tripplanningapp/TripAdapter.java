package com.example.tripplanningapp;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripViewHolder> {

    public interface OnTripClickListener {
        void onTripClick(TripItem item);
        void onTripLongClick(TripItem item);
    }

    private ArrayList<TripItem> trips;
    private OnTripClickListener listener;

    public TripAdapter(ArrayList<TripItem> trips, OnTripClickListener listener) {
        this.trips = trips;
        this.listener = listener;
    }

    public void updateList(ArrayList<TripItem> newList) {
        this.trips = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_trip, parent, false);
        return new TripViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        TripItem item = trips.get(position);
        holder.bind(item, listener);
    }

    @Override
    public int getItemCount() {
        return trips.size();
    }

    static class TripViewHolder extends RecyclerView.ViewHolder {

        TextView txtTitle, txtDestination, txtDate, txtType, txtFlags;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtDestination = itemView.findViewById(R.id.txtDestination);
            txtDate = itemView.findViewById(R.id.txtDate);
            txtType = itemView.findViewById(R.id.txtType);
            txtFlags = itemView.findViewById(R.id.txtFlags);
        }

        public void bind(TripItem item, OnTripClickListener listener) {
            txtTitle.setText(item.getTitle());
            txtDestination.setText("Destination: " + item.getDestination());
            txtDate.setText("Date: " + item.getDate());
            txtType.setText("Type: " + item.getTripType());

            String flags = "";
            if (item.isImportant()) flags += "Important  ";
            if (item.isRequiresVisa()) flags += "Visa required";
            txtFlags.setText(flags);

            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onTripClick(item);
            });

            itemView.setOnLongClickListener(v -> {
                if (listener != null) listener.onTripLongClick(item);
                return true;
            });
        }
    }
}
