package com.example.financeapp.ui;

import android.app.Dialog;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.financeapp.R;
import com.google.android.material.textfield.TextInputEditText;

public class AddCategoryDialog extends DialogFragment {

    private CategoryViewModel viewModel;
    private ImageView imgPreview;
    private ImageView imgSetIconIndicator;
    private View viewSetColorIndicator;
    private TextInputEditText editName;

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        return dialog;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull android.view.LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_add_category, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Use requireParentFragment() to share the ViewModel with CategoryFragment
        viewModel = new ViewModelProvider(requireParentFragment()).get(CategoryViewModel.class);

        // Initialize Draft State
        viewModel.resetDraft();

        imgPreview = view.findViewById(R.id.img_preview_icon);
        imgSetIconIndicator = view.findViewById(R.id.img_set_icon_indicator);
        viewSetColorIndicator = view.findViewById(R.id.view_set_color_indicator);
        editName = view.findViewById(R.id.edit_category_name);
        View rowSetIcon = view.findViewById(R.id.row_set_icon);
        View rowSetColor = view.findViewById(R.id.row_set_color);
        Button btnCancel = view.findViewById(R.id.btn_cancel);
        Button btnSave = view.findViewById(R.id.btn_save);

        // Bind Data
        viewModel.getDraftCategory().observe(getViewLifecycleOwner(), draft -> {
            if (draft != null) {
                imgPreview.setImageResource(draft.iconResId);
                imgSetIconIndicator.setImageResource(draft.iconResId);

                try {
                    int color = Color.parseColor(draft.colorHex);
                    imgPreview.setBackgroundTintList(ColorStateList.valueOf(color));
                    viewSetColorIndicator.setBackgroundTintList(ColorStateList.valueOf(color));
                } catch (Exception e) {
                    // Ignore
                }
            }
        });

        // Listeners
        editName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.updateDraftName(s.toString());
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        rowSetIcon.setOnClickListener(v -> {
            IconSelectionDialog dialog = new IconSelectionDialog();
            dialog.setListener(iconResId -> viewModel.updateDraftIcon(iconResId));
            dialog.show(getChildFragmentManager(), "IconSelection");
        });

        rowSetColor.setOnClickListener(v -> {
            ColorSelectionDialog dialog = new ColorSelectionDialog();
            dialog.setListener(colorHex -> viewModel.updateDraftColor(colorHex));
            dialog.show(getChildFragmentManager(), "ColorSelection");
        });

        btnCancel.setOnClickListener(v -> dismiss());

        btnSave.setOnClickListener(v -> {
            viewModel.saveDraftCategory();
            dismiss();
        });
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            // Ensure transparent background so the XML background is used
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }
    }
}
