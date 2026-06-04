package com.example.mindorbit;

/**
 * Question model representing a psychological question and its answer choices.
 * In our system, answer index maps to specific psychological categories:
 * - Option index 0: Stress & Anxiety
 * - Option index 1: Fatigue & Burnout
 * - Option index 2: Focus & Clarity
 * - Option index 3: Calmness & Peace
 */
public class Question {
    private final String text;
    private final String[] options;

    /**
     * Constructs a Question object.
     *
     * @param text    The question text.
     * @param options The 4 option texts.
     */
    public Question(String text, String[] options) {
        this.text = text;
        this.options = options;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return options;
    }

    /**
     * Gets option text by index.
     *
     * @param index option index (0 to 3)
     * @return option text
     */
    public String getOptionAt(int index) {
        if (index >= 0 && index < options.length) {
            return options[index];
        }
        return "";
    }
}
