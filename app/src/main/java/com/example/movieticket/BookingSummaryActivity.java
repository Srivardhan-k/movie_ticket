package com.example.movieticket;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class BookingSummaryActivity extends AppCompatActivity {

    private TextView tvSummaryMovie, tvSummarySeats, tvTotalPrice;
    private Button btnPay;
    private Movie movie;
    private ArrayList<String> selectedSeats;
    private double pricePerSeat = 10.0;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_summary);

        dbHelper = new DatabaseHelper(this);
        tvSummaryMovie = findViewById(R.id.tvSummaryMovie);
        tvSummarySeats = findViewById(R.id.tvSummarySeats);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        btnPay = findViewById(R.id.btnPay);

        movie = (Movie) getIntent().getSerializableExtra("movie");
        selectedSeats = getIntent().getStringArrayListExtra("selectedSeats");

        if (movie != null && selectedSeats != null) {
            tvSummaryMovie.setText(movie.getTitle());
            tvSummarySeats.setText(getString(R.string.seats_format, String.join(", ", selectedSeats)));
            double total = selectedSeats.size() * pricePerSeat;
            tvTotalPrice.setText(getString(R.string.price_format, total));
        }

        btnPay.setOnClickListener(v -> {
            SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            String email = prefs.getString("email", "");
            
            dbHelper.addBooking(movie.getTitle(), String.join(", ", selectedSeats), tvTotalPrice.getText().toString(), email);
            
            Toast.makeText(this, "Payment Successful! Tickets Booked.", Toast.LENGTH_LONG).show();
            Intent intent = new Intent(BookingSummaryActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }
}
