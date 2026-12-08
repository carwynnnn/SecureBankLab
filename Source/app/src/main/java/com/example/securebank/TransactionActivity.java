package com.example.securebank;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.securebank.service.BankService;
import com.example.securebank.utils.AppConfig;

public class TransactionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction);

        BankService svc = new BankService();
        long amount = AppConfig.DEMO_AMOUNT;
        long fee = svc.getDemoFee();
        long balance = svc.getDemoBalance();

        ((TextView) findViewById(R.id.tvAccount)).setText(AppConfig.DEMO_ACCOUNT);
        ((TextView) findViewById(R.id.tvAmount)).setText(AppConfig.formatVnd(amount));
        ((TextView) findViewById(R.id.tvFee)).setText(AppConfig.formatVnd(fee));

        TextView tvResult = findViewById(R.id.tvResult);
        findViewById(R.id.btnCheck).setOnClickListener(v -> {
            tvResult.setVisibility(View.VISIBLE);
            if (amount > 0 && amount + fee <= balance) {
                tvResult.setTextColor(Color.parseColor("#0B7A5A"));
                tvResult.setText("Giao dịch hợp lệ (mô phỏng)");
            } else {
                tvResult.setTextColor(Color.parseColor("#C0392B"));
                tvResult.setText("Giao dịch bị từ chối");
            }
        });
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
