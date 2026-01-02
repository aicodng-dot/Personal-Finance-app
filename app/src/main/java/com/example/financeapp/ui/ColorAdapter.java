package com.example.financeapp.ui;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.financeapp.R;

import java.util.List;

public class ColorAdapter extends RecyclerView.Adapter<ColorAdapter.ColorViewHolder> {

    private final List<String> colorHexes;
    private final OnColorSelectedListener listener;

    public interface OnColorSelectedListener {
        void onColorSelected(String colorHex);
    }

    public ColorAdapter(List<String> colorHexes, OnColorSelectedListener listener) {
        this.colorHexes = colorHexes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ColorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_color, parent, false);
        return new ColorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ColorViewHolder holder, int position) {
        String colorHex = colorHexes.get(position);
        holder.bind(colorHex);
    }

    @Override
    public int getItemCount() {
        return colorHexes.size();
    }

    class ColorViewHolder extends RecyclerView.ViewHolder {
        View colorView;

        ColorViewHolder(@NonNull View itemView) {
            super(itemView);
            colorView = itemView.findViewById(R.id.view_color_item);
        }

        void bind(String colorHex) {
            try {
                int color = Color.parseColor(colorHex);
                colorView.setBackgroundTintList(ColorStateList.valueOf(color));
            } catch (IllegalArgumentException e) {
                // Ignore
            }
            itemView.setOnClickListener(v -> listener.onColorSelected(colorHex));
        }
    }
}
