package com.example.mindorbit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;
import com.example.mindorbit.R;

/**
 * Controller for the launcher Welcome screen.
 * Displays intro copy, loads and sets a random motivational quote, and transitions user to the TestActivity.
 */
public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        TextView tvWelcomeQuote = findViewById(R.id.tv_welcome_quote);
        Button btnStart = findViewById(R.id.btn_start);

        // Load and randomize motivational quotes array
        String[] quotes = getResources().getStringArray(R.array.motivational_quotes);
        if (quotes.length > 0) {
            Random random = new Random();
            int randomIndex = random.nextInt(quotes.length);
            tvWelcomeQuote.setText(quotes[randomIndex]);
        }

        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(WelcomeActivity.this, TestActivity.class);
            startActivity(intent);
            // Finish welcome activity so back button from test exits the app directly
            finish();
        });
    }
}
