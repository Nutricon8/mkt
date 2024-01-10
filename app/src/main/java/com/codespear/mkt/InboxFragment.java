package com.codespear.mkt;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.codespear.mkt.adapters.InboxAdapter;
import com.codespear.mkt.data.Inbox;

import java.util.List;

public class InboxFragment extends Fragment {
    TextView textTitle;
    RecyclerView recyclerView;

    List<Inbox> inboxes;
    InboxAdapter inboxAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_inbox, container, false);
    }

    @SuppressLint("NotifyDataSetChanged")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        textTitle = view.findViewById(R.id.textTitle);
        recyclerView = view.findViewById(R.id.recyclerView);
        inboxAdapter = new InboxAdapter(inboxes);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(inboxAdapter);

        new Handler().postDelayed(() -> {
            Inbox inbox = new Inbox("Title", "Description", "11/12/2023", "id", false);
            inboxes.add(inbox);
            inboxAdapter.notifyDataSetChanged();
            textTitle.setText(String.format("(%s) New Messages", inboxes.size()));
        }, 1000);
    }
}