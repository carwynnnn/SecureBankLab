package com.lab.securebank.utils;

/** Tap trung hang so cua SecureBank V1 (theo dac ta). */
public final class AppConstants {

    private AppConstants() { }

    public static final String APP_NAME = "SecureBank";
    public static final String APP_VERSION = "V1";
    public static final String APP_STATUS = "Original";
    public static final String PACKAGE_NAME = "com.lab.securebank";
    public static final String CURRENCY = "VNĐ";

    public static final long INITIAL_BALANCE = 50000000L;
    public static final int TRANSFER_FEE = 10000;
    public static final int SECURITY_SCORE = 100;

    public static final String DEMO_USERNAME = "demo_user";
    public static final String DEMO_PASSWORD = "demo123";
    public static final String DEMO_DISPLAY_NAME = "Demo User";
    public static final String DEMO_ACCOUNT_NUMBER = "0123456789";

    public static final String SAMPLE_TRANSACTION_ID = "LAB-002";

    public static final String TYPE_TRANSFER = "Transfer";
    public static final String TYPE_DEPOSIT = "Deposit";
    public static final String STATUS_SUCCESS = "Success";
    public static final String STATUS_FAILED = "Failed";

    /** Danh sach ngan hang gia lap. */
    public static final String[] BANKS = {
            "SecureBank",
            "Ngân hàng Demo A",
            "Ngân hàng Demo B",
            "Ngân hàng Demo C"
    };
}
