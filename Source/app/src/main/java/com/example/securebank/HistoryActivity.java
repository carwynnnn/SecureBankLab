package com.example.securebank;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HistoryActivity extends AppCompatActivity {

    private static final String[][] DATA = {
            {"Chuyển tiền LAB-002", "-500.000 đ"},
            {"Phí giao dịch", "-10.000 đ"},
            {"Nhận lương tháng 11 (mẫu)", "+15.000.000 đ"},
            {"Thanh toán tiền điện (mẫu)", "-850.000 đ"},
            {"Nạp điện thoại (mẫu)", "-100.000 đ"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        LinearLayout list = findViewById(R.id.listContainer);
        LayoutInflater inflater = LayoutInflater.from(this);
        for (String[] row : DATA) {
            View item = inflater.inflate(R.layout.item_row, list, false);
            ((TextView) item.findViewById(R.id.tvLabel)).setText(row[0]);
            ((TextView) item.findViewById(R.id.tvValue)).setText(row[1]);
            list.addView(item);
        }
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
