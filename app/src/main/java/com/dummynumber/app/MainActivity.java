package com.dummynumber.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.content.ClipData;
import android.content.ClipboardManager;

public class MainActivity extends Activity {

    LinearLayout root;
    int bg = Color.rgb(11,17,32);
    int blue = Color.rgb(37,99,235);
    int white = Color.WHITE;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        home();
    }

    TextView text(String s, int size) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(white);
        return t;
    }

    void home() {
        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(24,24,24,24);
        root.setBackgroundColor(bg);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);

        TextView title = text("Dummy Number",28);
        title.setTypeface(null,Typeface.BOLD);
        root.addView(title);

        root.addView(text("Temporary Numbers & SMS Inbox",14));
        space();

        TextView welcome = text("Your Number. Your Inbox. Your Privacy.",18);
        root.addView(welcome);
        space();

        addButton("🇮🇳  India  (+91)", () -> numbers("India"));
        addButton("🌍  International Numbers", () -> numbers("International"));
        addButton("📩  SMS Inbox", () -> inbox());
        addButton("📱  My Numbers", () -> numbers("My Numbers"));

        space();
        root.addView(text("Demo Version 1.0",13));
        root.addView(text("Real SMS service will be added later.",12));
    }

    void space() {
        View v = new View(this);
        root.addView(v,new LinearLayout.LayoutParams(1,20));
    }

    void addButton(String s, Runnable r) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextColor(white);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(blue));
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,65);
        p.bottomMargin = 14;
        root.addView(b,p);
        b.setOnClickListener(v -> r.run());
    }

    void numbers(String country) {
        root.removeAllViews();
        root.addView(text(country + " Numbers",25));
        space();
        root.addView(text("No real numbers connected yet.",16));
        root.addView(text("Provider integration will be added in a future version.",13));
        addButton("Back to Home", () -> home());
    }

    void inbox() {
        root.removeAllViews();
        root.addView(text("SMS Inbox",26));
        space();
        root.addView(text("No messages received.",16));
        root.addView(text("Real SMS inbox will work after provider integration.",13));
        addButton("Back to Home", () -> home());
    }
}
