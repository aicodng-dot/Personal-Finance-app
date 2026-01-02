package com.example.financeapp.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.financeapp.R;
import com.example.financeapp.data.Category;

import java.util.ArrayList;
import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private List<Category> categories = new ArrayList<>();
    private final OnDeleteClickListener deleteClickListener;

    public interface OnDeleteClickListener {
        void onDeleteClick(Category category);
    }

    public CategoryAdapter(OnDeleteClickListener deleteClickListener) {
        this.deleteClickListener = deleteClickListener;
    }

    public void setCategories(List<Category> categories) {
        this.categories = categories;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        Category category = categories.get(position);
        holder.bind(category);
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    class CategoryViewHolder extends RecyclerView.ViewHolder {
        private final TextView textName;
        private final ImageView iconCategory;
        private final ImageView btnDelete;

        public CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            textName = itemView.findViewById(R.id.text_category_name);
            iconCategory = itemView.findViewById(R.id.icon_category);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }

        public void bind(Category category) {
            textName.setText(category.name);

            // Set icon based on iconName (simplified mapping for now)
            int iconResId = getIconResId(itemView.getContext(), category.iconName);
            iconCategory.setImageResource(iconResId);

            // Set background tint if colorHex is present
            if (category.colorHex != null && !category.colorHex.isEmpty()) {
                try {
                    int color = Color.parseColor(category.colorHex);
                    iconCategory.setBackgroundTintList(ColorStateList.valueOf(color));
                } catch (IllegalArgumentException e) {
                    // Fallback or ignore
                }
            }

            btnDelete.setOnClickListener(v -> deleteClickListener.onDeleteClick(category));
        }

        private int getIconResId(Context context, String iconName) {
            // First try to look up by resource name dynamically
            int resId = context.getResources().getIdentifier(iconName, "drawable", context.getPackageName());
            if (resId != 0) return resId;

            // Fallback to "ic_" + iconName
            resId = context.getResources().getIdentifier("ic_" + iconName, "drawable", context.getPackageName());
            if (resId != 0) return resId;

            // Fallback to switch-case for known defaults or when dynamic lookup fails (e.g. preview)
            switch (iconName) {
                case "salary": return R.drawable.ic_salary;
                case "investments": return R.drawable.ic_business_center;
                case "food": return R.drawable.ic_restaurant;
                case "bills": return R.drawable.ic_receipt;
                case "transport": return R.drawable.ic_directions_bus;
                case "shopping": return R.drawable.ic_shopping_cart;
                case "education": return R.drawable.ic_school;
                case "rent": return R.drawable.ic_home;
                case "travel": return R.drawable.ic_card_travel;
                case "rent_income": return R.drawable.ic_rent_income;
                case "gifts_income": return R.drawable.ic_gifts_income;
                case "dividend": return R.drawable.ic_dividend;
                case "purchases": return R.drawable.ic_purchases;
                case "gifts_expense": return R.drawable.ic_gifts_expense;
                default: return R.drawable.ic_category;
            }
        }
    }
}
