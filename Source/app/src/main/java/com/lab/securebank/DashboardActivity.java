package com.lab.securebank;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.lab.securebank.service.BankService;
import com.lab.securebank.utils.AppConstants;
import com.lab.securebank.utils.UiUtil;

public class DashboardActivity extends AppCompatActivity {

    private boolean balanceHidden = false;
    private TextView tvBalance;
    private TextView tvEye;
    private LinearLayout recent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        UiUtil.setupEdgeToEdge(this, findViewById(R.id.root), findViewById(R.id.header));

        tvBalance = findViewById(R.id.tvBalance);
        tvEye = findViewById(R.id.tvEye);
        recent = findViewById(R.id.recentContainer);

        BankService svc = BankService.getInstance();
        ((TextView) findViewById(R.id.tvGreeting)).setText(svc.getUser().getDisplayName());
        ((TextView) findViewById(R.id.tvAccount))
                .setText("Số tài khoản: " + svc.getUser().getAccountNumber());
        ((TextView) findViewById(R.id.tvVersion)).setText(AppConstants.APP_VERSION);

        tvEye.setOnClickListener(v -> {
            balanceHidden = !balanceHidden;
            renderBalance();
        });

        View.OnClickListener toTransfer =
                v -> startActivity(new Intent(this, TransactionActivity.class));
        View.OnClickListener toHistory =
                v -> startActivity(new Intent(this, HistoryActivity.class));
        View.OnClickListener toSecurity =
                v -> startActivity(new Intent(this, SecurityActivity.class));

        findViewById(R.id.btnTransfer).setOnClickListener(toTransfer);
        findViewById(R.id.navTransfer).setOnClickListener(toTransfer);
        findViewById(R.id.btnHistory).setOnClickListener(toHistory);
        findViewById(R.id.navHistory).setOnClickListener(toHistory);
        findViewById(R.id.tvSeeAll).setOnClickListener(toHistory);
        findViewById(R.id.btnSecurity).setOnClickListener(toSecurity);
        findViewById(R.id.navSecurity).setOnClickListener(toSecurity);
        findViewById(R.id.navHome).setOnClickListener(v -> { });
        findViewById(R.id.btnLogout).setOnClickListener(v -> logout());
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        BankService svc = BankService.getInstance();
        renderBalance();
        ((TextView) findViewById(R.id.tvScore)).setText(svc.getDemoScore() + "/100");
        ((TextView) findViewById(R.id.tvStatus)).setText(svc.getAppStatus());
        UiUtil.bindTransactions(this, recent, svc.getTransactions(), 3);
    }

    private void renderBalance() {
        tvBalance.setText(balanceHidden
                ? "******"
                : UiUtil.formatMoney(BankService.getInstance().getBalance()));
        tvEye.setText(balanceHidden ? "Hiện" : "Ẩn");
    }

    private void logout() {
        BankService.getInstance().resetSession();
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
