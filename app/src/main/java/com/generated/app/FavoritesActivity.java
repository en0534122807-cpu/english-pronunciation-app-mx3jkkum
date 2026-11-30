package com.generated.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import java.util.List;

public class FavoritesActivity extends Activity {

    private DatabaseHelper dbHelper;
    private ListView listView;
    private TextView emptyView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dbHelper = new DatabaseHelper(this);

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
        titleText.setText(R.string.title_favorites);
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

        // Empty state
        emptyView = new TextView(this);
        emptyView.setText(R.string.msg_no_favorites);
        emptyView.setTextColor(0xFF888899);
        emptyView.setTextSize(16);
        emptyView.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams emptyParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        emptyView.setLayoutParams(emptyParams);
        rootLayout.addView(emptyView);

        // List View
        listView = new ListView(this);
        listView.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        listView.setDivider(null);
        rootLayout.addView(listView);

        setContentView(rootLayout);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFavorites();
    }

    private void loadFavorites() {
        List<String> favorites = dbHelper.getFavorites();
        if (favorites.isEmpty()) {
            emptyView.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
        } else {
            emptyView.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, favorites);
            listView.setAdapter(adapter);
            listView.setOnItemClickListener((parent, view, position, id) -> {
                String word = favorites.get(position);
                Intent intent = new Intent(FavoritesActivity.this, PronounceActivity.class);
                intent.putExtra("WORD", word);
                startActivity(intent);
            });
        }
    }
}
