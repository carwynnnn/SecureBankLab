package com.lab.securebank;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.lab.securebank.model.Transaction;
import com.lab.securebank.service.BankService;
import com.lab.securebank.utils.UiUtil;

import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private LinearLayout list;
    private TextView tvEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);
        UiUtil.setupEdgeToEdge(this, findViewById(R.id.root), findViewById(R.id.header));

        list = findViewById(R.id.listContainer);
        tvEmpty = findViewById(R.id.tvEmpty);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnHome).setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Transaction> data = BankService.getInstance().getTransactions();
        tvEmpty.setVisibility(data.isEmpty() ? View.VISIBLE : View.GONE);
        UiUtil.bindTransactions(this, list, data, 0);
    }
}
