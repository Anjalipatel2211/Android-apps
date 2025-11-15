package com.example.expensetracker.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.expensetracker.R;
import com.example.expensetracker.data.model.Expense;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {

    private final Context context;
    private final OnExpenseClickListener listener;
    private List<Expense> expenseList = new ArrayList<>();

    // Interface for edit/delete
    public interface OnExpenseClickListener {
        void onEdit(Expense expense);
        void onDelete(Expense expense);
    }

    public ExpenseAdapter(Context context, OnExpenseClickListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void setExpenses(List<Expense> expenses) {
        this.expenseList = expenses;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_expense, parent, false);
        return new ExpenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, int position) {
        Expense expense = expenseList.get(position);

        // Use getter methods from Expense model
        holder.textTitle.setText(expense.getTitle());
        holder.textAmount.setText(String.format(Locale.getDefault(), "₹%.2f", expense.getAmount()));

        String formattedDate = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                .format(new Date(expense.getDate()));
        holder.textDate.setText(formattedDate);

        if (expense.getCategory() != null) {
            holder.textCategory.setText(expense.getCategory());
        }

        // Button actions
        holder.btnEdit.setOnClickListener(v -> listener.onEdit(expense));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(expense));
    }

    @Override
    public int getItemCount() {
        return expenseList.size();
    }

    // ViewHolder class
    public static class ExpenseViewHolder extends RecyclerView.ViewHolder {
        TextView textTitle, textCategory, textAmount, textDate;
        Button btnEdit, btnDelete;

        public ExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.text_expense_title);
            textCategory = itemView.findViewById(R.id.text_expense_category);
            textAmount = itemView.findViewById(R.id.text_expense_amount);
            textDate = itemView.findViewById(R.id.text_expense_date);
            btnEdit = itemView.findViewById(R.id.btn_edit);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }
    }
}
