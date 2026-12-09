package com.example.securebank.utils;

import android.app.Activity;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.securebank.R;

public class UiUtil {

    /** Cho header xanh tran len duoi thanh trang thai va chua cho thanh dieu huong. */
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
            header.setPadding(left, top + bars.top, right, bottom);
            root.setPadding(0, 0, 0, bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
    }

    /** Do danh sach giao dich mau vao container (limit <= 0: do het). */
    public static void fillTransactions(Activity activity, LinearLayout container, int limit, boolean divider) {
        LayoutInflater inflater = LayoutInflater.from(activity);
        String[][] data = DemoData.TRANSACTIONS;
        int n = (limit > 0) ? Math.min(limit, data.length) : data.length;
        for (int i = 0; i < n; i++) {
            String[] t = data[i];
            long amount = Long.parseLong(t[2]);
            View item = inflater.inflate(R.layout.item_row, container, false);
            ((TextView) item.findViewById(R.id.tvIcon)).setText(t[3]);
            ((TextView) item.findViewById(R.id.tvLabel)).setText(t[0]);
            ((TextView) item.findViewById(R.id.tvSub)).setText(t[1]);
            TextView value = item.findViewById(R.id.tvValue);
            value.setText(AppConfig.formatSigned(amount));
            value.setTextColor(amount >= 0
                    ? activity.getResources().getColor(R.color.sb_green, activity.getTheme())
                    : activity.getResources().getColor(R.color.sb_text, activity.getTheme()));
            container.addView(item);
            if (divider && i < n - 1) {
                View line = new View(activity);
                line.setLayoutParams(new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, 1));
                line.setBackgroundColor(activity.getResources().getColor(R.color.sb_border, activity.getTheme()));
                container.addView(line);
            }
        }
    }
}
