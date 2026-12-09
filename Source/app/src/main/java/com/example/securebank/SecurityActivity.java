package com.example.securebank;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.securebank.utils.UiUtil;

public class SecurityActivity extends AppCompatActivity {

    // {ten, mo ta, icon}
    private static final String[][] FEATURES = {
            {"Signature Verification", "Xác minh chữ ký ứng dụng", "✍️"},
            {"Integrity Check", "Kiểm tra tính toàn vẹn tài nguyên", "🔍"},
            {"Obfuscation", "Làm rối mã nguồn (R8)", "🔒"},
            {"Server Validation", "Kiểm soát nghiệp vụ tại máy chủ", "☁️"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_security);
        UiUtil.setupEdgeToEdge(this, findViewById(R.id.root), findViewById(R.id.header));

        boolean[] enabled = {false, false, false, false}; // V1: chua bat lop nao
        int on = 0;

        LinearLayout list = findViewById(R.id.listContainer);
        LayoutInflater inflater = LayoutInflater.from(this);
        for (int i = 0; i < FEATURES.length; i++) {
            if (enabled[i]) on++;
            View item = inflater.inflate(R.layout.item_row, list, false);
            ((TextView) item.findViewById(R.id.tvIcon)).setText(FEATURES[i][2]);
            ((TextView) item.findViewById(R.id.tvLabel)).setText(FEATURES[i][0]);
            ((TextView) item.findViewById(R.id.tvSub)).setText(FEATURES[i][1]);
            TextView value = item.findViewById(R.id.tvValue);
            value.setText(enabled[i] ? "Enabled" : "Not enabled - V1");
            value.setTextSize(11);
            if (!enabled[i]) {
                value.setTextColor(getResources().getColor(R.color.sb_red, getTheme()));
                value.setBackgroundResource(R.drawable.bg_badge_off);
                value.setPadding(24, 8, 24, 8);
            }
            list.addView(item);
        }

        ((TextView) findViewById(R.id.tvCount)).setText(on + "/" + FEATURES.length + " lớp bảo vệ đang bật");
        ((ProgressBar) findViewById(R.id.pbLevel)).setProgress(on);
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
