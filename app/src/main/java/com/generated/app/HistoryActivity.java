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

public class HistoryActivity extends Activity {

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
        titleText.setText(R.string.title_history);
        titleText.setTextColor(0xFFFFFFFF);
        titleText.setTextSize(20);
        titleText.setTypeface(null, android.graphics.Typeface.BOLD);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        titleText.setLayoutParams(titleParams);
        titleText.setGravity(Gravity.CENTER);
        topBar.addView(titleText);

        Button btnClear = new Button(this);
        btnClear.setText("ניקוי");
        btnClear.setTextColor(0xFFFF5555);
        btnClear.setBackgroundColor(0x00000000);
        btnClear.setTextSize(14);
        btnClear.setOnClickListener(v -> {
            dbHelper.clearHistory();
            loadHistory();
        });
        topBar.addView(btnClear);

        rootLayout.addView(topBar);

        // Empty state view
        emptyView = new TextView(this);
        emptyView.setText(R.string.msg_no_history);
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
        loadHistory();
    }

    private void loadHistory() {
        List<String> history = dbHelper.getHistory();
        if (history.isEmpty()) {
            emptyView.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
        } else {
            emptyView.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, history);
            listView.setAdapter(adapter);
            listView.setOnItemClickListener((parent, view, position, id) -> {
                String word = history.get(position);
                Intent intent = new Intent(HistoryActivity.this, PronounceActivity.class);
                intent.putExtra("WORD", word);
                startActivity(intent);
            });
        }
    }
}
