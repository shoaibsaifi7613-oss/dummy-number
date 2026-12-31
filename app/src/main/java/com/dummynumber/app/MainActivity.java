package com.dummynumber.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import org.json.JSONArray;
import org.json.JSONObject;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MainActivity extends Activity {

    LinearLayout root;
    TextView status;
    String api = "http://127.0.0.1:3000";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
        loadNumbers();
    }

    void setup() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(25,25,25,25);
        root.setBackgroundColor(Color.rgb(10,18,35));
        setContentView(root);
    }

    TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(Color.WHITE);
        t.setPadding(8,15,8,15);
        return t;
    }

    Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        return b;
    }

    void showHome() {
        setup();
        root.addView(text("DUMMY NUMBER", 28));
        root.addView(text("Temporary Number & SMS Inbox",16));

        Button refresh = button("Refresh Numbers");
        root.addView(refresh);
        refresh.setOnClickListener(v -> loadNumbers());

        status = text("Backend se connect ho raha hai...",16);
        root.addView(status);

        root.addView(text("India +91 Numbers",20));
        root.addView(text("International Numbers",20));
    }

    void loadNumbers() {
        status.setText("Loading numbers...");
        new Thread(() -> {
            try {
                URL url = new URL(api + "/api/numbers");
                HttpURLConnection c = (HttpURLConnection) url.openConnection();
                c.setRequestMethod("GET");
                c.setConnectTimeout(5000);
                c.setReadTimeout(5000);

                BufferedReader r = new BufferedReader(
                    new InputStreamReader(c.getInputStream()));
                StringBuilder result = new StringBuilder();
                String line;
                while ((line = r.readLine()) != null) result.append(line);
                r.close();
                c.disconnect();

                JSONObject data = new JSONObject(result.toString());
                JSONArray numbers = data.getJSONArray("numbers");

                runOnUiThread(() -> {
                    root.removeAllViews();
                    root.addView(text("DUMMY NUMBER",28));
                    root.addView(text("Backend Numbers",20));

                    Button refresh = button("Refresh");
                    root.addView(refresh);
                    refresh.setOnClickListener(v -> loadNumbers());

                    try {
                        for (int i = 0; i < numbers.length(); i++) {
                            JSONObject n = numbers.getJSONObject(i);
                            String id = n.optString("id");
                            String country = n.optString("country");
                            String code = n.optString("code");
                            String number = n.optString("number","Demo Number");

                            Button item = button(country + " " + code +
                                "\n" + number + "\nID: " + id);
                            root.addView(item);
                            item.setOnClickListener(v -> loadInbox(id));
                        }
                    } catch (org.json.JSONException e) {
                        root.addView(text("JSON Error: " + e.getMessage(),14));
                    }

                    root.addView(text(
                        "Numbers Backend se load hue. Number par tap karke Inbox dekho.",
                        14));
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    status.setText("Backend connect nahi hua!\n" +
                        "Termux me node server.js chalao.\n" +
                        e.getMessage());
                });
            }
        }).start();
    }

    void loadInbox(String id) {
        setup();
        root.addView(text("SMS INBOX",26));
        root.addView(text("Number ID: " + id,16));

        Button back = button("Back to Numbers");
        root.addView(back);
        back.setOnClickListener(v -> {
            showHome();
            loadNumbers();
        });

        TextView result = text("Inbox loading...",18);
        root.addView(result);

        new Thread(() -> {
            try {
                URL url = new URL(api + "/api/inbox/" + id);
                HttpURLConnection c = (HttpURLConnection) url.openConnection();
                c.setConnectTimeout(5000);
                c.setReadTimeout(5000);

                BufferedReader r = new BufferedReader(
                    new InputStreamReader(c.getInputStream()));
                StringBuilder s = new StringBuilder();
                String line;
                while ((line = r.readLine()) != null) s.append(line);
                r.close();
                c.disconnect();

                JSONObject data = new JSONObject(s.toString());
                JSONArray messages = data.optJSONArray("messages");
                StringBuilder display = new StringBuilder();

                if (messages == null || messages.length() == 0) {
                    display.append("Abhi koi SMS nahi hai.\n");
                } else {
                    for (int i=0; i<messages.length(); i++) {
                        display.append(messages.getJSONObject(i).toString());
                        display.append("\n\n");
                    }
                }

                String output = display.toString();
                runOnUiThread(() -> result.setText(output));

            } catch (Exception e) {
                runOnUiThread(() ->
                    result.setText("Inbox load nahi hua: " + e.getMessage()));
            }
        }).start();
    }
}
