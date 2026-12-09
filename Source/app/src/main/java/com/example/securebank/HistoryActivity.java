package com.example.securebank;

import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.securebank.utils.UiUtil;

public class HistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);
        UiUtil.setupEdgeToEdge(this, findViewById(R.id.root), findViewById(R.id.header));

        LinearLayout list = findViewById(R.id.listContainer);
        UiUtil.fillTransactions(this, list, 0, true);
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
