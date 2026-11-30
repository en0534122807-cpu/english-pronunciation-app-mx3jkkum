package com.generated.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class PronounceActivity extends Activity {

    private String word;
    private TtsManager ttsManager;
    private DatabaseHelper dbHelper;
    private boolean isFav = false;
    private ImageView btnFav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        word = getIntent().getStringExtra("WORD");
        if (word == null) word = "";

        ttsManager = TtsManager.getInstance(this);
        dbHelper = new DatabaseHelper(this);
        isFav = dbHelper.isFavorite(word);

        LinearLayout rootLayout = new LinearLayout(this);
        rootLayout.setOrientation(LinearLayout.VERTICAL);
        rootLayout.setBackgroundColor(0xFF12121A);
        rootLayout.setPadding(32, 32, 32, 32);
        rootLayout.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        // Top bar with Back and Favorite icon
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

        View spacer = new View(this);
        LinearLayout.LayoutParams spacerParams = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        spacer.setLayoutParams(spacerParams);
        topBar.addView(spacer);

        btnFav = new ImageView(this);
        updateFavoriteIcon();
        int pad = 24;
        btnFav.setPadding(pad, pad, pad, pad);
        LinearLayout.LayoutParams favParams = new LinearLayout.LayoutParams(120, 120);
        btnFav.setLayoutParams(favParams);
        btnFav.setOnClickListener(v -> {
            isFav = !isFav;
            dbHelper.setFavorite(word, isFav);
            updateFavoriteIcon();
            Toast.makeText(this, isFav ? R.string.added_to_favorites : R.string.removed_from_favorites, Toast.LENGTH_SHORT).show();
        });
        topBar.addView(btnFav);

        rootLayout.addView(topBar);

        // Center card container
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundResource(R.drawable.bg_card);
        card.setPadding(48, 80, 48, 80);
        card.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1.0f);
        cardParams.setMargins(0, 48, 0, 48);
        card.setLayoutParams(cardParams);

        // Word Display (English LTR)
        TextView tvWord = new TextView(this);
        tvWord.setText(word);
        tvWord.setTextColor(0xFFFFFFFF);
        tvWord.setTextSize(36);
        tvWord.setTypeface(null, android.graphics.Typeface.BOLD);
        tvWord.setGravity(Gravity.CENTER);
        tvWord.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        LinearLayout.LayoutParams wordParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        wordParams.setMargins(0, 0, 0, 60);
        tvWord.setLayoutParams(wordParams);
        card.addView(tvWord);

        // Big Mic / Pronounce Button
        Button btnBigSpeak = new Button(this);
        btnBigSpeak.setText("🔊  השמע הגייה נכונה");
        btnBigSpeak.setTextColor(0xFFFFFFFF);
        btnBigSpeak.setTextSize(18);
        btnBigSpeak.setTypeface(null, android.graphics.Typeface.BOLD);
        btnBigSpeak.setBackgroundResource(R.drawable.bg_button);
        LinearLayout.LayoutParams speakParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 160);
        btnBigSpeak.setLayoutParams(speakParams);
        btnBigSpeak.setOnClickListener(v -> ttsManager.speak(word));
        card.addView(btnBigSpeak);

        rootLayout.addView(card);

        setContentView(rootLayout);

        // Auto speak on open
        ttsManager.speak(word);
    }

    private void updateFavoriteIcon() {
        if (isFav) {
            btnFav.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            btnFav.setImageResource(android.R.drawable.btn_star_big_off);
        }
    }
}
