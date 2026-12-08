package com.example.securebank;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.securebank.service.BankService;
import com.example.securebank.utils.AppConfig;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        BankService svc = new BankService();
        int score = svc.getDemoScore();

        ((TextView) findViewById(R.id.tvBalance)).setText(AppConfig.formatVnd(svc.getDemoBalance()));
        ((TextView) findViewById(R.id.tvScore)).setText("Điểm mẫu: " + score + " - " + svc.classifyScore(score));
        ((TextView) findViewById(R.id.tvStatus)).setText("Trạng thái ứng dụng: " + svc.getAppStatus());

        findViewById(R.id.btnTransaction).setOnClickListener(
                v -> startActivity(new Intent(this, TransactionActivity.class)));
        findViewById(R.id.btnHistory).setOnClickListener(
                v -> startActivity(new Intent(this, HistoryActivity.class)));
        findViewById(R.id.btnSecurity).setOnClickListener(
                v -> startActivity(new Intent(this, SecurityActivity.class)));
        findViewById(R.id.btnAccount).setOnClickListener(
                v -> Toast.makeText(this, "Tài khoản: " + AppConfig.DEMO_USER, Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnLogout).setOnClickListener(v -> finish());
    }
}
