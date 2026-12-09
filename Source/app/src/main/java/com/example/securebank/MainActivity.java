package com.example.securebank;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.securebank.utils.AppConfig;
import com.example.securebank.utils.UiUtil;

public class MainActivity extends AppCompatActivity {

    private boolean passwordVisible = false;
    private EditText etUser;
    private EditText etPass;
    private TextView tvError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        UiUtil.setupEdgeToEdge(this, findViewById(R.id.root), findViewById(R.id.header));

        etUser = findViewById(R.id.etUser);
        etPass = findViewById(R.id.etPass);
        tvError = findViewById(R.id.tvError);
        TextView btnToggle = findViewById(R.id.btnToggle);

        btnToggle.setOnClickListener(v -> {
            passwordVisible = !passwordVisible;
            if (passwordVisible) {
                etPass.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                btnToggle.setText("ẨN");
            } else {
                etPass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                btnToggle.setText("HIỆN");
            }
            etPass.setSelection(etPass.getText().length());
        });

        findViewById(R.id.btnLogin).setOnClickListener(v -> attemptLogin());

        etPass.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                attemptLogin();
                return true;
            }
            return false;
        });
    }

    private void attemptLogin() {
        String user = etUser.getText().toString().trim();
        String pass = etPass.getText().toString();

        if (user.isEmpty() || pass.isEmpty()) {
            showError("Vui lòng nhập đầy đủ thông tin đăng nhập");
            return;
        }
        if (AppConfig.DEMO_USER.equals(user) && AppConfig.DEMO_PASS.equals(pass)) {
            tvError.setVisibility(View.GONE);
            etPass.setText("");
            startActivity(new Intent(this, DashboardActivity.class));
        } else {
            showError("Tên đăng nhập hoặc mật khẩu không đúng");
        }
    }

    private void showError(String message) {
        tvError.setText(message);
        tvError.setVisibility(View.VISIBLE);
    }
}
