package com.generated.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class SettingsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout rootLayout = new LinearLayout(this);
        rootLayout.setOrientation(LinearLayout.VERTICAL);
        rootLayout.setBackgroundColor(0xFF12121A);
        rootLayout.setPadding(32, 32, 32, 32);
        rootLayout.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        // Top bar
        LinearLayout topBar = new LinearLayout(this);
        topBar.setOrientation(LinearLayout.HORIZONTAL);
        topBar.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        topBar.setGravity(Gravity.CENTER_VERTICAL);

        Button btnBack = new Button(this);
        btnBack.setText("← חזור");
        btnBack.setTextColor(0xFFFFFFFF);
        btnBack.setBackgroundColor(0x00000000);
        btnBack.setTextSize(16);
        btnBack.setOnClickListener(v -> finish());
        topBar.addView(btnBack);

        TextView titleText = new TextView(this);
        titleText.setText(R.string.title_settings);
        titleText.setTextColor(0xFFFFFFFF);
        titleText.setTextSize(20);
        titleText.setTypeface(null, android.graphics.Typeface.BOLD);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        titleText.setLayoutParams(titleParams);
        titleText.setGravity(Gravity.CENTER);
        topBar.addView(titleText);

        View placeholder = new View(this);
        placeholder.setLayoutParams(new LinearLayout.LayoutParams(80, ViewGroup.LayoutParams.WRAP_CONTENT));
        topBar.addView(placeholder);

        rootLayout.addView(topBar);

        // Card container
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundResource(R.drawable.bg_card);
        card.setPadding(32, 48, 32, 48);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cardParams.setMargins(0, 32, 0, 0);
        card.setLayoutParams(cardParams);

        TextView tvDark = new TextView(this);
        tvDark.setText(R.string.label_dark_mode);
        tvDark.setTextColor(0xFFFFFFFF);
        tvDark.setTextSize(16);
        card.addView(tvDark);

        TextView tvSub = newTextViewSub("האפליקציה פועלת במצב עיצוב כהה מודרני כברירת מחדל.");
        card.addView(tvSub);

        rootLayout.addView(card);
        setContentView(rootLayout);
    }

    private TextView newTextViewSub(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextColor(0xFF888899);
        tv.setTextSize(13);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        p.setMargins(0, 12, 0, 0);
        tv.setLayoutParams(p);
        return tv;
    }
}
