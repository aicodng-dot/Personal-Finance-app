package com.example.financeapp.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.financeapp.R;
import com.example.financeapp.data.Account;

import java.util.ArrayList;
import java.util.List;

public class AccountAdapter extends RecyclerView.Adapter<AccountAdapter.AccountViewHolder> {

    private List<Account> accounts = new ArrayList<>();
    private final OnAccountUpdateListener listener;

    public interface OnAccountUpdateListener {
        void onUpdate(Account account);
    }

    public AccountAdapter(OnAccountUpdateListener listener) {
        this.listener = listener;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
        notifyDataSetChanged();
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    @NonNull
    @Override
    public AccountViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_account, parent, false);
        return new AccountViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AccountViewHolder holder, int position) {
        holder.bind(accounts.get(position));
    }

    @Override
    public int getItemCount() {
        return accounts.size();
    }

    class AccountViewHolder extends RecyclerView.ViewHolder {
        TextView name, type;
        EditText balance;
        ImageView icon;

        AccountViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.text_account_name);
            type = itemView.findViewById(R.id.text_account_type);
            balance = itemView.findViewById(R.id.edit_balance);
            icon = itemView.findViewById(R.id.icon_account);
        }

        void bind(Account account) {
            name.setText(account.name);
            type.setText(account.type);
            // Format with 2 decimal places
            balance.setText(String.format(java.util.Locale.US, "$%,.2f", account.balance));
            if (account.iconResId != 0) {
                icon.setImageResource(account.iconResId);
            }

            // Disable direct editing
            balance.setFocusable(false);
            balance.setClickable(false);
            balance.setInputType(android.text.InputType.TYPE_NULL);
            balance.setBackground(null);

            itemView.setOnClickListener(v -> showEditDialog(account));
        }

        private void showEditDialog(Account account) {
            android.view.View dialogView = android.view.LayoutInflater.from(itemView.getContext())
                    .inflate(R.layout.dialog_update_balance, null);

            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(itemView.getContext());
            builder.setView(dialogView);

            android.app.AlertDialog dialog = builder.create();
            // Make background transparent to show custom rounded corners
            if (dialog.getWindow() != null) {
                dialog.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT));
            }

            EditText input = dialogView.findViewById(R.id.edit_update_balance);
            input.setText(String.format(java.util.Locale.US, "%.2f", account.balance));

            dialogView.findViewById(R.id.btn_save).setOnClickListener(v -> {
                try {
                    String valueStr = input.getText().toString();
                    if (!valueStr.isEmpty()) {
                        double newBalance = Double.parseDouble(valueStr);
                        // Update local object
                        account.balance = newBalance;
                        // Update UI immediately for this item
                        bind(account);
                        // Trigger callback to save and update total
                        listener.onUpdate(account);
                    }
                } catch (NumberFormatException e) {
                    // Invalid input, ignore
                }
                dialog.dismiss();
            });

            dialogView.findViewById(R.id.btn_cancel).setOnClickListener(v -> dialog.dismiss());

            dialogView.findViewById(R.id.btn_remove).setOnClickListener(v -> {
                // Remove logic placeholder
                dialog.dismiss();
            });

            dialog.show();
        }
    }
}
