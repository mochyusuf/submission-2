package mocha.yusuf.film2;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailTv extends AppCompatActivity {

    public static final String EXTRA_TV = "extra_tv";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_tv);

        Tv tv = getIntent().getParcelableExtra(EXTRA_TV);
        TextView title = findViewById(R.id.tv_title);
        ImageView image = findViewById(R.id.tv_image);
        TextView year = findViewById(R.id.tv_year);
        TextView score = findViewById(R.id.tv_score);
        TextView description = findViewById(R.id.tv_description);

        title.setText(tv.getTitle());
        image.setImageResource(tv.getImage());
        year.setText(String.valueOf(tv.getYear()));
        score.setText(tv.getScore());
        description.setText(tv.getDescription());
    }
}
