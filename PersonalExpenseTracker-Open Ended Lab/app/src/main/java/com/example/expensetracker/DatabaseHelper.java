package com.example.expensetracker;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "expenses.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) { super(context, DB_NAME, null, DB_VERSION); }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE expenses (id INTEGER PRIMARY KEY AUTOINCREMENT, amount REAL NOT NULL, category TEXT NOT NULL, description TEXT, date TEXT NOT NULL)");
    }
    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS expenses"); onCreate(db);
    }

    public long addExpense(double amount, String category, String description) {
        String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        ContentValues values = new ContentValues();
        values.put("amount", amount); values.put("category", category);
        values.put("description", description); values.put("date", date);
        return getWritableDatabase().insert("expenses", null, values);
    }

    public ArrayList<Expense> getAllExpenses() {
        ArrayList<Expense> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery(
            "SELECT id, amount, category, description, date FROM expenses ORDER BY id DESC", null);
        try {
            while (c.moveToNext()) list.add(new Expense(c.getLong(0), c.getDouble(1),
                c.getString(2), c.getString(3), c.getString(4)));
        } finally { c.close(); }
        return list;
    }

    public double getCurrentMonthTotal() {
        String month = new SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(new Date());
        Cursor c = getReadableDatabase().rawQuery(
            "SELECT COALESCE(SUM(amount),0) FROM expenses WHERE date LIKE ?", new String[]{month + "%"});
        double total = 0;
        try { if (c.moveToFirst()) total = c.getDouble(0); } finally { c.close(); }
        return total;
    }

    public ArrayList<String[]> getCategoryTotals() {
        ArrayList<String[]> list = new ArrayList<>();
        String month = new SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(new Date());
        Cursor c = getReadableDatabase().rawQuery(
            "SELECT category, SUM(amount) FROM expenses WHERE date LIKE ? GROUP BY category ORDER BY SUM(amount) DESC",
            new String[]{month + "%"});
        try {
            while (c.moveToNext()) list.add(new String[]{c.getString(0), String.valueOf(c.getDouble(1))});
        } finally { c.close(); }
        return list;
    }

    public void deleteExpense(long id) {
        getWritableDatabase().delete("expenses", "id=?", new String[]{String.valueOf(id)});
    }
}
