package edu.cs3354.wordle.ui;

import edu.cs3354.wordle.model.WordleGame;
import edu.cs3354.wordle.model.GuessResult;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class WordleFrame extends JFrame {

    private final WordPanel[] panels = new WordPanel[6];
    private WordleGame game;
    private int attempt = 0;

    public WordleFrame() {
        setTitle("Wordle");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 1, 10, 10));

        List<String> words;
        try {
           words = Files.readAllLines(Paths.get("words.txt"));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading words.txt");
            return;
        }

        game = new WordleGame(words);

        for (int i = 0; i < 6; i++) {
            panels[i] = new WordPanel();
            add(panels[i]);
        }

        JTextField input = new JTextField();
        input.setHorizontalAlignment(SwingConstants.CENTER);
        input.addActionListener(e -> submitGuess(input));
        add(input);

        setVisible(true);
    }

    private void submitGuess(JTextField input) {
        String guess = input.getText().trim();

        if (guess.length() != 5) {
            JOptionPane.showMessageDialog(this, "Word must be 5 letters.");
            return;
        }

        GuessResult result = game.guess(guess);
        panels[attempt].setGuess(guess, result);

        attempt++;
        input.setText("");

        if (result.isCorrect()) {
            JOptionPane.showMessageDialog(this, "You win! The word was " + game.getAnswer());
        } else if (attempt == 6) {
            JOptionPane.showMessageDialog(this, "Out of attempts! The word was " + game.getAnswer());
        }
    }
}