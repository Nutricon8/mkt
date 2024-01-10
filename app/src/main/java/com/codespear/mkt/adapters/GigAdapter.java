package com.codespear.mkt.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.codespear.mkt.GigActivity;
import com.codespear.mkt.R;
import com.codespear.mkt.data.Gig;

import java.util.List;

public class GigAdapter  extends RecyclerView.Adapter<GigAdapter.ViewHolder>{

    private final List<Gig> gigs;
    private final Context context;

    public GigAdapter(Context context, List<Gig> list) {
        this.context = context;
        this.gigs= list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.gig_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final Gig gig = this.gigs.get(position);

        holder.textTitle.setText(gig.getTitle());
        holder.textRatings.setText(gig.getRatings());
        holder.textPrice.setText(gig.getPrice());

        holder.btnOpen.setOnClickListener(v -> {
            Intent intent = new Intent(this.context, GigActivity.class);
            intent.putExtra("id", gig.getId());
            context.startActivity(intent);
        });

        holder.btnCart.setOnClickListener(v -> {
            Intent intent = new Intent(this.context, GigActivity.class);
            intent.putExtra("id", gig.getId());
            context.startActivity(intent);
        });

        holder.btnShare.setOnClickListener(v -> {
            Intent sendIntent = new Intent();
            sendIntent.setAction(Intent.ACTION_SEND);
            sendIntent.putExtra(Intent.EXTRA_SUBJECT, "mkt");
            String shareMessage = "\nLet me recommend you this application\n\n";
            shareMessage = shareMessage + "https://play.google.com/store/apps/details?id=" + this.context.getPackageName() + "\n\n";
            sendIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            sendIntent.setType("text/plain");
            Intent shareIntent = Intent.createChooser(sendIntent, null);
            context.startActivity(shareIntent);
        });
    }

    @Override
    public int getItemCount() {
        return 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imagePreview;
        TextView textTitle;
        TextView textRatings;
        TextView textPrice;
        ImageView btnOpen, btnCart, btnBookmark, btnShare;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.imagePreview = itemView.findViewById(R.id.imagePreview);
            this.textTitle = itemView.findViewById(R.id.textTitle);
            this.textRatings = itemView.findViewById(R.id.textRatings);
            this.textPrice = itemView.findViewById(R.id.textPrice);
            this.btnOpen = itemView.findViewById(R.id.btnOpen);
            this.btnCart = itemView.findViewById(R.id.btnCart);
            this.btnBookmark = imagePreview.findViewById(R.id.btnBookmark);
            this.btnShare = itemView.findViewById(R.id.btnShare);
        }
    }
}
