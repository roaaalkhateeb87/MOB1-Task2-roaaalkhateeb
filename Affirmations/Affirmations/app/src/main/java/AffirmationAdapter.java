package com.example.affirmations;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.ViewHolder> {

    private final List<AffirmationItem> items;

    public AffirmationAdapter(List<AffirmationItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_affirmation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AffirmationItem item = items.get(position);
        holder.ivAffirmation.setImageResource(item.getImageResId());
        holder.tvAffirmation.setText(item.getTextResId());
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivAffirmation;
        final TextView tvAffirmation;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivAffirmation = itemView.findViewById(R.id.ivAffirmation);
            tvAffirmation = itemView.findViewById(R.id.tvAffirmation);
        }
    }
}