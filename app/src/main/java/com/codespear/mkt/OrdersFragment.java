package com.codespear.mkt;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.codespear.mkt.adapters.OrderAdapter;
import com.codespear.mkt.data.Order;

import java.util.List;

public class OrdersFragment extends Fragment {
    RecyclerView recyclerView;

    List<Order> orderList;
    OrderAdapter ordersAdapter;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_orders, container, false);
    }

    @SuppressLint("NotifyDataSetChanged")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.recyclerView);
        ordersAdapter = new OrderAdapter(getContext(), orderList);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(ordersAdapter);

        new Handler().postDelayed(() -> {
            Order order = new Order("image_url", "title", "11/12/2023", "url", 3, "id");
            orderList.add(order);
            ordersAdapter.notifyDataSetChanged();
        }, 1000);
    }
}