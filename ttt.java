
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Our class inherits from JFrame so it acts as a Window
public class TicTacToe extends JFrame implements ActionListener {

    // Instance Variables (The State of the Game)
    private JButton[][] buttons = new JButton[3][3];
    private boolean isXTurn = true; // True for X's turn, False for O's turn

    // Constructor: Sets up the UI when we create the object
    public TicTacToe() {
        setTitle("Tic-Tac-Toe");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Use a 3x3 grid layout for the window
        setLayout(new GridLayout(3, 3));

        // Initialize the board
        initializeBoard();

        // Make the window visible
        setVisible(true);
    }

    // Method to create the buttons and add them to the grid
    private void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col] = new JButton("-");
                buttons[row][col].setFont(new Font("Arial", Font.BOLD, 60));
                buttons[row][col].setFocusPainted(false);

                // Add the action listener so the button responds to clicks
                buttons[row][col].addActionListener(this);

                // Add the button to the frame
                add(buttons[row][col]);
            }
        }
    }

    // This method is triggered every time ANY button is clicked
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clickedButton = (JButton) e.getSource();

        // If the button is already played, do nothing
        if (!clickedButton.getText().equals("-")) {
            return;
        }

        // Set the text based on whose turn it is
        if (isXTurn) {
            clickedButton.setText("X");
        } else {
            clickedButton.setText("O");
        }

        // Check for a winner or a draw
        if (checkForWin()) {
            String winner = isXTurn ? "X" : "O";
            JOptionPane.showMessageDialog(this, "Player " + winner + " wins!");
            resetGame();
        } else if (isBoardFull()) {
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            resetGame();
        } else {
            // Switch turns if the game is still going
            isXTurn = !isXTurn;
        }
    }

    // Win Logic (Using the GUI Button text)
    private boolean checkForWin() {
        // Check Rows
        for (int i = 0; i < 3; i++) {
            if (checkThree(buttons[i][0], buttons[i][1], buttons[i][2])) return true;
        }
        // Check Columns
        for (int i = 0; i < 3; i++) {
            if (checkThree(buttons[0][i], buttons[1][i], buttons[2][i])) return true;
        }
        // Check Diagonals
        if (checkThree(buttons[0][0], buttons[1][1], buttons[2][2])) return true;
        if (checkThree(buttons[0][2], buttons[1][1], buttons[2][0])) return true;

        return false;
    }

    // Helper method to see if three buttons match and aren't empty
    private boolean checkThree(JButton b1, JButton b2, JButton b3) {
        return !b1.getText().equals("-") &&
                b1.getText().equals(b2.getText()) &&
                b2.getText().equals(b3.getText());
    }

    // Draw Logic
    private boolean isBoardFull() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (buttons[row][col].getText().equals("-")) {
                    return false; // Found an empty spot
                }
            }
        }
        return true; // No empty spots left
    }

    // Resets the board for a new game
    private void resetGame() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setText("-");
            }
        }
        isXTurn = true; // X always starts first
    }

    // Main method to launch the application
    public static void main(String[] args) {
        // Run the GUI creation on the Event Dispatch Thread (Best practice)
        SwingUtilities.invokeLater(() -> new TicTacToe());
    }
}
