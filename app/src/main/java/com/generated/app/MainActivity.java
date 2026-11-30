package com.generated.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class MainActivity extends Activity {

    private DatabaseHelper dbHelper;
    private AutoCompleteTextView autoCompleteWord;
    private Button btnPronounce;
    private LinearLayout navHistory, navFavorites, navVoiceSettings, navSettings, navAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        dbHelper = new DatabaseHelper(this);
        
        LinearLayout rootLayout = new LinearLayout(this);
        rootLayout.setOrientation(LinearLayout.VERTICAL);
        rootLayout.setBackgroundColor(0xFF12121A);
        rootLayout.setPadding(32, 32, 32, 32);
        rootLayout.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        // Header Title
        TextView titleText = new TextView(this);
        titleText.setText(R.string.app_name);
        titleText.setTextColor(0xFFFFFFFF);
        titleText.setTextSize(26);
        titleText.setTypeface(null, android.graphics.Typeface.BOLD);
        titleText.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        titleParams.setMargins(0, 32, 0, 48);
        titleText.setLayoutParams(titleParams);
        rootLayout.addView(titleText);

        // Card Container for Input
        LinearLayout cardLayout = new LinearLayout(this);
        cardLayout.setOrientation(LinearLayout.VERTICAL);
        cardLayout.setBackgroundResource(R.drawable.bg_card);
        cardLayout.setPadding(32, 48, 32, 48);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cardParams.setMargins(0, 0, 0, 32);
        cardLayout.setLayoutParams(cardParams);

        // Subtitle inside card
        TextView subTitle = new TextView(this);
        subTitle.setText("הקלד מילה באנגלית או בחר מהרשימה:");
        subTitle.setTextColor(0xFFAAAAAA);
        subTitle.setTextSize(14);
        subTitle.setPadding(0, 0, 0, 16);
        cardLayout.addView(subTitle);

        // AutoCompleteTextView for Word Search
        autoCompleteWord = new AutoCompleteTextView(this);
        autoCompleteWord.setHint(R.string.hint_search_word);
        autoCompleteWord.setHintTextColor(0xFF777788);
        autoCompleteWord.setTextColor(0xFFFFFFFF);
        autoCompleteWord.setTextSize(18);
        autoCompleteWord.setPadding(24, 24, 24, 24);
        autoCompleteWord.setBackgroundResource(R.drawable.bg_search);
        autoCompleteWord.setDropDownBackgroundDrawable(getDrawable(R.drawable.bg_card));
        autoCompleteWord.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        LinearLayout.LayoutParams inputParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        inputParams.setMargins(0, 0, 0, 32);
        autoCompleteWord.setLayoutParams(inputParams);
        cardLayout.addView(autoCompleteWord);

        // Pronounce Button
        btnPronounce = new Button(this);
        btnPronounce.setText(R.string.btn_pronounce);
        btnPronounce.setTextColor(0xFFFFFFFF);
        btnPronounce.setTextSize(16);
        btnPronounce.setTypeface(null, android.graphics.Typeface.BOLD);
        btnPronounce.setBackgroundResource(R.drawable.bg_button);
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 140);
        btnPronounce.setLayoutParams(btnParams);
        cardLayout.addView(btnPronounce);

        rootLayout.addView(cardLayout);

        // Navigation Grid / Menu items for additional screens
        LinearLayout menuCard = new LinearLayout(this);
        menuCard.setOrientation(LinearLayout.VERTICAL);
        menuCard.setBackgroundResource(R.drawable.bg_card);
        menuCard.setPadding(24, 24, 24, 24);
        menuCard.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        navHistory = createMenuItem(menuCard, "היסטוריית מילים", "צפה במילים שחופשו לאחרונה");
        navFavorites = createMenuItem(menuCard, "מועדפים", "המילים השמורות שלך");
        navVoiceSettings = createMenuItem(menuCard, "הגדרות קוליות", "מהירות וגובה דיבור");
        navSettings = createMenuItem(menuCard, "הגדרות", "הגדרות כלליות");
        navAbout = createMenuItem(menuCard, "אודות", "מידע על האפליקציה");

        rootLayout.addView(menuCard);

        setContentView(rootLayout);

        setupAutoComplete();

        btnPronounce.setOnClickListener(v -> {
            String word = autoCompleteWord.getText().toString().trim();
            if (word.isEmpty()) {
                Toast.makeText(MainActivity.this, "נא להקליד או לבחור מילה", Toast.LENGTH_SHORT).show();
                return;
            }
            openPronounceScreen(word);
        });

        navHistory.setOnClickListener(v -> startActivity(new Intent(this, HistoryActivity.class)));
        navFavorites.setOnClickListener(v -> startActivity(new Intent(this, FavoritesActivity.class)));
        navVoiceSettings.setOnClickListener(v -> startActivity(new Intent(this, VoiceSettingsActivity.class)));
        navSettings.setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));
        navAbout.setOnClickListener(v -> startActivity(new Intent(this, AboutActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        setupAutoComplete();
    }

    private void setupAutoComplete() {
        List<String> words = dbHelper.getAllWords();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, words);
        autoCompleteWord.setAdapter(adapter);
        autoCompleteWord.setThreshold(1);
        autoCompleteWord.setOnItemClickListener((parent, view, position, id) -> {
            String selectedWord = (String) parent.getItemAtPosition(position);
            openPronounceScreen(selectedWord);
        });
    }

    private void openPronounceScreen(String word) {
        dbHelper.logSearch(word);
        Intent intent = new Intent(MainActivity.this, PronounceActivity.class);
        intent.putExtra("WORD", word);
        startActivity(intent);
    }

    private LinearLayout createMenuItem(LinearLayout parent, String title, String subtitle) {
        LinearLayout itemLayout = new LinearLayout(this);
        itemLayout.setOrientation(LinearLayout.VERTICAL);
        itemLayout.setPadding(24, 20, 24, 20);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 0, 0, 12);
        itemLayout.setLayoutParams(params);
        itemLayout.setBackgroundResource(R.drawable.bg_search);

        TextView tvTitle = new TextView(this);
        tvTitle.setText(title);
        tvTitle.setTextColor(0xFFFFFFFF);
        tvTitle.setTextSize(16);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        itemLayout.addView(tvTitle);

        TextView tvSub = new TextView(this);
        tvSub.setText(subtitle);
        tvSub.setTextColor(0xFF888899);
        tvSub.setTextSize(12);
        itemLayout.addView(tvSub);

        parent.addView(itemLayout);
        return itemLayout;
    }
}
