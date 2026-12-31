package com.dummynumber.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.SharedPreferences;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    int bg = Color.rgb(11,17,32);
    int card = Color.rgb(23,32,53);
    int blue = Color.rgb(37,99,235);
    int white = Color.WHITE;
    int gray = Color.rgb(160,174,195);

    LinearLayout root;
    SharedPreferences prefs;

    String[] numbers = {
        "+91 00000 00001",
        "+91 00000 00002",
        "+91 00000 00003"
    };

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("DummyNumbers", MODE_PRIVATE);
        home();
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

    void setup(String title) {
        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(22,24,22,20);
        root.setBackgroundColor(bg);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);

        TextView heading = text(title,27,white);
        heading.setTypeface(null,Typeface.BOLD);
        root.addView(heading);

        root.addView(text("Dummy Number | Demo Version 1.2",13,gray));
        space(18);
    }

    void space(int h) {
        View v = new View(this);
        root.addView(v,new LinearLayout.LayoutParams(1,h));
    }

    void button(String label, Runnable action) {
        TextView b = text(label,16,white);
        b.setGravity(Gravity.CENTER);
        b.setTypeface(null,Typeface.BOLD);
        b.setBackground(shape(blue,20));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,56);
        p.bottomMargin = 12;

        root.addView(b,p);
        b.setOnClickListener(v -> action.run());
    }

    void addCard(String title, String desc, Runnable action) {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(1);
        c.setPadding(18,16,18,16);
        c.setBackground(shape(card,22));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,-2);
        p.bottomMargin = 14;
        root.addView(c,p);

        TextView t = text(title,19,white);
        t.setTypeface(null,Typeface.BOLD);
        c.addView(t);

        c.addView(text(desc,14,gray));
        c.addView(text("Tap to Open →",14,Color.rgb(100,190,255)));

        c.setOnClickListener(v -> action.run());
    }

    void home() {
        setup("Dummy Number");
        root.addView(text(
            "Your Number. Your Inbox. Your Privacy.",20,white));

        root.addView(text(
            "Temporary Number & SMS Demo",14,gray));

        space(22);

        addCard("🇮🇳 India (+91)",
            "Explore Indian Demo Numbers",
            () -> india());

        addCard("🌍 International",
            "International Number Demo",
            () -> international());

        addCard("📩 SMS Inbox",
            "View Test Messages and OTP",
            () -> inbox());

        addCard("📱 My Numbers",
            "View your saved Demo Numbers",
            () -> myNumbers());

        space(15);

        root.addView(text(
            "Demo numbers are not real phone numbers.",
            13,gray));
    }

    void india() {
        setup("🇮🇳 India Numbers");

        root.addView(text(
            "Country Code: +91",18,white));

        root.addView(text(
            "Demo numbers only. Live SMS is not connected.",
            13,gray));

        space(15);

        for(String number : numbers) {
            addCard(number,
                "Demo Number | SMS Provider Not Connected",
                () -> numberDetails(number));
        }

        button("Back to Home", () -> home());
    }

    void numberDetails(String number) {
        setup("Demo Number Details");

        root.addView(text(number,25,white));
        root.addView(text("Demo Only — Not a Real SIM",14,gray));

        space(18);

        button("📋 Copy Number", () -> {
            ClipboardManager cm =
                (ClipboardManager)getSystemService(CLIPBOARD_SERVICE);
            cm.setPrimaryClip(ClipData.newPlainText("Number",number));
            Toast.makeText(this,"Demo Number Copied",
                Toast.LENGTH_SHORT).show();
        });

        button("⭐ Save Number", () -> {
            prefs.edit().putString("saved",number).apply();
            Toast.makeText(this,"Saved Successfully",
                Toast.LENGTH_SHORT).show();
        });

        button("📩 Open SMS Inbox", () -> inbox());

        button("Back", () -> india());
    }

    void international() {
        setup("🌍 International");

        addCard("🇺🇸 United States (+1)",
            "Demo Service | Live Numbers Coming Soon",
            () -> demo());

        addCard("🇬🇧 United Kingdom (+44)",
            "Demo Service | Live Numbers Coming Soon",
            () -> demo());

        addCard("🇨🇦 Canada (+1)",
            "Demo Service | Live Numbers Coming Soon",
            () -> demo());

        button("Back to Home", () -> home());
    }

    void inbox() {
        setup("📩 SMS Inbox");

        root.addView(text("Test Messages",19,white));

        space(15);

        addCard("Dummy Number Verification",
            "TEST OTP: 123456\nThis is a sample message, not a real OTP.",
            () -> copyOTP());

        addCard("Welcome to Dummy Number",
            "Your Demo SMS Inbox is ready.",
            () -> demo());

        button("Refresh Inbox ↻", () -> inbox());

        button("Back to Home", () -> home());
    }

    void copyOTP() {
        ClipboardManager cm =
            (ClipboardManager)getSystemService(CLIPBOARD_SERVICE);

        cm.setPrimaryClip(
            ClipData.newPlainText("OTP","123456"));

        Toast.makeText(this,
            "Test OTP Copied",Toast.LENGTH_SHORT).show();
    }

    void myNumbers() {
        setup("📱 My Numbers");

        String saved = prefs.getString("saved","");

        if(saved.isEmpty()) {
            root.addView(text("No saved numbers.",16,gray));
        } else {
            addCard(saved,
                "Saved Demo Number",
                () -> numberDetails(saved));

            button("Remove Saved Number", () -> {
                prefs.edit().remove("saved").apply();
                myNumbers();
            });
        }

        button("Browse India Numbers", () -> india());
        button("Back to Home", () -> home());
    }

    void demo() {
        Toast.makeText(this,
            "Live SMS Provider will be connected later.",
            Toast.LENGTH_LONG).show();
    }
}
