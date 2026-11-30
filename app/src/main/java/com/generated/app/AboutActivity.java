package com.generated.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class AboutActivity extends Activity {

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
        titleText.setText(R.string.title_about);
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
        card.setPadding(48, 60, 48, 60);
        card.setGravity(Gravity.CENTER_HORIZONTAL);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cardParams.setMargins(0, 32, 0, 0);
        card.setLayoutParams(cardParams);

        TextView tvAppTitle = new TextView(this);
        tvAppTitle.setText(R.string.app_name);
        tvAppTitle.setTextColor(0xFFFFFFFF);
        tvAppTitle.setTextSize(24);
        tvAppTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvAppTitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams tParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tParams.setMargins(0, 0, 0, 32);
        tvAppTitle.setLayoutParams(tParams);
        card.addView(tvAppTitle);

        TextView tvAbout = new TextView(this);
        tvAbout.setText(R.string.about_text);
        tvAbout.setTextColor(0xFFDDDDEE);
        tvAbout.setTextSize(16);
        tvAbout.setGravity(Gravity.CENTER);
        card.addView(tvAbout);

        rootLayout.addView(card);
        setContentView(rootLayout);
    }
}
