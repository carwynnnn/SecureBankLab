package com.lab.securebank.utils;

import android.app.Activity;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.lab.securebank.R;
import com.lab.securebank.model.Transaction;

import java.util.List;
import java.util.Locale;

public class UiUtil {

    /** 50000000 -> "50.000.000 VNĐ" */
    public static String formatMoney(long value) {
        return String.format(Locale.US, "%,d", value).replace(',', '.') + " " + AppConstants.CURRENCY;
    }

    /** Chi chap nhan chuoi toan chu so 0-9, toi da 12 chu so. Tra ve -1 neu khong hop le. */
    public static long parseAmount(String text) {
        if (text == null || text.isEmpty() || text.length() > 12) {
            return -1;
        }
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < '0' || c > '9') {
                return -1;
            }
        }
        return Long.parseLong(text);
    }

    /** Cho header xanh tran len duoi thanh trang thai; nang noi dung len khi co ban phim. */
    public static void setupEdgeToEdge(Activity activity, View root, View header) {
        Window window = activity.getWindow();
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.setStatusBarColor(Color.TRANSPARENT);
        WindowCompat.getInsetsController(window, root).setAppearanceLightStatusBars(false);

        final int left = header.getPaddingLeft();
        final int top = header.getPaddingTop();
        final int right = header.getPaddingRight();
        final int bottom = header.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            Insets ime = insets.getInsets(WindowInsetsCompat.Type.ime());
            header.setPadding(left, top + bars.top, right, bottom);
            root.setPadding(0, 0, 0, Math.max(bars.bottom, ime.bottom));
            return WindowInsetsCompat.CONSUMED;
        });
    }

    /** Them mot dong "nhan: gia tri" vao danh sach. */
    public static void addKeyValue(Activity activity, LinearLayout container, String label, String value) {
        View row = LayoutInflater.from(activity).inflate(R.layout.item_kv, container, false);
        ((TextView) row.findViewById(R.id.tvKey)).setText(label);
        ((TextView) row.findViewById(R.id.tvVal)).setText(value);
        container.addView(row);
    }

    /** Do danh sach giao dich (limit <= 0: do het). */
    public static void bindTransactions(Activity activity, LinearLayout container,
                                        List<Transaction> list, int limit) {
        container.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(activity);
        int n = (limit > 0) ? Math.min(limit, list.size()) : list.size();
        for (int i = 0; i < n; i++) {
            Transaction t = list.get(i);
            View item = inflater.inflate(R.layout.item_transaction, container, false);

            ((TextView) item.findViewById(R.id.tvTxId)).setText(t.getId());
            ((TextView) item.findViewById(R.id.tvTxTitle))
                    .setText(t.getType() + " · " + t.getCounterparty());
            ((TextView) item.findViewById(R.id.tvTxDetail))
                    .setText(t.getAccountNumber() + " · " + t.getBank());

            boolean deposit = AppConstants.TYPE_DEPOSIT.equals(t.getType());
            TextView amount = item.findViewById(R.id.tvTxAmount);
            amount.setText((deposit ? "+" : "-") + formatMoney(t.getAmount()));
            amount.setTextColor(ContextCompat.getColor(activity,
                    deposit ? R.color.sb_green : R.color.sb_text));

            ((TextView) item.findViewById(R.id.tvTxFee))
                    .setText("Phí: " + formatMoney(t.getFee()));
            ((TextView) item.findViewById(R.id.tvTxTime)).setText(t.getTime());

            boolean ok = AppConstants.STATUS_SUCCESS.equals(t.getStatus());
            TextView status = item.findViewById(R.id.tvTxStatus);
            status.setText(ok ? "✓ Success" : "✗ Failed");
            status.setTextColor(ContextCompat.getColor(activity, ok ? R.color.sb_green : R.color.sb_red));
            status.setBackgroundResource(ok ? R.drawable.bg_chip : R.drawable.bg_badge_off);

            container.addView(item);
        }
    }
}
