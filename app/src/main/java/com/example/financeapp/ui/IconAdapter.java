package com.example.financeapp.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.financeapp.R;

import java.util.List;

public class IconAdapter extends RecyclerView.Adapter<IconAdapter.IconViewHolder> {

    private final List<Integer> iconResIds;
    private final OnIconSelectedListener listener;

    public interface OnIconSelectedListener {
        void onIconSelected(int iconResId);
    }

    public IconAdapter(List<Integer> iconResIds, OnIconSelectedListener listener) {
        this.iconResIds = iconResIds;
        this.listener = listener;
    }

    @NonNull
    @Override
    public IconViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_icon, parent, false);
        return new IconViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull IconViewHolder holder, int position) {
        int iconResId = iconResIds.get(position);
        holder.bind(iconResId);
    }

    @Override
    public int getItemCount() {
        return iconResIds.size();
    }

    class IconViewHolder extends RecyclerView.ViewHolder {
        ImageView iconView;

        IconViewHolder(@NonNull View itemView) {
            super(itemView);
            iconView = itemView.findViewById(R.id.img_icon_item);
        }

        void bind(int iconResId) {
            iconView.setImageResource(iconResId);
            itemView.setOnClickListener(v -> listener.onIconSelected(iconResId));
        }
    }
}
