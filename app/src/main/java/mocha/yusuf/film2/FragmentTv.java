package mocha.yusuf.film2;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

public class FragmentTv extends Fragment {

    private String[] dataTitle;
    private String[] dataDescription;
    private int[] dataYear;
    private String[] dataScore;
    private TypedArray dataImage;
    private TvAdapter adapter;
    private ArrayList<Tv> tvs;

    public FragmentTv() {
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
        View view =  inflater.inflate(R.layout.fragment_fragment_tv, container, false);

        adapter = new TvAdapter(getActivity());
        RecyclerView recyclerView = view.findViewById(R.id.recyler);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(adapter);
        prepare();
        addItem();
        return view;
    }

    private void addItem() {
        tvs = new ArrayList<>();
        for (int i = 0; i < 19; i++) {
            Tv tv = new Tv();
            tv.setImage(dataImage.getResourceId(i, -1));
            tv.setTitle(dataTitle[i]);
            tv.setYear(dataYear[i]);
            tv.setScore(dataScore[i]);
            tv.setDescription(dataDescription[i]);
            tvs.add(tv);
        }
        adapter.setTvs(tvs);
    }

    private void prepare() {
        dataTitle = getResources().getStringArray(R.array.data_tv_title);
        dataDescription = getResources().getStringArray(R.array.data_tv_description);
        dataYear = getResources().getIntArray(R.array.data_tv_year);
        dataScore = getResources().getStringArray(R.array.data_tv_score);
        dataImage = getResources().obtainTypedArray(R.array.data_tv_image);
    }
}
