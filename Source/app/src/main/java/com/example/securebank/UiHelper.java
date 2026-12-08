
package com.example.securebank;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class UiHelper {

    // Bảng màu SecureBank
    public static final int GREEN =
            Color.rgb(8, 123, 85);

    public static final int GREEN_LIGHT =
            Color.rgb(10, 168, 121);

    public static final int BACKGROUND =
            Color.rgb(245, 249, 247);

    public static final int WHITE = Color.WHITE;

    public static final int TEXT =
            Color.rgb(35, 45, 40);

    public static final int GRAY =
            Color.rgb(130, 140, 135);

    // Chuyển dp sang pixel
    public static int dp(Context context, int value) {
        return (int) (value *
                context.getResources()
                        .getDisplayMetrics().density + 0.5f);
    }

    // Tạo nền bo góc
    public static GradientDrawable rounded(
            int color, int radius, Context context) {

        GradientDrawable drawable =
                new GradientDrawable();

        drawable.setColor(color);
        drawable.setCornerRadius(dp(context, radius));

        return drawable;
    }

    // Tạo tiêu đề
    public static TextView title(
            Context context, String content, int size) {

        TextView text = new TextView(context);

        text.setText(content);
        text.setTextSize(size);
        text.setTextColor(TEXT);
        text.setTypeface(null, Typeface.BOLD);

        return text;
    }

    // Tạo nội dung văn bản
    public static TextView text(
            Context context, String content, int size) {

        TextView text = new TextView(context);

        text.setText(content);
        text.setTextSize(size);
        text.setTextColor(TEXT);

        return text;
    }

    // Tạo nút xanh
    public static Button button(
            Context context, String content) {

        Button button = new Button(context);

        button.setText(content);
        button.setTextColor(WHITE);
        button.setTextSize(15);
        button.setTypeface(null, Typeface.BOLD);
        button.setAllCaps(false);
        button.setGravity(Gravity.CENTER);

        button.setBackground(
                rounded(GREEN, 14, context)
        );

        return button;
    }

    // Tạo ô nhập liệu
    public static EditText input(
            Context context, String hint) {

        EditText editText = new EditText(context);

        editText.setHint(hint);
        editText.setTextSize(15);
        editText.setSingleLine(true);
        editText.setTextColor(TEXT);
        editText.setHintTextColor(GRAY);
        editText.setPadding(
                dp(context, 16),
                dp(context, 12),
                dp(context, 16),
                dp(context, 12)
        );

        editText.setBackground(
                rounded(WHITE, 12, context)
        );

        return editText;
    }

    // Tạo thẻ thông tin
    public static View card(
            Context context) {

        View view = new View(context);

        view.setBackground(
                rounded(WHITE, 18, context)
        );

        return view;
    }
}
