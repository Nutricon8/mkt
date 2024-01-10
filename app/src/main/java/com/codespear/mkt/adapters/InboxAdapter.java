package com.codespear.mkt.adapters;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.codespear.mkt.R;
import com.codespear.mkt.data.Inbox;

import java.util.List;

public class InboxAdapter extends RecyclerView.Adapter<InboxAdapter.ViewHolder>{
    private final List<Inbox> inboxes;

    public InboxAdapter(List<Inbox> list) {
        this.inboxes = list;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inbox_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final Inbox inbox = this.inboxes.get(position);

        holder.textTitle.setText(inbox.getTitle());
        holder.textDuration.setText(inbox.getDate());

        if(!inbox.getRead()) {
            holder.textStatus.setText(R.string.unread);
        } else {
            holder.textStatus.setText(R.string.read);
            holder.textTitle.setTextSize(14);
        }
    }

    @Override
    public int getItemCount() {
        return 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imagePreview;
        TextView textTitle;
        TextView textStatus;
        TextView textDuration;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.imagePreview = itemView.findViewById(R.id.imagePreview);
            this.textTitle = itemView.findViewById(R.id.textTitle);
            this.textStatus = itemView.findViewById(R.id.textStatus);
            this.textDuration = itemView.findViewById(R.id.textDuration);
        }
    }
}
