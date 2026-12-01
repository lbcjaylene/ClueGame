/*
 * ClueGame Class
 *
 * Main JFrame window for the Clue game. Initializes And arranges
 * Board, GameControlPanel, and CardsPanel And components.
 *
 * @author Jaylene Khourn, Trisha Varadaraj
 */

package clueGame;

//import java.awt.BorderLayout;
//import javax.swing.JFrame;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.JOptionPane; 

public class ClueGame extends JFrame {

    public ClueGame() {
        // Initialize 
        Board board= Board.getInstance();
        board.setConfigFiles("ClueLayout.csv","ClueSetup.txt");
        board.initialize();
        board.deal();

        // Configure JFrame window
        setTitle("Clue Game");
        setSize(900, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create the side and bottom panels
        GameControlPanel controlPanel =new GameControlPanel();
        CardsPanel cardsPanel = new CardsPanel();
        
        // connect the control panel to the board
        board.setControlPanel(controlPanel);

        board.setControlPanel(controlPanel); // NEW
        // Add panels to the JFrame
        add(board,BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
        add(cardsPanel, BorderLayout.EAST);
    }

    public static void main(String[] args) {
    	SwingUtilities.invokeLater(() -> {
    		ClueGame game = new ClueGame();
            game.setLocationRelativeTo(null);
            game.setVisible(true);
            
            // splash screen
            
            JOptionPane.showMessageDialog(
            		game, "Welcome to Minecraft Clue!\n"
            		+ "Select a highlighted location to move.\n"
            		+ "Press NEXT! after completing your turn.\n",
            		"Welcome to Clue",
            		JOptionPane.INFORMATION_MESSAGE);
            
            // start the first player's turn 
            Board.getInstance().nextTurn();
    	});
       
        ClueGame game = new ClueGame();
        game.setLocationRelativeTo(null);
        game.setVisible(true);

        // Find the human player's name for the splash screen
        String humanName = "Player";
        for (Player p : Board.getInstance().getPlayers()) {
            if (p instanceof HumanPlayer) {
                humanName = p.getName();
                break;
            }
        }

        // Display screen (blocks until OK is clicked)
        JOptionPane.showMessageDialog(
            game,
            "You are " + humanName + ".\nCan you find the solution before the Computer players?",
            "Welcome to Clue",
            JOptionPane.INFORMATION_MESSAGE
        );

        // Process the first player's turn (Human)
        Board.getInstance().nextTurn();
>>>>>>> Stashed changes
    }
}


