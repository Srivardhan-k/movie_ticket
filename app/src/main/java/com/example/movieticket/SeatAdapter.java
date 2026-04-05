package com.example.movieticket;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SeatAdapter extends RecyclerView.Adapter<SeatAdapter.SeatViewHolder> {

    private Context context;
    private List<String> seatList;
    private List<String> selectedSeats;
    private List<String> bookedSeats;
    private OnSeatClickListener listener;

    public interface OnSeatClickListener {
        void onSeatClick(List<String> selectedSeats);
    }

    public SeatAdapter(Context context, List<String> seatList, List<String> bookedSeats, OnSeatClickListener listener) {
        this.context = context;
        this.seatList = seatList;
        this.bookedSeats = bookedSeats;
        this.selectedSeats = new ArrayList<>();
        this.listener = listener;
    }

    @NonNull
    @Override
    public SeatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_seat, parent, false);
        return new SeatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SeatViewHolder holder, int position) {
        String seatName = seatList.get(position);
        
        if (bookedSeats.contains(seatName)) {
            holder.seatView.setBackgroundResource(R.drawable.seat_booked);
            holder.seatView.setEnabled(false);
        } else if (selectedSeats.contains(seatName)) {
            holder.seatView.setBackgroundResource(R.drawable.seat_selected);
        } else {
            holder.seatView.setBackgroundResource(R.drawable.seat_available);
        }

        holder.itemView.setOnClickListener(v -> {
            if (!bookedSeats.contains(seatName)) {
                if (selectedSeats.contains(seatName)) {
                    selectedSeats.remove(seatName);
                } else {
                    selectedSeats.add(seatName);
                }
                notifyItemChanged(position);
                listener.onSeatClick(selectedSeats);
            }
        });
    }

    @Override
    public int getItemCount() {
        return seatList.size();
    }

    public static class SeatViewHolder extends RecyclerView.ViewHolder {
        View seatView;

        public SeatViewHolder(@NonNull View itemView) {
            super(itemView);
            seatView = itemView.findViewById(R.id.seatView);
        }
    }
}
