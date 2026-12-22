package com.example.expensetracker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


public class SummaryActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);
        DatabaseHelper db=new DatabaseHelper(this);
        TextView total=findViewById(R.id.tvSummaryTotal);
        TextView month=findViewById(R.id.tvMonth);
        total.setText(String.format(Locale.getDefault(), "Rs. %.2f", db.getCurrentMonthTotal()));
        month.setText(new SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(new Date()));
        RecyclerView recycler=findViewById(R.id.rvCategory);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(new CategoryAdapter(db.getCategoryTotals()));
        Button back=findViewById(R.id.btnBack);
        back.setOnClickListener(v -> finish());
    }
}
