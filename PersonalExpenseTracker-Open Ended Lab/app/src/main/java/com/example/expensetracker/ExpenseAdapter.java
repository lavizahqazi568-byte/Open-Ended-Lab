package com.example.expensetracker;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Locale;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.Holder> {
    public interface OnDeleteListener { void onDelete(Expense expense); }
    private final ArrayList<Expense> items;
    private final Context context;
    private final OnDeleteListener listener;

    public ExpenseAdapter(Context context, ArrayList<Expense> items, OnDeleteListener listener) {
        this.context = context; this.items = items; this.listener = listener;
    }
    @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_expense, parent, false);
        return new Holder(v);
    }
    @Override public void onBindViewHolder(@NonNull Holder h, int position) {
        Expense e = items.get(position);
        h.description.setText(e.description == null || e.description.trim().isEmpty() ? e.category : e.description);
        h.meta.setText(e.category + " • " + e.date);
        h.amount.setText(String.format(Locale.getDefault(), "Rs. %.2f", e.amount));
        h.itemView.setOnLongClickListener(v -> {
            new AlertDialog.Builder(context).setTitle("Delete expense?")
                .setMessage("This expense will be permanently removed.")
                .setNegativeButton("Cancel", (d, w) -> d.dismiss())
                .setPositiveButton("Delete", (d, w) -> listener.onDelete(e)).show();
            return true;
        });
    }
    
    @Override public int getItemCount() { return items.size(); }
    static class Holder extends RecyclerView.ViewHolder {
        TextView description, meta, amount;
        Holder(View v) { super(v); description=v.findViewById(R.id.tvDescription);
            meta=v.findViewById(R.id.tvMeta); amount=v.findViewById(R.id.tvAmount); }
    }
}
