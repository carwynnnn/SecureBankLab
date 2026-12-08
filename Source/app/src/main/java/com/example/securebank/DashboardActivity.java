
package com.example.securebank;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private final int GREEN = Color.rgb(8, 123, 85);
    private final int BACKGROUND = Color.rgb(245, 249, 247);
    private final int DARK = Color.rgb(35, 45, 40);
    private final int GRAY = Color.rgb(130, 140, 135);

    private boolean balanceVisible = true;
    private TextView balanceText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(GREEN);
        getWindow().setNavigationBarColor(Color.WHITE);

        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(BACKGROUND);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(25), dp(20), dp(25));

        scrollView.addView(root);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);

        LinearLayout greeting = new LinearLayout(this);
        greeting.setOrientation(LinearLayout.VERTICAL);
        greeting.addView(text("Xin chào,", 14, GRAY, false));
        greeting.addView(text("Demo User", 21, DARK, true));

        header.addView(greeting,
                new LinearLayout.LayoutParams(0, -2, 1));

        TextView avatar = text("DU", 18, Color.WHITE, true);
        avatar.setGravity(Gravity.CENTER);
        avatar.setBackground(round(GREEN, 50));

        header.addView(avatar,
                new LinearLayout.LayoutParams(dp(48), dp(48)));

        root.addView(header);

        TextView accountTitle = text(
                "TÀI KHOẢN THANH TOÁN", 13, GRAY, true
        );
        LinearLayout.LayoutParams titleParams = matchWrap();
        titleParams.topMargin = dp(30);
        root.addView(accountTitle, titleParams);

        LinearLayout accountCard = new LinearLayout(this);
        accountCard.setOrientation(LinearLayout.VERTICAL);
        accountCard.setPadding(dp(20), dp(20), dp(20), dp(20));
        accountCard.setBackground(round(GREEN, 18));

        accountCard.addView(text(
                "Số tài khoản: 0123456789",
                14, Color.WHITE, false
        ));

        TextView balanceLabel = text(
                "Số dư khả dụng", 14, Color.WHITE, false
        );
        LinearLayout.LayoutParams balanceLabelParams = matchWrap();
        balanceLabelParams.topMargin = dp(20);
        accountCard.addView(balanceLabel, balanceLabelParams);

        LinearLayout balanceRow = new LinearLayout(this);
        balanceRow.setGravity(Gravity.CENTER_VERTICAL);

        balanceText = text(
                "50.000.000 VNĐ", 25, Color.WHITE, true
        );
        balanceRow.addView(balanceText,
                new LinearLayout.LayoutParams(0, -2, 1));

        TextView toggleBalance = text("Ẩn", 14, Color.WHITE, true);
        toggleBalance.setPadding(dp(10), dp(8), dp(5), dp(8));
        balanceRow.addView(toggleBalance);

        toggleBalance.setOnClickListener(v -> {
            balanceVisible = !balanceVisible;
            balanceText.setText(
                    balanceVisible ? "50.000.000 VNĐ" : "••••••••••"
            );
            toggleBalance.setText(balanceVisible ? "Ẩn" : "Hiện");
        });

        accountCard.addView(balanceRow);
        root.addView(accountCard, matchWrap());

        TextView actionTitle = text(
                "DỊCH VỤ NGÂN HÀNG", 17, DARK, true
        );
        LinearLayout.LayoutParams actionTitleParams = matchWrap();
        actionTitleParams.topMargin = dp(28);
        actionTitleParams.bottomMargin = dp(12);
        root.addView(actionTitle, actionTitleParams);

        addActionRow(root, "Chuyển tiền", "↗");
        addActionRow(root, "Nhận tiền", "↓");
        addActionRow(root, "Thanh toán", "▣");
        addActionRow(root, "Nạp điện thoại", "+");

        TextView historyTitle = text(
                "GIAO DỊCH GẦN ĐÂY", 17, DARK, true
        );
        LinearLayout.LayoutParams historyParams = matchWrap();
        historyParams.topMargin = dp(28);
        historyParams.bottomMargin = dp(12);
        root.addView(historyTitle, historyParams);

        addTransaction(root, "Mua sắm",
                "Hôm nay • 09:30", "-500.000 VNĐ", false);
        addTransaction(root, "Nhận tiền",
                "Hôm qua • 14:20", "+2.000.000 VNĐ", true);
        addTransaction(root, "Ăn uống",
                "Hôm qua • 11:15", "-150.000 VNĐ", false);

        Button logoutButton = new Button(this);
        logoutButton.setText("ĐĂNG XUẤT");
        logoutButton.setTextColor(GREEN);
        logoutButton.setTextSize(14);
        logoutButton.setAllCaps(false);
        logoutButton.setBackground(round(Color.WHITE, 12));

        LinearLayout.LayoutParams logoutParams =
                new LinearLayout.LayoutParams(-1, dp(50));
        logoutParams.topMargin = dp(25);
        root.addView(logoutButton, logoutParams);

        logoutButton.setOnClickListener(v -> finish());

        TextView footer = text(
                "SECUREBANK LAB • ỨNG DỤNG MÔ PHỎNG",
                11, GRAY, false
        );
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(20), 0, dp(5));
        root.addView(footer);

        setContentView(scrollView);
    }

    private void addActionRow(
            LinearLayout root, String name, String symbol
    ) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(12), dp(8), dp(12), dp(8));
        row.setBackground(round(Color.WHITE, 12));

        TextView icon = text(symbol, 22, GREEN, true);
        icon.setGravity(Gravity.CENTER);

        row.addView(icon,
                new LinearLayout.LayoutParams(dp(52), dp(52)));

        TextView title = text(name, 15, DARK, true);
        title.setGravity(Gravity.CENTER_VERTICAL);
        title.setPadding(dp(15), 0, 0, 0);

        row.addView(title,
                new LinearLayout.LayoutParams(0, dp(52), 1));

        TextView arrow = text("›", 25, GRAY, false);
        arrow.setGravity(Gravity.CENTER);
        row.addView(arrow,
                new LinearLayout.LayoutParams(dp(30), dp(52)));

        LinearLayout.LayoutParams params = matchWrap();
        params.bottomMargin = dp(9);
        root.addView(row, params);

        row.setOnClickListener(v -> Toast.makeText(
                this,
                name + " sẽ được bổ sung ở bước tiếp theo",
                Toast.LENGTH_SHORT
        ).show());
    }

    private void addTransaction(
            LinearLayout root,
            String name,
            String date,
            String amount,
            boolean income
    ) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(14), dp(12), dp(14), dp(12));
        row.setBackground(round(Color.WHITE, 12));

        LinearLayout info = new LinearLayout(this);
        info.setOrientation(LinearLayout.VERTICAL);
        info.addView(text(name, 15, DARK, true));
        info.addView(text(date, 12, GRAY, false));

        row.addView(info,
                new LinearLayout.LayoutParams(0, -2, 1));

        TextView money = text(
                amount,
                14,
                income ? GREEN : Color.rgb(210, 65, 65),
                true
        );
        row.addView(money);

        LinearLayout.LayoutParams params = matchWrap();
        params.bottomMargin = dp(9);
        root.addView(row, params);
    }

    private TextView text(
            String value, int size, int color, boolean bold
    ) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);

        if (bold) {
            view.setTypeface(null, Typeface.BOLD);
        }

        return view;
    }

    private GradientDrawable round(int color, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));
        return drawable;
    }

    private int dp(int value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(-1, -2);
    }
}
