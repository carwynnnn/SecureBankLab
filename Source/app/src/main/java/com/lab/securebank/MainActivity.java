package com.lab.securebank;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.lab.securebank.service.BankService;
import com.lab.securebank.utils.UiUtil;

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
        String username = etUser.getText().toString().trim();
        String password = etPass.getText().toString();

        if (username.isEmpty()) {
            showError("Vui lòng nhập tên đăng nhập");
            etUser.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            showError("Vui lòng nhập mật khẩu");
            etPass.requestFocus();
            return;
        }
        if (BankService.getInstance().login(username, password)) {
            tvError.setVisibility(View.GONE);
            Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, DashboardActivity.class));
            finish();
        } else {
            showError("Tên đăng nhập hoặc mật khẩu không đúng");
        }
    }

    private void showError(String message) {
        tvError.setText(message);
        tvError.setVisibility(View.VISIBLE);
    }
}
