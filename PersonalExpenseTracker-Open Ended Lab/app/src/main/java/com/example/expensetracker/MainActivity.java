package com.example.expensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Locale;


public class MainActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private TextView tvTotal;
    private RecyclerView recycler;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        db = new DatabaseHelper(this);
        tvTotal=findViewById(R.id.tvTotal);
        recycler=findViewById(R.id.rvExpenses);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        MaterialButton add=findViewById(R.id.btnAdd);
        Button summary=findViewById(R.id.btnSummary);
        add.setOnClickListener(v -> startActivity(new Intent(this, AddExpenseActivity.class)));
        summary.setOnClickListener(v -> startActivity(new Intent(this, SummaryActivity.class)));
    }
    @Override protected void onResume() { super.onResume(); refresh(); }
    private void refresh() {
        tvTotal.setText(String.format(Locale.getDefault(), "Rs. %.2f", db.getCurrentMonthTotal()));
        ExpenseAdapter adapter = new ExpenseAdapter(this, db.getAllExpenses(), expense -> {
            db.deleteExpense(expense.id); refresh();
        });
        recycler.setAdapter(adapter);
        if (adapter.getItemCount()==0) {
            // The empty list is intentional; the add button guides first-time users.
        }
    }
}
