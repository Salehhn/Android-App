package com.example.starterapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(32, 32, 32, 32);
        TextView title = new TextView(this);
        title.setText("Welcome to your Android app!");
        title.setTextSize(22);
        title.setGravity(Gravity.CENTER);
        Button button = new Button(this);
        button.setText("Tap to test");
        button.setOnClickListener(v -> title.setText("Success! Your app works."));
        layout.addView(title);
        layout.addView(button);
        setContentView(layout);
    }
}
