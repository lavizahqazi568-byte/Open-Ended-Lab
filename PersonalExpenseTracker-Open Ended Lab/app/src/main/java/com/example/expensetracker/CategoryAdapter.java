package com.example.expensetracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Locale;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.Holder> {
    private final ArrayList<String[]> data;
    public CategoryAdapter(ArrayList<String[]> data) { this.data = data; }
    @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup parent, int type) {
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false));
    }
    
    @Override public void onBindViewHolder(@NonNull Holder h, int position) {
        String[] row=data.get(position); h.category.setText(row[0]);
        h.amount.setText(String.format(Locale.getDefault(), "Rs. %.2f", Double.parseDouble(row[1])));
    }
    
    @Override public int getItemCount() { return data.size(); }
    static class Holder extends RecyclerView.ViewHolder {
        TextView category, amount;
        Holder(View v) { super(v); category=v.findViewById(R.id.tvCategory); amount=v.findViewById(R.id.tvCategoryAmount); }
    }
}
