package com.example.mindorbit;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import com.example.mindorbit.R;

/**
 * Controller for the Test Screen.
 * Dynamically loads questions/options from XML resources, runs the PsychologyEngine,
 * performs visual transitions, and sends final category index to ResultActivity.
 */
public class TestActivity extends AppCompatActivity {

    private PsychologyEngine engine;
    private List<Question> questions;

    private TextView tvProgress;
    private ProgressBar progressBar;
    private TextView tvQuestionText;
    private LinearLayout layoutQuestionContainer;
    
    private final Button[] optionButtons = new Button[4];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test);

        // Bind Views
        tvProgress = findViewById(R.id.tv_progress);
        progressBar = findViewById(R.id.progress_bar);
        tvQuestionText = findViewById(R.id.tv_question_text);
        layoutQuestionContainer = findViewById(R.id.layout_question_container);

        optionButtons[0] = findViewById(R.id.btn_option_1);
        optionButtons[1] = findViewById(R.id.btn_option_2);
        optionButtons[2] = findViewById(R.id.btn_option_3);
        optionButtons[3] = findViewById(R.id.btn_option_4);

        // Initialize Questions from Strings XML
        loadQuestionsFromResources();

        // Initialize Engine
        engine = new PsychologyEngine(questions.size());

        // Setup Option Listeners
        for (int i = 0; i < optionButtons.length; i++) {
            final int optionIndex = i;
            optionButtons[i].setOnClickListener(v -> handleOptionSelection(optionIndex));
        }

        // Show First Question
        updateUI();
    }

    /**
     * Parses the strings.xml array resources to populate the Questions list.
     */
    private void loadQuestionsFromResources() {
        questions = new ArrayList<>();
        String[] questionTexts = getResources().getStringArray(R.array.questions_list);

        for (int i = 0; i < questionTexts.length; i++) {
            // Retrieve string-array resource dynamically by name e.g. options_q1, options_q2
            int arrayId = getResources().getIdentifier(
                    "options_q" + (i + 1),
                    "array",
                    getPackageName()
            );

            String[] options = getResources().getStringArray(arrayId);
            questions.add(new Question(questionTexts[i], options));
        }
    }

    /**
     * Handles user answer choice selection. Saves score, increments progress,
     * and performs smooth view transitions.
     */
    private void handleOptionSelection(int selectedIndex) {
        // Record response
        engine.answerQuestion(selectedIndex);

        if (engine.hasNextQuestion()) {
            // Animate transition to next question
            performFadeTransition();
        } else {
            // Go to Results
            int dominantCategory = engine.getDominantCategory();
            Intent intent = new Intent(TestActivity.this, ResultActivity.class);
            intent.putExtra("dominant_category", dominantCategory);
            startActivity(intent);
            finish();
        }
    }

    /**
     * Fades out the question container, updates content, and fades it back in.
     */
    private void performFadeTransition() {
        AlphaAnimation fadeOut = new AlphaAnimation(1.0f, 0.0f);
        fadeOut.setDuration(150);
        fadeOut.setFillAfter(true);

        fadeOut.setAnimationListener(new android.view.animation.Animation.AnimationListener() {
            @Override
            public void onAnimationStart(android.view.animation.Animation animation) {}

            @Override
            public void onAnimationEnd(android.view.animation.Animation animation) {
                // Update UI elements while hidden
                updateUI();

                // Fade back in
                AlphaAnimation fadeIn = new AlphaAnimation(0.0f, 1.0f);
                fadeIn.setDuration(250);
                layoutQuestionContainer.startAnimation(fadeIn);
            }

            @Override
            public void onAnimationRepeat(android.view.animation.Animation animation) {}
        });

        layoutQuestionContainer.startAnimation(fadeOut);
    }

    /**
     * Binds current model state to UI components.
     */
    private void updateUI() {
        int currentIndex = engine.getCurrentQuestionIndex();
        int totalQuestions = engine.getTotalQuestions();

        // Update progress indicators
        tvProgress.setText(getString(R.string.question_progress, currentIndex + 1, totalQuestions));
        progressBar.setMax(totalQuestions);
        progressBar.setProgress(currentIndex + 1);

        // Bind Question details
        Question currentQuestion = questions.get(currentIndex);
        tvQuestionText.setText(currentQuestion.getText());

        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i].setText(currentQuestion.getOptionAt(i));
        }
    }
}
