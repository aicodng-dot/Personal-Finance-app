package com.example.financeapp.ui;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.financeapp.R;

import java.util.Arrays;
import java.util.List;

public class IconSelectionDialog extends DialogFragment {

    private IconAdapter.OnIconSelectedListener listener;

    public void setListener(IconAdapter.OnIconSelectedListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext(), R.style.Theme_FinanceApp);

        android.view.View view = getLayoutInflater().inflate(R.layout.dialog_icon_selection, null);
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view_icons);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 5));

        List<Integer> icons = Arrays.asList(
            R.drawable.ic_coffee, R.drawable.ic_restaurant, R.drawable.ic_local_dining, R.drawable.ic_fastfood, R.drawable.ic_icecream, R.drawable.ic_local_bar,
            R.drawable.ic_lightbulb, R.drawable.ic_water_drop, R.drawable.ic_flame, R.drawable.ic_phone, R.drawable.ic_router, R.drawable.ic_power,
            R.drawable.ic_bus, R.drawable.ic_directions_car, R.drawable.ic_train, R.drawable.ic_local_shipping, R.drawable.ic_motorcycle, R.drawable.ic_flight, R.drawable.ic_luggage,
            R.drawable.ic_shopping_cart, R.drawable.ic_shopping_basket, R.drawable.ic_shopping_bag, R.drawable.ic_store, R.drawable.ic_redeem, R.drawable.ic_cake, R.drawable.ic_pets,
            R.drawable.ic_tv, R.drawable.ic_music_note, R.drawable.ic_movie, R.drawable.ic_headset, R.drawable.ic_subscriptions, R.drawable.ic_facebook, R.drawable.ic_instagram, R.drawable.ic_tiktok,
            R.drawable.ic_account_balance, R.drawable.ic_payments, R.drawable.ic_trending_up, R.drawable.ic_work, R.drawable.ic_school
        );

        IconAdapter adapter = new IconAdapter(icons, iconResId -> {
            if (listener != null) {
                listener.onIconSelected(iconResId);
            }
            dismiss();
        });
        recyclerView.setAdapter(adapter);

        builder.setView(view);
        return builder.create();
    }
}
