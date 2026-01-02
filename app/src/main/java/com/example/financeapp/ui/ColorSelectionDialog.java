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

public class ColorSelectionDialog extends DialogFragment {

    private ColorAdapter.OnColorSelectedListener listener;

    public void setListener(ColorAdapter.OnColorSelectedListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext(), R.style.Theme_FinanceApp);

        android.view.View view = getLayoutInflater().inflate(R.layout.dialog_color_selection, null);
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view_colors);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 5));

        List<String> colors = Arrays.asList(
            "#EF5350", "#EC407A", "#F48FB1",
            "#AB47BC", "#7E57C2",
            "#42A5F5", "#26C6DA", "#81D4FA",
            "#66BB6A", "#9CCC65", "#D4E157",
            "#FFCA28", "#FFA726", "#FF7043",
            "#BDBDBD", "#78909C"
        );

        ColorAdapter adapter = new ColorAdapter(colors, colorHex -> {
            if (listener != null) {
                listener.onColorSelected(colorHex);
            }
            dismiss();
        });
        recyclerView.setAdapter(adapter);

        builder.setView(view);
        return builder.create();
    }
}
