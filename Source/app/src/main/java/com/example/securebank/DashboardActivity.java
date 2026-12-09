package com.example.securebank;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.securebank.service.BankService;
import com.example.securebank.utils.AppConfig;
import com.example.securebank.utils.UiUtil;

public class DashboardActivity extends AppCompatActivity {

    private boolean balanceHidden = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        UiUtil.setupEdgeToEdge(this, findViewById(R.id.root), findViewById(R.id.header));

        BankService svc = new BankService();
        int score = svc.getDemoScore();
        String balanceText = AppConfig.formatVnd(svc.getDemoBalance());

        TextView tvBalance = findViewById(R.id.tvBalance);
        TextView tvEye = findViewById(R.id.tvEye);
        tvBalance.setText(balanceText);
        tvEye.setOnClickListener(v -> {
            balanceHidden = !balanceHidden;
            tvBalance.setText(balanceHidden ? "•••••••• đ" : balanceText);
            tvEye.setText(balanceHidden ? "Hiện" : "Ẩn");
        });

        ((TextView) findViewById(R.id.tvScore))
                .setText("Điểm mẫu: " + score + " · " + svc.classifyScore(score));
        ((TextView) findViewById(R.id.tvStatus))
                .setText("Trạng thái: " + svc.getAppStatus());

        View.OnClickListener toTransfer =
                v -> startActivity(new Intent(this, TransactionActivity.class));
        View.OnClickListener toHistory =
                v -> startActivity(new Intent(this, HistoryActivity.class));
        View.OnClickListener toSecurity =
                v -> startActivity(new Intent(this, SecurityActivity.class));
        View.OnClickListener simulated =
                v -> Toast.makeText(this, "Chức năng mô phỏng", Toast.LENGTH_SHORT).show();

        findViewById(R.id.btnTransaction).setOnClickListener(toTransfer);
        findViewById(R.id.navTransfer).setOnClickListener(toTransfer);
        findViewById(R.id.btnTopup).setOnClickListener(simulated);
        findViewById(R.id.btnBill).setOnClickListener(simulated);
        findViewById(R.id.btnAccount).setOnClickListener(simulated);
        findViewById(R.id.tvSeeAll).setOnClickListener(toHistory);
        findViewById(R.id.navHistory).setOnClickListener(toHistory);
        findViewById(R.id.navSecurity).setOnClickListener(toSecurity);
        findViewById(R.id.navHome).setOnClickListener(v -> { });
        findViewById(R.id.btnLogout).setOnClickListener(v -> finish());

        LinearLayout recent = findViewById(R.id.recentContainer);
        recent.setBackgroundResource(R.drawable.bg_card);
        recent.setPadding(32, 8, 32, 8);
        UiUtil.fillTransactions(this, recent, 3, true);
    }
}
