package mocha.yusuf.film2;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailMovie extends AppCompatActivity {

    public static final String EXTRA_MOVIE = "extra_movie";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_movie);

        Movie movie = getIntent().getParcelableExtra(EXTRA_MOVIE);
        TextView title = findViewById(R.id.movie_title);
        ImageView image = findViewById(R.id.movie_image);
        TextView year = findViewById(R.id.movie_year);
        TextView score = findViewById(R.id.movie_score);
        TextView description = findViewById(R.id.movie_description);

        title.setText(movie.getTitle());
        image.setImageResource(movie.getImage());
        year.setText(String.valueOf(movie.getYear()));
        score.setText(movie.getScore());
        description.setText(movie.getDescription());
    }
}
