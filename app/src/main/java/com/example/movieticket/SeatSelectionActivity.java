package com.example.movieticket;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SeatSelectionActivity extends AppCompatActivity {

    private RecyclerView rvSeats;
    private SeatAdapter seatAdapter;
    private List<String> seatList;
    private List<String> selectedSeats;
    private List<String> bookedSeats;
    private Button btnConfirmSeats;
    private Movie movie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seat_selection);

        rvSeats = findViewById(R.id.rvSeats);
        btnConfirmSeats = findViewById(R.id.btnConfirmSeats);

        movie = (Movie) getIntent().getSerializableExtra("movie");

        seatList = new ArrayList<>();
        bookedSeats = new ArrayList<>();
        selectedSeats = new ArrayList<>();

        // Generate 40 seats (8x5 grid)
        for (int i = 1; i <= 40; i++) {
            seatList.add("S" + i);
        }

        // Mock booked seats
        bookedSeats.add("S5");
        bookedSeats.add("S12");
        bookedSeats.add("S20");

        rvSeats.setLayoutManager(new GridLayoutManager(this, 8));
        seatAdapter = new SeatAdapter(this, seatList, bookedSeats, selected -> {
            selectedSeats = selected;
        });
        rvSeats.setAdapter(seatAdapter);

        btnConfirmSeats.setOnClickListener(v -> {
            if (selectedSeats.isEmpty()) {
                Toast.makeText(this, "Please select at least one seat", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(SeatSelectionActivity.this, BookingSummaryActivity.class);
                intent.putExtra("movie", movie);
                intent.putStringArrayListExtra("selectedSeats", new ArrayList<>(selectedSeats));
                startActivity(intent);
            }
        });
    }
}
