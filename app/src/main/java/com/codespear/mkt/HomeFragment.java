package com.codespear.mkt;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.codespear.mkt.adapters.GigAdapter;
import com.codespear.mkt.data.Gig;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    EditText inputSearch;
    ImageView btnSearch, btnFilter;
    TextView textFilter;

    RecyclerView recyclerView;
    GigAdapter gigAdapter;
    List<Gig> gigList;
    FirebaseFirestore db;
    LinearLayoutManager linearLayoutManager;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = FirebaseFirestore.getInstance();
        recyclerView = view.findViewById(R.id.recyclerView);
        gigList = new ArrayList<>();
        gigAdapter = new GigAdapter(getContext(), gigList);
        linearLayoutManager = new LinearLayoutManager(getContext());
        recyclerView.setLayoutManager(linearLayoutManager);


        new Handler().postDelayed(this::readFirebase, 1000);
    }

    private void readFirebase () {
        db.collection("gigs")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            Gig gig = new Gig(
                                    document.getString("image"),
                                    document.getString("title"),
                                    document.getString("ratings"),
                                    20,
                                    document.getId());
                            gigList.add(gig);
                        }
                        recyclerView.setAdapter(gigAdapter);
                    }
                });
    }
}