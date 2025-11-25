package com.rog3rb0t.touchgame;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class WelcomeActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        // Set texts from BuildConfig
        TextView welcomeTitle = findViewById(R.id.welcomeTitle);
        TextView instruction1 = findViewById(R.id.instruction1);
        TextView instruction2 = findViewById(R.id.instruction2);
        TextView instruction3 = findViewById(R.id.instruction3);
        TextView instruction4 = findViewById(R.id.instruction4);
        TextView instruction5 = findViewById(R.id.instruction5);
        TextView instruction6 = findViewById(R.id.instruction6);
        Button startButton = findViewById(R.id.startButton);

        welcomeTitle.setText(BuildConfig.WELCOME_TITLE);
        instruction1.setText(BuildConfig.WELCOME_INSTRUCTION_1);
        instruction2.setText(BuildConfig.WELCOME_INSTRUCTION_2);
        instruction3.setText(BuildConfig.WELCOME_INSTRUCTION_3);
        instruction4.setText(BuildConfig.WELCOME_INSTRUCTION_4);
        instruction5.setText(BuildConfig.WELCOME_INSTRUCTION_5);
        instruction6.setText(BuildConfig.WELCOME_INSTRUCTION_6);
        startButton.setText(BuildConfig.WELCOME_BUTTON_TEXT);

        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(WelcomeActivity.this, GameActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
