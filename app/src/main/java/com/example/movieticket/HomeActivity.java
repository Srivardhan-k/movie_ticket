package com.example.movieticket;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView rvMovies;
    private MovieAdapter movieAdapter;
    private List<Movie> movieList;
    private ImageButton btnHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        rvMovies = findViewById(R.id.rvMovies);
        btnHistory = findViewById(R.id.btnHistory);
        rvMovies.setLayoutManager(new LinearLayoutManager(this));

        movieList = new ArrayList<>();
        loadDummyMovies();

        movieAdapter = new MovieAdapter(this, movieList);
        rvMovies.setAdapter(movieAdapter);

        btnHistory.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, HistoryActivity.class));
        });
    }

    private void loadDummyMovies() {
        movieList.add(new Movie(1, "Oppenheimer", "9.1", "3h 0m", "The story of American scientist J. Robert Oppenheimer and his role in the development of the atomic bomb.", "Cillian Murphy, Emily Blunt", ""));
        movieList.add(new Movie(2, "Barbie", "7.5", "1h 54m", "Barbie suffers a crisis that leads her to question her world and her existence.", "Margot Robbie, Ryan Gosling", ""));
        movieList.add(new Movie(3, "Inception", "8.8", "2h 28m", "A thief who steals corporate secrets through the use of dream-sharing technology.", "Leonardo DiCaprio", ""));
        movieList.add(new Movie(4, "Spider-Man: Across the Spider-Verse", "8.9", "2h 20m", "Miles Morales catapults across the Multiverse.", "Shameik Moore", ""));
        movieList.add(new Movie(5, "The Dark Knight", "9.0", "2h 32m", "When the menace known as the Joker wreaks havoc on Gotham City.", "Christian Bale, Heath Ledger", ""));
    }
}
