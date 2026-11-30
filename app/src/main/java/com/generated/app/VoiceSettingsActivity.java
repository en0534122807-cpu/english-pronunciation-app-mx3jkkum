package com.generated.app;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

public class VoiceSettingsActivity extends Activity {

    private SharedPreferences prefs;
    private TtsManager ttsManager;
    private SeekBar seekRate, seekPitch;
    private TextView tvRateVal, tvPitchVal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefs = getSharedPreferences("app_prefs", Context.MODE_PRIVATE);
        ttsManager = TtsManager.getInstance(this);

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
        titleText.setText(R.string.title_voice_settings);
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

        // Speech Rate Control
        TextView lblRate = new TextView(this);
        lblRate.setText(R.string.label_speech_rate);
        lblRate.setTextColor(0xFFFFFFFF);
        lblRate.setTextSize(16);
        card.addView(lblRate);

        tvRateVal = new TextView(this);
        tvRateVal.setTextColor(0xFFAAAAAA);
        tvRateVal.setTextSize(14);
        card.addView(tvRateVal);

        seekRate = new SeekBar(this);
        seekRate.setMax(15); // 0.5x to 2.0x (offset 5 -> 0.5 to 2.0)
        LinearLayout.LayoutParams seekParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        seekParams.setMargins(0, 16, 0, 32);
        seekRate.setLayoutParams(seekParams);
        card.addView(seekRate);

        // Pitch Control
        TextView lblPitch = new TextView(this);
        lblPitch.setText(R.string.label_pitch);
        lblPitch.setTextColor(0xFFFFFFFF);
        lblPitch.setTextSize(16);
        card.addView(lblPitch);

        tvPitchVal = new TextView(this);
        tvPitchVal.setTextColor(0xFFAAAAAA);
        tvPitchVal.setTextSize(14);
        card.addView(tvPitchVal);

        seekPitch = new SeekBar(this);
        seekPitch.setMax(15); // 0.5x to 2.0x
        seekPitch.setLayoutParams(seekParams);
        card.addView(seekPitch);

        // Save Button
        Button btnSave = new Button(this);
        btnSave.setText("שמור והחל");
        btnSave.setTextColor(0xFFFFFFFF);
        btnSave.setTextSize(16);
        btnSave.setTypeface(null, android.graphics.Typeface.BOLD);
        btnSave.setBackgroundResource(R.drawable.bg_button);
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 140);
        btnParams.setMargins(0, 32, 0, 0);
        btnSave.setLayoutParams(btnParams);
        card.addView(btnSave);

        rootLayout.addView(card);
        setContentView(rootLayout);

        // Load saved values
        float savedRate = prefs.getFloat("speech_rate", 1.0f);
        float savedPitch = prefs.getFloat("speech_pitch", 1.0f);

        seekRate.setProgress((int)((savedRate - 0.5f) * 10));
        tvRateVal.setText(String.format("ערך: %.1f", savedRate));

        seekPitch.setProgress((int)((savedPitch - 0.5f) * 10));
        tvPitchVal.setText(String.format("ערך: %.1f", savedPitch));

        seekRate.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float val = 0.5f + (progress / 10.0f);
                tvRateVal.setText(String.format("ערך: %.1f", val));
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        seekPitch.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float val = 0.5f + (progress / 10.0f);
                tvPitchVal.setText(String.format("ערך: %.1f", val));
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        btnSave.setOnClickListener(v -> {
            float rateVal = 0.5f + (seekRate.getProgress() / 10.0f);
            float pitchVal = 0.5f + (seekPitch.getProgress() / 10.0f);

            prefs.edit()
                    .putFloat("speech_rate", rateVal)
                    .putFloat("speech_pitch", pitchVal)
                    .apply();

            ttsManager.applySettings(this);
            Toast.makeText(this, "ההגדרות נשמרו בהצלחה", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
