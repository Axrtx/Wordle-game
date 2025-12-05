package edu.cs3354.wordle.model;

import java.util.List;

public class GuessResult {

    public enum LetterResult {
        CORRECT, PRESENT, ABSENT
    }

    private final List<LetterResult> results;
    private final boolean correct;
    private final int attempt;

    public GuessResult(List<LetterResult> results, boolean correct, int attempt) {
        this.results = results;
        this.correct = correct;
        this.attempt = attempt;
    }

    public List<LetterResult> getResults() {
        return results;
    }

    public boolean isCorrect() {
        return correct;
    }

    public int getAttempt() {
        return attempt;
    }
}