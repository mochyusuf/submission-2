package mocha.yusuf.film2;

import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;

import java.util.ArrayList;

public class FragmentMovie extends Fragment {

    private String[] dataTitle;
    private String[] dataDescription;
    private int[] dataYear;
    private String[] dataScore;
    private TypedArray dataImage;
    private MovieAdapter adapter;
    private ArrayList<Movie> movies;

    public FragmentMovie() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view =  inflater.inflate(R.layout.fragment_fragment_movie, container, false);
        adapter = new MovieAdapter(getActivity());
        RecyclerView recyclerView = view.findViewById(R.id.recyler);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(adapter);
        prepare();
        addItem();
        return view;
    }

    private void addItem() {
        movies = new ArrayList<>();
        for (int i = 0; i < 19; i++) {
            Movie movie = new Movie();
            movie.setImage(dataImage.getResourceId(i, -1));
            movie.setTitle(dataTitle[i]);
            movie.setYear(dataYear[i]);
            movie.setScore(dataScore[i]);
            movie.setDescription(dataDescription[i]);
            movies.add(movie);
        }
        adapter.setMovies(movies);
    }

    private void prepare() {
        dataTitle = getResources().getStringArray(R.array.data_title);
        dataDescription = getResources().getStringArray(R.array.data_description);
        dataYear = getResources().getIntArray(R.array.data_year);
        dataScore = getResources().getStringArray(R.array.data_score);
        dataImage = getResources().obtainTypedArray(R.array.data_image);
    }
}
