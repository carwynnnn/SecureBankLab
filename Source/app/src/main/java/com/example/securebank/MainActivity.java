package com.example.securebank;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.securebank.utils.AppConfig;

public class MainActivity extends AppCompatActivity {

    private boolean passwordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etUser = findViewById(R.id.etUser);
        EditText etPass = findViewById(R.id.etPass);
        Button btnToggle = findViewById(R.id.btnToggle);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvError = findViewById(R.id.tvError);

        btnToggle.setOnClickListener(v -> {
            passwordVisible = !passwordVisible;
            if (passwordVisible) {
                etPass.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                btnToggle.setText("ẨN MẬT KHẨU");
            } else {
                etPass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                btnToggle.setText("HIỆN MẬT KHẨU");
            }
            etPass.setSelection(etPass.getText().length());
        });

        btnLogin.setOnClickListener(v -> {
            String user = etUser.getText().toString().trim();
            String pass = etPass.getText().toString();
            if (AppConfig.DEMO_USER.equals(user) && AppConfig.DEMO_PASS.equals(pass)) {
                tvError.setVisibility(View.GONE);
                startActivity(new Intent(this, DashboardActivity.class));
            } else {
                tvError.setVisibility(View.VISIBLE);
            }
        });
    }
}
