package edu.cs3354.wordle.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class WordleGame {

    private final String answer;
    private int attempts;

    public WordleGame(List<String> words) {
        Random random = new Random();
        this.answer = words.get(random.nextInt(words.size())).toUpperCase();
        this.attempts = 0;
    }

    public GuessResult guess(String guess) {
        guess = guess.toUpperCase();
        attempts++;

        List<GuessResult.LetterResult> results = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            char c = guess.charAt(i);
            if (c == answer.charAt(i)) {
                results.add(GuessResult.LetterResult.CORRECT);
            } else if (answer.contains(String.valueOf(c))) {
                results.add(GuessResult.LetterResult.PRESENT);
            } else {
                results.add(GuessResult.LetterResult.ABSENT);
            }
        }

        return new GuessResult(results, guess.equals(answer), attempts);
    }

    public String getAnswer() {
        return answer;
    }
}