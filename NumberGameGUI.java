import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGameGUI extends JFrame implements ActionListener {
    private JTextField inputField;
    private JLabel feedback, attemptsLabel;
    private JButton guessBtn, restartBtn;
    private int target, attempts, maxAttempts = 7;

    public NumberGameGUI() {
        setTitle("Number Guessing Game");
        setSize(500, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1));

        feedback = new JLabel("Guess a number between 1 and 100", SwingConstants.CENTER);
        inputField = new JTextField();
        guessBtn = new JButton("Guess");
        restartBtn = new JButton("Restart");
        attemptsLabel = new JLabel("Attempts left: " + maxAttempts, SwingConstants.CENTER);

        add(feedback);
        add(inputField);
        add(guessBtn);
        add(attemptsLabel);
        add(restartBtn);

        guessBtn.addActionListener(this);
        restartBtn.addActionListener(e -> resetGame());

        resetGame();
        setVisible(true);
    }

    private void resetGame() {
        target = new Random().nextInt(100) + 1;
        attempts = 0;
        feedback.setText("Guess a number between 1 and 100");
        attemptsLabel.setText("Attempts left: " + maxAttempts);
        inputField.setText("");
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int guess = Integer.parseInt(inputField.getText());
            attempts++;
            if (guess == target) {
                feedback.setText("Correct! You got it in " + attempts + " tries.");
            } else if (guess > target) {
                feedback.setText("Too high!");
            } else {
                feedback.setText("Too low!");
            }
            attemptsLabel.setText("Attempts left: " + (maxAttempts - attempts));
            if (attempts >= maxAttempts && guess != target) {
                feedback.setText("Out of attempts! Number was " + target);
            }
        } catch (NumberFormatException ex) {
            feedback.setText("Enter a valid number!");
        }
    }

    public static void main(String[] args) {
        new NumberGameGUI();
    }
}
