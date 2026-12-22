package com.example.expensetracker;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;


public class AddExpenseActivity extends AppCompatActivity {
    private EditText amount, description;
    private Spinner category;
    private DatabaseHelper db;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);
        db=new DatabaseHelper(this);
        amount=findViewById(R.id.etAmount); description=findViewById(R.id.etDescription);
        category=findViewById(R.id.spCategory);
        ArrayAdapter<CharSequence> adapter=ArrayAdapter.createFromResource(this,
            R.array.categories, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        category.setAdapter(adapter);
        MaterialButton save=findViewById(R.id.btnSave);
        Button cancel=findViewById(R.id.btnCancel);
        save.setOnClickListener(v -> saveExpense());
        cancel.setOnClickListener(v -> finish());
    }
    private void saveExpense() {
        String value=amount.getText().toString().trim();
        if (value.isEmpty()) { amount.setError("Please enter an amount"); amount.requestFocus(); return; }
        double parsed;
        try { parsed=Double.parseDouble(value); }
        catch (NumberFormatException ex) { amount.setError("Enter a valid number"); return; }
        if (parsed<=0 || parsed>100000000) { amount.setError("Amount must be greater than zero"); return; }
        long result=db.addExpense(parsed, category.getSelectedItem().toString(),
            description.getText().toString().trim());
        if (result!=-1) { Toast.makeText(this, "Expense saved", Toast.LENGTH_SHORT).show(); finish(); }
        else Toast.makeText(this, "Could not save expense", Toast.LENGTH_SHORT).show();
    }
}
