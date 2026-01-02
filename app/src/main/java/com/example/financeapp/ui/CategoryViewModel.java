package com.example.financeapp.ui;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import com.example.financeapp.R;
import com.example.financeapp.data.Category;
import com.example.financeapp.data.FinanceRepository;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;

@HiltViewModel
public class CategoryViewModel extends ViewModel {

    private final FinanceRepository repository;
    private final Context context;
    private final MutableLiveData<Boolean> showIncome = new MutableLiveData<>(true); // Default to Income tab

    private final MutableLiveData<DraftCategory> draftCategory = new MutableLiveData<>();

    public static class DraftCategory {
        public String name = "";
        public int iconResId = R.drawable.ic_category;
        public String colorHex = "#9E9E9E";
        public boolean isIncome;

        public DraftCategory(boolean isIncome) {
            this.isIncome = isIncome;
        }
    }

    @Inject
    public CategoryViewModel(FinanceRepository repository, @ApplicationContext Context context) {
        this.repository = repository;
        this.context = context;
    }

    public LiveData<List<Category>> getCategories() {
        return Transformations.switchMap(showIncome, isIncome ->
            Transformations.map(repository.getAllCategories(), allCategories -> {
                if (allCategories == null) return new ArrayList<>();
                List<Category> filtered = new ArrayList<>();
                for (Category c : allCategories) {
                    if (c.isIncome == isIncome) {
                        filtered.add(c);
                    }
                }
                return filtered;
            })
        );
    }

    public void setTab(boolean isIncome) {
        showIncome.setValue(isIncome);
    }

    public void resetDraft() {
        draftCategory.setValue(new DraftCategory(Boolean.TRUE.equals(showIncome.getValue())));
    }

    public LiveData<DraftCategory> getDraftCategory() {
        return draftCategory;
    }

    public void updateDraftName(String name) {
        DraftCategory current = draftCategory.getValue();
        if (current != null) {
            current.name = name;
            draftCategory.setValue(current);
        }
    }

    public void updateDraftIcon(int iconResId) {
        DraftCategory current = draftCategory.getValue();
        if (current != null) {
            current.iconResId = iconResId;
            draftCategory.setValue(current);
        }
    }

    public void updateDraftColor(String colorHex) {
        DraftCategory current = draftCategory.getValue();
        if (current != null) {
            current.colorHex = colorHex;
            draftCategory.setValue(current);
        }
    }

    public void saveDraftCategory() {
        DraftCategory draft = draftCategory.getValue();
        if (draft != null && !draft.name.isEmpty()) {
            String iconName = context.getResources().getResourceEntryName(draft.iconResId);
            // Remove "ic_" prefix if it exists to match seed data pattern (e.g., "ic_coffee" -> "coffee")
            if (iconName.startsWith("ic_")) {
                iconName = iconName.substring(3);
            }
            // Remove package name if present (e.g., "com.example.financeapp:drawable/coffee" -> "coffee")
            if (iconName.contains("/")) {
                iconName = iconName.substring(iconName.lastIndexOf("/") + 1);
            }

            Category category = new Category(draft.name, iconName, draft.colorHex, draft.isIncome);
            insertCategory(category);
        }
    }

    public void insertCategory(Category category) {
        repository.execute(() -> repository.insertCategory(category));
    }

    public void deleteCategory(Category category) {
        repository.execute(() -> repository.deleteCategory(category));
    }

    public void seedData() {
        repository.execute(() -> {
            // Income
            repository.insertCategory(new Category("Salary", "salary", "#009688", true));
            repository.insertCategory(new Category("Investments", "investments", "#E91E63", true));
            repository.insertCategory(new Category("Rent", "rent_income", "#CDDC39", true));
            repository.insertCategory(new Category("Gifts", "gifts_income", "#8BC34A", true));
            repository.insertCategory(new Category("Dividend", "dividend", "#00BCD4", true));

            // Expenses
            repository.insertCategory(new Category("Food", "food", "#FF9800", false));
            repository.insertCategory(new Category("Bills", "bills", "#9C27B0", false));
            repository.insertCategory(new Category("Transport", "transport", "#2196F3", false));
            repository.insertCategory(new Category("Shopping", "shopping", "#3F51B5", false));
            repository.insertCategory(new Category("Rent", "rent", "#CDDC39", false));
            repository.insertCategory(new Category("Education", "education", "#795548", false));
            repository.insertCategory(new Category("Travel", "travel", "#607D8B", false));
            repository.insertCategory(new Category("Purchases", "purchases", "#BA68C8", false));
            repository.insertCategory(new Category("Gifts", "gifts_expense", "#F06292", false));
        });
    }

    @Override
    protected void onCleared() {
        super.onCleared();
    }
}
