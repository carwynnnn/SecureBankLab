package com.lab.securebank;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.lab.securebank.security.SecurityInfo;
import com.lab.securebank.utils.UiUtil;

public class SecurityActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_security);
        UiUtil.setupEdgeToEdge(this, findViewById(R.id.root), findViewById(R.id.header));

        ((TextView) findViewById(R.id.tvScore)).setText(SecurityInfo.getScore() + "/100");
        ((TextView) findViewById(R.id.tvAppStatus)).setText(SecurityInfo.getApplicationStatus());
        ((TextView) findViewById(R.id.tvVersion)).setText(SecurityInfo.getVersion());
        ((TextView) findViewById(R.id.tvRating))
                .setText("Xếp loại mô phỏng: " + SecurityInfo.getRating());

        LinearLayout list = findViewById(R.id.listContainer);
        LayoutInflater inflater = LayoutInflater.from(this);
        for (SecurityInfo.Item item : SecurityInfo.getItems()) {
            View row = inflater.inflate(R.layout.item_row, list, false);
            ((TextView) row.findViewById(R.id.tvIcon)).setText(item.icon);
            ((TextView) row.findViewById(R.id.tvLabel)).setText(item.name);
            ((TextView) row.findViewById(R.id.tvSub)).setText(item.meaning);
            TextView status = row.findViewById(R.id.tvValue);
            status.setText(item.status);
            status.setTextSize(11);
            status.setTextColor(getResources().getColor(R.color.sb_red, getTheme()));
            status.setBackgroundResource(R.drawable.bg_badge_off);
            status.setPadding(24, 8, 24, 8);
            list.addView(row);
        }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnHome).setOnClickListener(v -> finish());
    }
}
