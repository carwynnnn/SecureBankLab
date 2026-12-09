package com.lab.securebank.service;

import com.lab.securebank.model.Transaction;
import com.lab.securebank.model.User;
import com.lab.securebank.utils.AppConstants;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Nguon du lieu duy nhat (trong bo nho) cho Dashboard, Transaction va History.
 *
 * Giao dich mau LAB-002 chi la ban ghi minh hoa trong lich su: no duoc nap mot lan
 * khi khoi tao phien va KHONG tru tien vao so du ban dau (50.000.000 VNĐ).
 */
public class BankService {

    private static BankService instance;

    private final User user = new User(
            AppConstants.DEMO_USERNAME,
            AppConstants.DEMO_DISPLAY_NAME,
            AppConstants.DEMO_ACCOUNT_NUMBER);
    private final List<Transaction> transactions = new ArrayList<>();
    private long balance;
    private int nextTransactionNumber;

    private BankService() {
        resetSession();
    }

    public static synchronized BankService getInstance() {
        if (instance == null) {
            instance = new BankService();
        }
        return instance;
    }

    // ---- Cac gia tri nghiep vu mo phong (muc tieu phan tich Smali o Lab 5) ----

    public long getDemoBalance() {
        return AppConstants.INITIAL_BALANCE;
    }

    public int getDemoFee() {
        return AppConstants.TRANSFER_FEE;
    }

    public int getDemoScore() {
        return AppConstants.SECURITY_SCORE;
    }

    public String getAppStatus() {
        return AppConstants.APP_STATUS;
    }

    public String classifyScore(int score) {
        if (score >= 80) {
            return "PASS";
        }
        return "FAIL";
    }

    // ---- Phien lam viec ----

    /** Dat lai so du va lich su ve trang thai ban dau (goi khi Logout). */
    public synchronized void resetSession() {
        balance = getDemoBalance();
        transactions.clear();
        transactions.add(new Transaction(
                AppConstants.SAMPLE_TRANSACTION_ID,
                AppConstants.TYPE_TRANSFER,
                "Người nhận mẫu",
                "9876543210",
                AppConstants.BANKS[1],
                "Giao dịch minh họa",
                500000L,
                getDemoFee(),
                "08/12/2026 09:15:00",
                AppConstants.STATUS_SUCCESS));
        nextTransactionNumber = 3;
    }

    // ---- Dang nhap ----

    public boolean login(String username, String password) {
        return AppConstants.DEMO_USERNAME.equals(username)
                && AppConstants.DEMO_PASSWORD.equals(password);
    }

    // ---- Truy van ----

    public User getUser() {
        return user;
    }

    public synchronized long getBalance() {
        return balance;
    }

    public int getFee() {
        return getDemoFee();
    }

    /** Moi nhat truoc. */
    public synchronized List<Transaction> getTransactions() {
        return Collections.unmodifiableList(new ArrayList<>(transactions));
    }

    // ---- Chuyen tien ----

    public boolean hasSufficientBalance(long amount) {
        return amount + getFee() <= getBalance();
    }

    /**
     * Thuc hien chuyen tien mo phong. Tra ve null neu so tien khong hop le hoac khong du so du
     * (khi do khong tru tien va khong ghi lich su).
     */
    public synchronized Transaction executeTransfer(String recipientName, String recipientAccount,
                                                    String bank, String note, long amount) {
        int fee = getFee();
        if (amount <= 0 || amount + fee > balance) {
            return null;
        }
        balance -= amount + fee;

        String id = String.format(Locale.US, "LAB-%03d", nextTransactionNumber++);
        String time = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.US).format(new Date());
        Transaction tx = new Transaction(id, AppConstants.TYPE_TRANSFER, recipientName,
                recipientAccount, bank, note, amount, fee, time, AppConstants.STATUS_SUCCESS);
        transactions.add(0, tx);
        return tx;
    }
}
