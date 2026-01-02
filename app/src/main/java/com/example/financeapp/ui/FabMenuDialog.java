package com.example.financeapp.ui;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.financeapp.R;
import com.example.financeapp.ui.transfer.TransferActivity;

public class FabMenuDialog extends DialogFragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_fab_menu, container, false);

        view.findViewById(R.id.option_transfer).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), TransferActivity.class));
            dismiss();
        });

        view.findViewById(R.id.option_income).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), AddTransactionActivity.class).putExtra("type", "INCOME"));
            dismiss();
        });

        view.findViewById(R.id.option_expense).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), AddTransactionActivity.class).putExtra("type", "EXPENSE"));
            dismiss();
        });

        view.findViewById(R.id.btn_close).setOnClickListener(v -> dismiss());

        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#99000000"))); // Dim background
            }
        }
    }
}
