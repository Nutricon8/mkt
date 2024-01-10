package com.codespear.mkt;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

public class AccountFragment extends Fragment {

    ImageView btnInbox, imageProfile;
    TextView textUsername, textBalance, btnOffer, btnProfile,
            btnTopup, btnPreference, btnSupport, btnLogout;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_account, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        btnOffer = view.findViewById(R.id.btnOffer);
        btnProfile = view.findViewById(R.id.btnProfile);

        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), ProfileActivity.class);
            startActivity(intent);
        });

        btnOffer.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), GigActivity.class);
            startActivity(intent);
        });


    }
}