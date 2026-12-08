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

// import jdk.jshell.SourceCodeAnalysis.Suggestion;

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
        GameControlPanel controlPanel = new GameControlPanel();
        CardsPanel cardsPanel = new CardsPanel();
        
        // connect the control panel to the board
        board.setControlPanel(controlPanel);
        board.setCardPanel(cardsPanel);

        
        // Add panels to the JFrame
        add(board, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
        add(cardsPanel, BorderLayout.EAST);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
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
    }
}

//
//// DESIGN PSEUDOCODE LO22A Refactoring 
//1. Next Turn and Movement (Board.nextTurn):
//	a. Needs to verify that the current human player finished moving, or else show error JOptionPane. 
//	b. Advance to the next player, roll 6-sided die, and update GameControlPanel.class 
//	c. Call calcTargets() for current location and roll. 
//	d.If HumanPlayer, highlight target cells on board and wait for mouse click . 
//	e. If ComputerPlayer, must check if ready to accuse, or else pick target with selectTarget(), move, and if in a room, create and handle a Suggestion. 
//	
//2. Board Click Handling (Board.mouseClicked): 
//	a. Ignore clicks if not HumanPlayer's turn or turn already finished. 
//	b. Convert (x,y) click to BoardCell; if valid target, move player, clear highlights and repaint. 
// c. If the player enters a room, open Suggestion dialog and check other players to disprove. 
//





