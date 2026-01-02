package com.example.financeapp.ui;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.financeapp.R;
import com.example.financeapp.data.Account;
import com.example.financeapp.data.Category;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class AddTransactionActivity extends AppCompatActivity {

    private AddTransactionViewModel viewModel;

    private TextView titleTransaction;
    private ImageView iconAmountIndicator;
    private EditText editAmount;
    private TextView textAccount;
    private TextView textCategory;
    private EditText editDetails;
    private TextView textDate;

    private String type = "INCOME"; // Default
    private long selectedDate;
    private Account selectedAccount;
    private Category selectedCategory;

    private List<Account> accountList;
    private List<Category> categoryList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        viewModel = new ViewModelProvider(this).get(AddTransactionViewModel.class);

        // Get type from Intent
        if (getIntent().hasExtra("type")) {
            type = getIntent().getStringExtra("type");
        }

        initViews();
        setupUI();
        observeViewModel();
    }

    private void initViews() {
        titleTransaction = findViewById(R.id.title_transaction);
        iconAmountIndicator = findViewById(R.id.icon_amount_indicator);
        editAmount = findViewById(R.id.edit_amount);
        textAccount = findViewById(R.id.text_account);
        textCategory = findViewById(R.id.text_category);
        editDetails = findViewById(R.id.edit_details);
        textDate = findViewById(R.id.text_date);

        findViewById(R.id.btn_cancel).setOnClickListener(v -> finish());
        findViewById(R.id.btn_save).setOnClickListener(v -> saveTransaction());

        findViewById(R.id.container_account).setOnClickListener(v -> showAccountDialog());
        findViewById(R.id.container_category).setOnClickListener(v -> showCategoryDialog());

        // Listen to clicks on the date container (the parent of textDate)
        if (textDate.getParent() instanceof android.view.View) {
            ((android.view.View) textDate.getParent()).setOnClickListener(v -> showDatePicker());
        }
    }

    private void setupUI() {
        selectedDate = System.currentTimeMillis();
        updateDateDisplay();

        if ("EXPENSE".equals(type)) {
            titleTransaction.setText("Expense");
            titleTransaction.setTextColor(ContextCompat.getColor(this, R.color.expense_red));
            iconAmountIndicator.setImageResource(R.drawable.ic_down_arrow);
            iconAmountIndicator.setColorFilter(ContextCompat.getColor(this, R.color.expense_red));
        } else {
            titleTransaction.setText("Income");
            titleTransaction.setTextColor(ContextCompat.getColor(this, R.color.income_green));
            iconAmountIndicator.setImageResource(R.drawable.ic_up_arrow);
            iconAmountIndicator.setColorFilter(ContextCompat.getColor(this, R.color.income_green));
        }
    }

    private void observeViewModel() {
        viewModel.getAccounts().observe(this, accounts -> {
            accountList = accounts;
            if (selectedAccount == null && accounts != null && !accounts.isEmpty()) {
                selectedAccount = accounts.get(0);
                textAccount.setText(selectedAccount.name);
            }
        });

        viewModel.getCategories("INCOME".equals(type)).observe(this, categories -> {
            categoryList = categories;
            if (categoryList == null || categoryList.isEmpty()) {
                textCategory.setText("No categories");
            }
        });
    }

    private void showAccountDialog() {
        if (accountList == null || accountList.isEmpty()) return;

        String[] names = new String[accountList.size()];
        for(int i=0; i<accountList.size(); i++) names[i] = accountList.get(i).name;

        new AlertDialog.Builder(this)
            .setTitle("Select Account")
            .setItems(names, (dialog, which) -> {
                selectedAccount = accountList.get(which);
                textAccount.setText(selectedAccount.name);
            })
            .show();
    }

    private void showCategoryDialog() {
        if (categoryList == null || categoryList.isEmpty()) return;

        String[] names = new String[categoryList.size()];
        for(int i=0; i<categoryList.size(); i++) names[i] = categoryList.get(i).name;

        new AlertDialog.Builder(this)
            .setTitle("Select Category")
            .setItems(names, (dialog, which) -> {
                selectedCategory = categoryList.get(which);
                textCategory.setText(selectedCategory.name);
            })
            .show();
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(selectedDate);

        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            Calendar c = Calendar.getInstance();
            c.set(year, month, dayOfMonth);
            selectedDate = c.getTimeInMillis();
            updateDateDisplay();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void updateDateDisplay() {
        textDate.setText(new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(selectedDate));
    }

    private void saveTransaction() {
        if (selectedAccount == null) {
            Toast.makeText(this, "Select an account", Toast.LENGTH_SHORT).show();
            return;
        }

        String amountStr = editAmount.getText().toString();
        if (amountStr.isEmpty()) {
            editAmount.setError("Required");
            return;
        }

        double amount = Double.parseDouble(amountStr);
        String title = editDetails.getText().toString();

        viewModel.saveTransaction(title, amount, type, selectedDate, selectedAccount, selectedCategory);
        finish();
    }
}
