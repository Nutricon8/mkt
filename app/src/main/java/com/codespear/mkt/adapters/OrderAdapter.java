package com.codespear.mkt.adapters;

import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.codespear.mkt.R;
import com.codespear.mkt.data.Order;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.ViewHolder>{
    private Context context;
    private List<Order> orderList;

    public OrderAdapter(Context context, List<Order> orderList) {
        this.context = context;
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.order_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final Order order = this.orderList.get(position);

        holder.textTitle.setText(order.getTitle());
        holder.textDate.setText(order.getDate());
        holder.btnDownload.setOnClickListener(v -> {
            if(order.getDownloads() != 0) {
                download(this.context, order.getTitle().replace(" ", "_") +  order.getId(), ".zip", "Downloads" , order.getUrl().trim());
                order.setDownloads(order.getDownloads() - 1);
                holder.btnDownload.setText(String.format("Downloads (%s)", order.getDownloads()));

                if(order.getDownloads() == 0) {
                    orderList.remove(position);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imagePreview;
        TextView textTitle;
        TextView textDate;
        TextView btnDownload;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.imagePreview = itemView.findViewById(R.id.imagePreview);
            this.textTitle = itemView.findViewById(R.id.textTitle);
            this.textDate = itemView.findViewById(R.id.textDate);
            this.btnDownload = itemView.findViewById(R.id.btnDownload);
        }
    }

    public void download (Context context, String fileName, String fileExtension, String designationDirectory, String url) {
        DownloadManager downloadManager = (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
        Uri uri = Uri.parse(url);
        DownloadManager.Request request = new DownloadManager.Request(uri);
        request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
        request.setDestinationInExternalFilesDir(context, designationDirectory, fileName + fileExtension);

        assert downloadManager != null;
        downloadManager.enqueue(request);
        Toast.makeText(context, "Downloading your file", Toast.LENGTH_SHORT).show();
    }
}
