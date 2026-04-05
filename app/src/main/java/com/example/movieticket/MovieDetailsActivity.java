package com.example.movieticket;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MovieDetailsActivity extends AppCompatActivity {

    private ImageView ivDetailPoster;
    private TextView tvDetailTitle, tvDetailInfo, tvDetailDescription, tvCast;
    private Button btnSelectSeats;
    private Movie movie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movie_details);

        ivDetailPoster = findViewById(R.id.ivDetailPoster);
        tvDetailTitle = findViewById(R.id.tvDetailTitle);
        tvDetailInfo = findViewById(R.id.tvDetailInfo);
        tvDetailDescription = findViewById(R.id.tvDetailDescription);
        tvCast = findViewById(R.id.tvCast);
        btnSelectSeats = findViewById(R.id.btnSelectSeats);

        movie = (Movie) getIntent().getSerializableExtra("movie");

        if (movie != null) {
            tvDetailTitle.setText(movie.getTitle());
            tvDetailInfo.setText(getString(R.string.detail_info_format, movie.getRating(), movie.getDuration()));
            tvDetailDescription.setText(movie.getDescription());
            tvCast.setText(movie.getCast());
            // ivDetailPoster.setImageResource(...)
        }

        btnSelectSeats.setOnClickListener(v -> {
            Intent intent = new Intent(MovieDetailsActivity.this, SeatSelectionActivity.class);
            intent.putExtra("movie", movie);
            startActivity(intent);
        });
    }
}
