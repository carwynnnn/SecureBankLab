package com.example.securebank;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecurityActivity extends AppCompatActivity {

    private static final String[] FEATURES = {
            "Signature Verification",
            "Integrity Check",
            "Obfuscation",
            "Server Validation"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_security);

        LinearLayout list = findViewById(R.id.listContainer);
        LayoutInflater inflater = LayoutInflater.from(this);
        for (String name : FEATURES) {
            View item = inflater.inflate(R.layout.item_row, list, false);
            ((TextView) item.findViewById(R.id.tvLabel)).setText(name);
            TextView value = item.findViewById(R.id.tvValue);
            value.setText("Not enabled - V1");
            value.setTextColor(getResources().getColor(R.color.sb_red, getTheme()));
            value.setBackgroundResource(R.drawable.bg_badge_off);
            value.setPadding(24, 8, 24, 8);
            list.addView(item);
        }
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
