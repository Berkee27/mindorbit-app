package com.example.mindorbit;

/**
 * PsychologyEngine handles the state and core calculation logic of the psychological test.
 * It tracks question progression and aggregates scores for the 4 psychological states:
 * - Category 0: Stress & Anxiety (😰)
 * - Category 1: Fatigue & Burnout (🔋)
 * - Category 2: Focus & Clarity (🧠)
 * - Category 3: Calmness & Peace (🧘)
 */
public class PsychologyEngine {
    public static final int CATEGORY_STRESS = 0;
    public static final int CATEGORY_FATIGUE = 1;
    public static final int CATEGORY_FOCUS = 2;
    public static final int CATEGORY_CALM = 3;

    private final int totalQuestions;
    private final int[] categoryScores = new int[4];
    private int currentQuestionIndex = 0;

    /**
     * Constructs a PsychologyEngine instance.
     *
     * @param totalQuestions The total number of questions in the test.
     */
    public PsychologyEngine(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    /**
     * Answers the current question and advances the index.
     * Maps option index (0-3) directly to category scores.
     *
     * @param selectedOptionIndex The chosen option index (0 to 3).
     */
    public void answerQuestion(int selectedOptionIndex) {
        if (selectedOptionIndex >= 0 && selectedOptionIndex < 4) {
            categoryScores[selectedOptionIndex]++;
        }
        currentQuestionIndex++;
    }

    /**
     * Checks if there are more questions remaining in the test.
     *
     * @return true if there are remaining questions, false if the test is complete.
     */
    public boolean hasNextQuestion() {
        return currentQuestionIndex < totalQuestions;
    }

    /**
     * Calculates and returns the dominant category with the highest score.
     * In case of a tie, priority is given to positive states to encourage zihinsel farkındalık.
     *
     * @return The index of the dominant category (0 to 3).
     */
    public int getDominantCategory() {
        int dominantIndex = 3; // Default to Calm/Peace to encourage user positivity in ties
        int maxScore = categoryScores[3];

        // Custom tie breaking logic prioritizing positive states (3 then 2 then 0 then 1)
        int[] evaluationOrder = {2, 0, 1}; // Check Focus, then Stress, then Fatigue

        for (int index : evaluationOrder) {
            if (categoryScores[index] > maxScore) {
                maxScore = categoryScores[index];
                dominantIndex = index;
            }
        }

        // Final sanity check comparison with category scores
        for (int i = 0; i < categoryScores.length; i++) {
            if (categoryScores[i] > maxScore) {
                maxScore = categoryScores[i];
                dominantIndex = i;
            }
        }

        return dominantIndex;
    }

    /**
     * Gets the score for a specific category.
     *
     * @param categoryIndex Category index (0 to 3)
     * @return Current score
     */
    public int getScore(int categoryIndex) {
        if (categoryIndex >= 0 && categoryIndex < categoryScores.length) {
            return categoryScores[categoryIndex];
        }
        return 0;
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    /**
     * Resets the engine state to start a new test.
     */
    public void reset() {
        currentQuestionIndex = 0;
        for (int i = 0; i < categoryScores.length; i++) {
            categoryScores[i] = 0;
        }
    }
}
