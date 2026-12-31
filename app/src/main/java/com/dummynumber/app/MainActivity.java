package com.dummynumber.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.content.ClipData;
import android.content.ClipboardManager;

public class MainActivity extends Activity {

    int bg = Color.rgb(11,17,32);
    int card = Color.rgb(23,32,53);
    int blue = Color.rgb(37,99,235);
    int white = Color.WHITE;
    int gray = Color.rgb(160,174,195);

    LinearLayout root;
    String page = "Home";

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        showPage("Home");
    }

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String s, int size, int color) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setPadding(0,6,0,6);
        return t;
    }

    void space(int h) {
        View v = new View(this);
        root.addView(v,new LinearLayout.LayoutParams(1,h));
    }

    void addButton(String s, Runnable action) {
        TextView b = text(s,16,white);
        b.setGravity(Gravity.CENTER);
        b.setTypeface(null,Typeface.BOLD);
        b.setBackground(shape(blue,22));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,58);
        p.bottomMargin = 14;
        root.addView(b,p);
        b.setOnClickListener(v -> action.run());
    }

    void addCard(String title, String desc, String button, Runnable action) {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(1);
        c.setPadding(20,18,20,18);
        c.setBackground(shape(card,24));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,-2);
        p.bottomMargin = 16;
        root.addView(c,p);

        TextView t = text(title,20,white);
        t.setTypeface(null,Typeface.BOLD);
        c.addView(t);

        TextView d = text(desc,14,gray);
        c.addView(d);

        TextView b = text(button,15,Color.rgb(100,190,255));
        b.setTypeface(null,Typeface.BOLD);
        c.addView(b);
        c.setOnClickListener(v -> action.run());
    }

    void showPage(String selected) {
        page = selected;

        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(22,26,22,20);
        root.setBackgroundColor(bg);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(root);
        setContentView(scroll);

        TextView title = text("Dummy Number",29,white);
        title.setTypeface(null,Typeface.BOLD);
        root.addView(title);

        root.addView(text("Temporary Numbers & SMS Inbox",14,gray));
        space(20);

        if(selected.equals("Home")) {
            TextView welcome = text(
                "Your Number. Your Inbox. Your Privacy.",21,white);
            root.addView(welcome);
            space(22);

            addCard("🇮🇳 India Numbers",
                "+91 Temporary Number Service",
                "Explore India →", () -> showPage("India"));

            addCard("🌍 International Numbers",
                "Explore numbers from other countries",
                "Explore Countries →", () -> showPage("International"));

            addCard("📩 SMS Inbox",
                "Check your received messages",
                "Open Inbox →", () -> showPage("Inbox"));

            addCard("📱 My Numbers",
                "Your saved and active numbers",
                "View My Numbers →", () -> showPage("My Numbers"));

        } else if(selected.equals("India")) {
            root.addView(text("🇮🇳 India (+91)",25,white));
            space(12);

            addCard("Indian Numbers",
                "Live +91 numbers will appear here after connecting an SMS provider.",
                "Provider Not Connected", () ->
                Toast.makeText(this,"SMS Provider will be added later",
                Toast.LENGTH_SHORT).show());

            addCard("Temporary Number",
                "Number rental and SMS reception are not active in Demo V1.",
                "Coming Soon", () ->
                Toast.makeText(this,"Coming Soon",Toast.LENGTH_SHORT).show());

        } else if(selected.equals("International")) {
            root.addView(text("🌍 Select Country",24,white));
            space(12);

            addCard("🇺🇸 United States (+1)",
                "Temporary SMS service",
                "Coming Soon", () -> demo());

            addCard("🇬🇧 United Kingdom (+44)",
                "Temporary SMS service",
                "Coming Soon", () -> demo());

            addCard("🇨🇦 Canada (+1)",
                "Temporary SMS service",
                "Coming Soon", () -> demo());

        } else if(selected.equals("Inbox")) {
            root.addView(text("📩 SMS Inbox",25,white));
            space(12);

            addCard("Your Inbox",
                "No messages yet. Real SMS will appear here after provider integration.",
                "Refresh Inbox ↻", () -> demo());

        } else {
            root.addView(text("📱 My Numbers",25,white));
            space(12);

            addCard("Saved Numbers",
                "You haven't added any numbers yet.",
                "Add Number +", () -> showPage("India"));
        }

        space(20);
        root.addView(text("Demo Version 1.1",13,gray));
        root.addView(text("Real numbers and SMS require a provider.",12,gray));

        space(18);

        LinearLayout nav = new LinearLayout(this);
        nav.setOrientation(0);
        nav.setGravity(Gravity.CENTER);
        nav.setBackground(shape(card,22));

        String[] tabs = {"Home","Numbers","Inbox","My Numbers"};

        for(String tab : tabs) {
            TextView b = text(tab,12,white);
            b.setGravity(Gravity.CENTER);
            b.setPadding(8,18,8,18);
            b.setTypeface(null,Typeface.BOLD);

            nav.addView(b,new LinearLayout.LayoutParams(0,-2,1));

            b.setOnClickListener(v -> {
                if(tab.equals("Numbers")) showPage("India");
                else showPage(tab);
            });
        }

        root.addView(nav);
    }

    void demo() {
        Toast.makeText(this,
            "Live SMS service will be connected later.",
            Toast.LENGTH_LONG).show();
    }
}
