package com.example.movieticket;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {

    private Context context;
    private Cursor cursor;

    public HistoryAdapter(Context context, Cursor cursor) {
        this.context = context;
        this.cursor = cursor;
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_history, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        if (cursor.moveToPosition(position)) {
            String movie = cursor.getString(cursor.getColumnIndexOrThrow("movie_title"));
            String seats = cursor.getString(cursor.getColumnIndexOrThrow("seats"));
            String price = cursor.getString(cursor.getColumnIndexOrThrow("total_price"));

            holder.tvMovie.setText(movie);
            holder.tvSeats.setText(context.getString(R.string.seats_format, seats));
            holder.tvPrice.setText(price);
        }
    }

    @Override
    public int getItemCount() {
        return cursor != null ? cursor.getCount() : 0;
    }

    public static class HistoryViewHolder extends RecyclerView.ViewHolder {
        TextView tvMovie, tvSeats, tvPrice;

        public HistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMovie = itemView.findViewById(R.id.tvHistoryMovie);
            tvSeats = itemView.findViewById(R.id.tvHistorySeats);
            tvPrice = itemView.findViewById(R.id.tvHistoryPrice);
        }
    }
}
