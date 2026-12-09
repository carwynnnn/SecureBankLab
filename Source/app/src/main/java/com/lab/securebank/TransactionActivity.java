package com.lab.securebank;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.lab.securebank.model.Transaction;
import com.lab.securebank.service.BankService;
import com.lab.securebank.utils.AppConstants;
import com.lab.securebank.utils.UiUtil;

public class TransactionActivity extends AppCompatActivity {

    private static final int STATE_FORM = 0;
    private static final int STATE_CONFIRM = 1;
    private static final int STATE_RESULT = 2;

    private int state = STATE_FORM;

    private View formCard;
    private View confirmCard;
    private View resultCard;

    private EditText etName;
    private EditText etAccount;
    private Spinner spBank;
    private EditText etAmount;
    private EditText etNote;
    private TextView tvFormError;
    private LinearLayout confirmList;
    private LinearLayout resultList;

    // Du lieu giao dich dang cho xac nhan
    private String pName;
    private String pAccount;
    private String pBank;
    private String pNote;
    private long pAmount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction);
        UiUtil.setupEdgeToEdge(this, findViewById(R.id.root), findViewById(R.id.header));

        formCard = findViewById(R.id.formCard);
        confirmCard = findViewById(R.id.confirmCard);
        resultCard = findViewById(R.id.resultCard);
        etName = findViewById(R.id.etName);
        etAccount = findViewById(R.id.etAccount);
        spBank = findViewById(R.id.spBank);
        etAmount = findViewById(R.id.etAmount);
        etNote = findViewById(R.id.etNote);
        tvFormError = findViewById(R.id.tvFormError);
        confirmList = findViewById(R.id.confirmList);
        resultList = findViewById(R.id.resultList);

        BankService svc = BankService.getInstance();
        ((TextView) findViewById(R.id.tvSource)).setText(
                svc.getUser().getAccountNumber() + " · " + svc.getUser().getDisplayName());
        ((TextView) findViewById(R.id.tvBalanceHint)).setText(
                "Số dư khả dụng: " + UiUtil.formatMoney(svc.getBalance()));
        ((TextView) findViewById(R.id.tvFee)).setText(UiUtil.formatMoney(svc.getFee()));

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.item_spinner, AppConstants.BANKS);
        adapter.setDropDownViewResource(R.layout.item_spinner);
        spBank.setAdapter(adapter);
        spBank.setPopupBackgroundResource(R.drawable.bg_card);

        findViewById(R.id.btnContinue).setOnClickListener(v -> onContinue());
        findViewById(R.id.btnDoConfirm).setOnClickListener(v -> onConfirm());
        findViewById(R.id.btnEdit).setOnClickListener(v -> showState(STATE_FORM));
        findViewById(R.id.btnResHome).setOnClickListener(v -> finish());
        findViewById(R.id.btnResHistory).setOnClickListener(v -> {
            startActivity(new Intent(this, HistoryActivity.class));
            finish();
        });
        findViewById(R.id.btnBack).setOnClickListener(
                v -> getOnBackPressedDispatcher().onBackPressed());

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (state == STATE_CONFIRM) {
                    showState(STATE_FORM);
                } else {
                    finish();
                }
            }
        });
    }

    private void showState(int newState) {
        state = newState;
        formCard.setVisibility(newState == STATE_FORM ? View.VISIBLE : View.GONE);
        confirmCard.setVisibility(newState == STATE_CONFIRM ? View.VISIBLE : View.GONE);
        resultCard.setVisibility(newState == STATE_RESULT ? View.VISIBLE : View.GONE);
    }

    private void showFormError(String message) {
        tvFormError.setText(message);
        tvFormError.setVisibility(View.VISIBLE);
    }

    /** Buoc 3-4: kiem tra du lieu dau vao roi hien the xac nhan. */
    private void onContinue() {
        String name = etName.getText().toString().trim();
        String account = etAccount.getText().toString().trim();
        String amountText = etAmount.getText().toString().trim();

        if (name.isEmpty()) {
            showFormError("Vui lòng nhập tên người nhận");
            etName.requestFocus();
            return;
        }
        if (account.isEmpty()) {
            showFormError("Vui lòng nhập số tài khoản nhận");
            etAccount.requestFocus();
            return;
        }
        if (amountText.isEmpty()) {
            showFormError("Vui lòng nhập số tiền");
            etAmount.requestFocus();
            return;
        }
        long amount = UiUtil.parseAmount(amountText);
        if (amount <= 0) {
            showFormError("Số tiền không hợp lệ. Vui lòng nhập số nguyên lớn hơn 0");
            etAmount.requestFocus();
            return;
        }

        BankService svc = BankService.getInstance();
        long total = amount + svc.getFee();
        if (!svc.hasSufficientBalance(amount)) {
            showFormError("Số dư không đủ. Cần " + UiUtil.formatMoney(total)
                    + ", hiện có " + UiUtil.formatMoney(svc.getBalance()));
            return;
        }

        tvFormError.setVisibility(View.GONE);
        pName = name;
        pAccount = account;
        pBank = (String) spBank.getSelectedItem();
        pNote = etNote.getText().toString().trim();
        pAmount = amount;

        confirmList.removeAllViews();
        UiUtil.addKeyValue(this, confirmList, "Người nhận", pName);
        UiUtil.addKeyValue(this, confirmList, "Số tài khoản", pAccount);
        UiUtil.addKeyValue(this, confirmList, "Ngân hàng", pBank);
        if (!pNote.isEmpty()) {
            UiUtil.addKeyValue(this, confirmList, "Nội dung", pNote);
        }
        UiUtil.addKeyValue(this, confirmList, "Số tiền", UiUtil.formatMoney(pAmount));
        UiUtil.addKeyValue(this, confirmList, "Phí giao dịch", UiUtil.formatMoney(svc.getFee()));
        UiUtil.addKeyValue(this, confirmList, "Tổng tiền trừ", UiUtil.formatMoney(total));
        showState(STATE_CONFIRM);
    }

    /** Buoc 5-7: nguoi dung xac nhan -> ghi nhan giao dich, cap nhat so du va lich su. */
    private void onConfirm() {
        BankService svc = BankService.getInstance();
        Transaction tx = svc.executeTransfer(pName, pAccount, pBank, pNote, pAmount);
        if (tx == null) {
            showState(STATE_FORM);
            showFormError("Giao dịch không hợp lệ hoặc số dư không đủ");
            return;
        }

        resultList.removeAllViews();
        UiUtil.addKeyValue(this, resultList, "Mã giao dịch", tx.getId());
        UiUtil.addKeyValue(this, resultList, "Số tiền", UiUtil.formatMoney(tx.getAmount()));
        UiUtil.addKeyValue(this, resultList, "Phí giao dịch", UiUtil.formatMoney(tx.getFee()));
        UiUtil.addKeyValue(this, resultList, "Tổng tiền trừ", UiUtil.formatMoney(tx.getTotal()));
        UiUtil.addKeyValue(this, resultList, "Trạng thái", tx.getStatus());
        UiUtil.addKeyValue(this, resultList, "Số dư mới", UiUtil.formatMoney(svc.getBalance()));
        showState(STATE_RESULT);
    }
}
