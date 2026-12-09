package com.lab.securebank.security;

import com.lab.securebank.service.BankService;
import com.lab.securebank.utils.AppConstants;

import java.util.ArrayList;
import java.util.List;

/** Du lieu trang thai bao mat MO PHONG cua V1 (khong phai ket qua kiem dinh). */
public class SecurityInfo {

    public static class Item {
        public final String icon;
        public final String name;
        public final String status;
        public final String meaning;

        public Item(String icon, String name, String status, String meaning) {
            this.icon = icon;
            this.name = name;
            this.status = status;
            this.meaning = meaning;
        }
    }

    public static final String NOT_ENABLED = "Not enabled";

    public static int getScore() {
        return BankService.getInstance().getDemoScore();
    }

    public static String getRating() {
        BankService svc = BankService.getInstance();
        return svc.classifyScore(svc.getDemoScore());
    }

    public static String getApplicationStatus() {
        return BankService.getInstance().getAppStatus();
    }

    public static String getVersion() {
        return AppConstants.APP_VERSION;
    }

    public static List<Item> getItems() {
        List<Item> items = new ArrayList<>();
        items.add(new Item("✍️", "App Signature Verification", NOT_ENABLED,
                "Chưa kiểm tra chữ ký trong ứng dụng"));
        items.add(new Item("🔍", "App Integrity Check", NOT_ENABLED,
                "Chưa kiểm tra tính toàn vẹn"));
        items.add(new Item("🔒", "Code Obfuscation", NOT_ENABLED,
                "Chưa bật làm rối mã"));
        items.add(new Item("☁️", "Server-side Validation", NOT_ENABLED,
                "Không có máy chủ, dữ liệu xử lý cục bộ"));
        items.add(new Item("📵", "Root Detection", NOT_ENABLED,
                "Chưa phát hiện thiết bị root"));
        return items;
    }
}
