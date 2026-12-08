
package com.example.securebank;

import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private boolean balanceVisible = true;
    private TextView balanceText;

    private final String balance = "50.000.000 VNĐ";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(UiHelper.BACKGROUND);

        ScrollView scrollView = new ScrollView(this);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(
                UiHelper.dp(this, 20),
                UiHelper.dp(this, 25),
                UiHelper.dp(this, 20),
                UiHelper.dp(this, 20)
        );

        // HEADER
        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setOrientation(LinearLayout.HORIZONTAL);

        LinearLayout greeting = new LinearLayout(this);
        greeting.setOrientation(LinearLayout.VERTICAL);

        TextView hello = UiHelper.text(
                this, "Xin chào,", 14
        );

        TextView username = UiHelper.title(
                this, "Demo User 👋", 21
        );

        greeting.addView(hello);
        greeting.addView(username);

        header.addView(greeting,
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                ));

        TextView notification = new TextView(this);
        notification.setText("🔔");
        notification.setTextSize(25);
        notification.setGravity(Gravity.CENTER);

        header.addView(notification);

        content.addView(header);

        // ACCOUNT CARD
        LinearLayout accountCard = new LinearLayout(this);
        accountCard.setOrientation(LinearLayout.VERTICAL);
        accountCard.setPadding(
                UiHelper.dp(this, 20),
                UiHelper.dp(this, 22),
                UiHelper.dp(this, 20),
                UiHelper.dp(this, 22)
        );
        accountCard.setBackground(
                UiHelper.rounded(UiHelper.GREEN, 20, this)
        );

        LinearLayout.LayoutParams cardParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        cardParams.topMargin = UiHelper.dp(this, 25);
        content.addView(accountCard, cardParams);

        TextView accountLabel = new TextView(this);
        accountLabel.setText("TÀI KHOẢN THANH TOÁN");
        accountLabel.setTextColor(Color.WHITE);
        accountLabel.setTextSize(12);

        accountCard.addView(accountLabel);

        TextView accountNumber = new TextView(this);
        accountNumber.setText("•••• •••• 0156");
        accountNumber.setTextColor(Color.WHITE);
        accountNumber.setTextSize(14);
        accountNumber.setPadding(0, 8, 0, 18);

        accountCard.addView(accountNumber);

        TextView balanceLabel = new TextView(this);
        balanceLabel.setText("Số dư khả dụng");
        balanceLabel.setTextColor(Color.WHITE);
        balanceLabel.setTextSize(13);

        accountCard.addView(balanceLabel);

        LinearLayout balanceRow = new LinearLayout(this);
        balanceRow.setGravity(Gravity.CENTER_VERTICAL);
        balanceRow.setOrientation(LinearLayout.HORIZONTAL);

        balanceText = new TextView(this);
        balanceText.setText(balance);
        balanceText.setTextColor(Color.WHITE);
        balanceText.setTextSize(25);
        balanceText.setTypeface(null, Typeface.BOLD);

        balanceRow.addView(balanceText,
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                ));

        TextView eyeButton = new TextView(this);
        eyeButton.setText("◉");
        eyeButton.setTextSize(23);
        eyeButton.setTextColor(Color.WHITE);
        eyeButton.setPadding(12, 0, 0, 0);

        balanceRow.addView(eyeButton);
        accountCard.addView(balanceRow);

        eyeButton.setOnClickListener(v -> {
            balanceVisible = !balanceVisible;

            if (balanceVisible) {
                balanceText.setText(balance);
                eyeButton.setText("◉");
            } else {
                balanceText.setText("••••••••••");
                eyeButton.setText("◎");
            }
        });

        // QUICK ACTIONS
        TextView actionTitle = UiHelper.title(
                this, "Dịch vụ ngân hàng", 19
        );

        LinearLayout.LayoutParams titleParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        titleParams.topMargin = UiHelper.dp(this, 28);
        titleParams.bottomMargin = UiHelper.dp(this, 15);

        content.addView(actionTitle, titleParams);

        LinearLayout row1 = new LinearLayout(this);
        row1.setOrientation(LinearLayout.HORIZONTAL);

        addAction(row1, "💸", "Chuyển tiền");
        addAction(row1, "📥", "Nhận tiền");

        content.addView(row1);

        LinearLayout row2 = new LinearLayout(this);
        row2.setOrientation(LinearLayout.HORIZONTAL);

        addAction(row2, "💳", "Thanh toán");
        addAction(row2, "📱", "Nạp điện thoại");

        LinearLayout.LayoutParams rowParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        rowParams.topMargin = UiHelper.dp(this, 12);
        content.addView(row2, rowParams);

        // RECENT TRANSACTIONS
        LinearLayout transactionHeader = new LinearLayout(this);
        transactionHeader.setGravity(Gravity.CENTER_VERTICAL);

        TextView transactionTitle = UiHelper.title(
                this, "Giao dịch gần đây", 19
        );

        transactionHeader.addView(transactionTitle,
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                ));

        TextView seeAll = UiHelper.text(
                this, "Xem tất cả", 13
        );
        seeAll.setTextColor(UiHelper.GREEN);

        transactionHeader.addView(seeAll);

        LinearLayout.LayoutParams transactionHeaderParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        transactionHeaderParams.topMargin =
                UiHelper.dp(this, 28);
        transactionHeaderParams.bottomMargin =
                UiHelper.dp(this, 15);

        content.addView(transactionHeader, transactionHeaderParams);

        LinearLayout transactionCard = new LinearLayout(this);
        transactionCard.setOrientation(LinearLayout.VERTICAL);
        transactionCard.setPadding(
                UiHelper.dp(this, 15),
                UiHelper.dp(this, 5),
                UiHelper.dp(this, 15),
                UiHelper.dp(this, 5)
        );
        transactionCard.setBackground(
                UiHelper.rounded(Color.WHITE, 18, this)
        );

        content.addView(transactionCard);

        addTransaction(
                transactionCard,
                "🛍️",
                "Thanh toán mua sắm",
                "08/12/2026",
                "- 500.000 VNĐ",
                false
        );

        addTransaction(
                transactionCard,
                "💰",
                "Nhận tiền",
                "07/12/2026",
                "+ 2.000.000 VNĐ",
                true
        );

        addTransaction(
                transactionCard,
                "🍜",
                "Thanh toán ăn uống",
                "06/12/2026",
                "- 150.000 VNĐ",
                false
        );

        scrollView.addView(content);

        root.addView(scrollView,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0,
                        1
                ));

        // BOTTOM NAVIGATION
        LinearLayout bottomNav = new LinearLayout(this);
        bottomNav.setOrientation(LinearLayout.HORIZONTAL);
        bottomNav.setGravity(Gravity.CENTER);
        bottomNav.setBackgroundColor(Color.WHITE);
        bottomNav.setPadding(0, 10, 0, 10);

        addNavItem(bottomNav, "⌂", "Trang chủ", true);
        addNavItem(bottomNav, "⇄", "Giao dịch", false);
        addNavItem(bottomNav, "▤", "Lịch sử", false);
        addNavItem(bottomNav, "●", "Cá nhân", false);

        root.addView(bottomNav);

        setContentView(root);
    }

    private void addAction(
            LinearLayout parent,
            String icon,
            String label
    ) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER);
        item.setPadding(8, 15, 8, 15);
        item.setBackground(
                UiHelper.rounded(Color.WHITE, 16, this)
        );

        TextView iconView = new TextView(this);
        iconView.setText(icon);
        iconView.setTextSize(27);
        iconView.setGravity(Gravity.CENTER);

        TextView labelView = UiHelper.text(
                this, label, 13
        );
        labelView.setTypeface(null, Typeface.BOLD);
        labelView.setGravity(Gravity.CENTER);
        labelView.setPadding(0, 8, 0, 0);

        item.addView(iconView);
        item.addView(labelView);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        0,
                        UiHelper.dp(this, 105),
                        1
                );

        params.setMargins(
                UiHelper.dp(this, 5),
                0,
                UiHelper.dp(this, 5),
                0
        );

        parent.addView(item, params);

        item.setOnClickListener(v ->
                Toast.makeText(
                        this,
                        label + " - Chức năng mô phỏng",
                        Toast.LENGTH_SHORT
                ).show()
        );
    }

    private void addTransaction(
            LinearLayout parent,
            String icon,
            String title,
            String date,
            String amount,
            boolean isIncome
    ) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, 13, 0, 13);

        TextView iconView = new TextView(this);
        iconView.setText(icon);
        iconView.setTextSize(23);
        iconView.setGravity(Gravity.CENTER);

        row.addView(iconView);

        LinearLayout info = new LinearLayout(this);
        info.setOrientation(LinearLayout.VERTICAL);
        info.setPadding(12, 0, 0, 0);

        TextView name = UiHelper.title(this, title, 13);
        TextView dateText = UiHelper.text(this, date, 11);
        dateText.setTextColor(UiHelper.GRAY);

        info.addView(name);
        info.addView(dateText);

        row.addView(info,
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                ));

        TextView amountText = UiHelper.title(
                this, amount, 12
        );

        amountText.setTextColor(
                isIncome ? UiHelper.GREEN : Color.rgb(210, 65, 65)
        );

        row.addView(amountText);

        parent.addView(row);

        View divider = new View(this);
        divider.setBackgroundColor(
                Color.rgb(235, 239, 237)
        );

        parent.addView(divider,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        UiHelper.dp(this, 1)
                ));
    }

    private void addNavItem(
            LinearLayout parent,
            String icon,
            String label,
            boolean selected
    ) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER);

        TextView iconView = new TextView(this);
        iconView.setText(icon);
        iconView.setTextSize(21);
        iconView.setGravity(Gravity.CENTER);
        iconView.setTextColor(
                selected ? UiHelper.GREEN : UiHelper.GRAY
        );

        TextView labelView = UiHelper.text(
                this, label, 10
        );
        labelView.setGravity(Gravity.CENTER);
        labelView.setTextColor(
                selected ? UiHelper.GREEN : UiHelper.GRAY
        );

        item.addView(iconView);
        item.addView(labelView);

        parent.addView(item,
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                ));

        item.setOnClickListener(v ->
                Toast.makeText(
                        this,
                        label + " - Đang phát triển",
                        Toast.LENGTH_SHORT
                ).show()
        );
    }
}
