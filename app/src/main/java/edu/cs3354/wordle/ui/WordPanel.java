package edu.cs3354.wordle.ui;

import edu.cs3354.wordle.model.GuessResult;

import javax.swing.*;
import java.awt.*;

public class WordPanel extends JPanel {

    private final JLabel[] letters = new JLabel[5];

    public WordPanel() {
        setLayout(new GridLayout(1, 5, 10, 10));
        for (int i = 0; i < 5; i++) {
            letters[i] = new JLabel("_", SwingConstants.CENTER);
            letters[i].setFont(new Font("Arial", Font.BOLD, 24));
            letters[i].setOpaque(true);
            letters[i].setBackground(Color.LIGHT_GRAY);
            add(letters[i]);
        }
    }

    public void setGuess(String guess, GuessResult result) {
        for (int i = 0; i < 5; i++) {
            letters[i].setText(String.valueOf(guess.charAt(i)));

            switch (result.getResults().get(i)) {
                case CORRECT:
                    letters[i].setBackground(Color.GREEN);
                    break;
                case PRESENT:
                    letters[i].setBackground(Color.YELLOW);
                    break;
                default:
                    letters[i].setBackground(Color.GRAY);
            }
        }
    }
}