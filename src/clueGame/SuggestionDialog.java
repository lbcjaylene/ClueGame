/*
 * SuggestionDialog Class
 *
 * Displays a modal dialog for human suggestions and accusations.
 *
 * @authors Jaylene Khourn, Trisha Varadaraj
 */

package clueGame;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SuggestionDialog extends JDialog {
    private JComboBox<String> personBox;
    private JComboBox<String> roomBox;
    private JComboBox<String> weaponBox;
    private Solution selection;
    public SuggestionDialog(Card currentRoom, List<Card> deck,
                            boolean accusation) {
        setTitle(accusation ? "Make an Accusation" : "Make a Suggestion");
        setModal(true);
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 5, 5));

        // prevent closing a required suggestion
        setDefaultCloseOperation(accusation
                ? DISPOSE_ON_CLOSE : DO_NOTHING_ON_CLOSE);
        personBox = new JComboBox<>();
        roomBox = new JComboBox<>();
        weaponBox = new JComboBox<>();

        // populate combo boxes using cards from the deck
        for (Card card : deck) {
            switch (card.getCardType()) {
                case PERSON:
                    personBox.addItem(card.getCardName());
                    break;
                case ROOM:
                    roomBox.addItem(card.getCardName());
                    break;
                case WEAPON:
                    weaponBox.addItem(card.getCardName());
                    break;
            }
        }

        add(new JLabel("Room:"));
        if (accusation) {
            add(roomBox);
        } else {
            JTextField roomField =
                    new JTextField(currentRoom.getCardName());
            roomField.setEditable(false);
            add(roomField);
        }
        add(new JLabel("Person:"));
        add(personBox);
        add(new JLabel("Weapon:"));
        add(weaponBox);
        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(e -> {
            Card person = new Card(
                    (String) personBox.getSelectedItem(),
                    CardType.PERSON);
            Card weapon = new Card(
                    (String) weaponBox.getSelectedItem(),
                    CardType.WEAPON);
            Card room = accusation
                    ? new Card((String) roomBox.getSelectedItem(),
                               CardType.ROOM)
                    : currentRoom;
            selection = new Solution(person, weapon, room);
            dispose();
        });
        add(submitButton);

        // only accusations can be canceled
        if (accusation) {
            JButton cancelButton = new JButton("Cancel");
            cancelButton.addActionListener(e -> dispose());
            add(cancelButton);
        }
    }

    // returns the submitted solution, or null if canceled
    public Solution getSelection() {
        return selection;
    }
}
