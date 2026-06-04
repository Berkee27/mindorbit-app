package com.example.mindorbit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.example.mindorbit.R;

/**
 * Controller for the Result Screen.
 * Retrieves the dominant category index, binds corresponding localized content from
 * resources, colors the title dynamically based on category, and handles test resets.
 */
public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Bind Views
        TextView tvEmoji = findViewById(R.id.tv_result_emoji);
        TextView tvTitle = findViewById(R.id.tv_result_title);
        TextView tvDesc = findViewById(R.id.tv_result_desc);
        Button btnReset = findViewById(R.id.btn_reset);

        // Get dominant category from intent
        int dominantCategory = getIntent().getIntExtra("dominant_category", 3);

        // Populate details from resource strings
        displayResult(dominantCategory, tvEmoji, tvTitle, tvDesc);

        // Set Reset Click Listener
        btnReset.setOnClickListener(v -> {
            // Clean navigation stack and return back to Welcome Screen
            Intent intent = new Intent(ResultActivity.this, WelcomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    /**
     * Dynamically pulls matching strings and colors for the category, then displays them.
     */
    private void displayResult(int categoryIndex, TextView tvEmoji, TextView tvTitle, TextView tvDesc) {
        String packageName = getPackageName();

        // 1. Resolve resource IDs
        int emojiResId = getResources().getIdentifier("result_emoji_" + categoryIndex, "string", packageName);
        int titleResId = getResources().getIdentifier("result_title_" + categoryIndex, "string", packageName);
        int descResId = getResources().getIdentifier("result_desc_" + categoryIndex, "string", packageName);

        // 2. Load texts
        String emoji = getString(emojiResId);
        String title = getString(titleResId);
        String desc = getString(descResId);

        // 3. Set text views
        tvEmoji.setText(emoji);
        tvTitle.setText(title);
        tvDesc.setText(desc);

        // 4. Style Title dynamically based on category for enhanced visual hierarchy
        int accentColor;
        switch (categoryIndex) {
            case 0: // Stress
                accentColor = ContextCompat.getColor(this, R.color.state_stress);
                break;
            case 1: // Fatigue
                accentColor = ContextCompat.getColor(this, R.color.state_fatigue);
                break;
            case 2: // Focus
                accentColor = ContextCompat.getColor(this, R.color.state_focus);
                break;
            case 3: // Calm
            default:
                accentColor = ContextCompat.getColor(this, R.color.state_calm);
                break;
        }
        tvTitle.setTextColor(accentColor);
    }
}
