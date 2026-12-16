package com.diamondhost.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(15, 18, 28));

        TextView title = new TextView(this);
        title.setText("💎 DIAMOND LAUNCHER");
        title.setTextSize(27);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("Minecraft Java Launcher for Android");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(15);

        Button version = new Button(this);
        version.setText("Select Minecraft Version");

        Button login = new Button(this);
        login.setText("Microsoft Account Login");

        Button launch = new Button(this);
        launch.setText("LAUNCH GAME");

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(version);
        layout.addView(login);
        layout.addView(launch);

        setContentView(layout);
    }
}
