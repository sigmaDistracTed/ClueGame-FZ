package clueGame;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.reflect.Array;
import java.util.Arrays;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;

public class ModalBox extends JDialog {
	/* if suggestion: 
	 * room = get room 
	 * person and weapon are whatever
	 * 
	 * if accusation: 
	 * everything is whatever
	 */
	
	private static Board board = Board.getInstance();
	private JComboBox<String> room;
	private JComboBox<String> weapon; 
	private JComboBox<String> person;
	private boolean suggestion; 
	private String roomName; 
	
	
	public ModalBox(boolean isSuggestion, String roomName) { 
		//so I can pass it into the combo getting results
		this.suggestion = isSuggestion; 
		this.roomName = roomName; 
		
		setModal(true);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLayout(new GridLayout(4, 2));
		setSize(950, 180);
		
		int size = board.getCards().size(); 
		
		String[] rooms = new String[size];
		String[] weapons = new String[size];
		String[] people = new String[size];
		int ridx = 0;
		int widx = 0;
		int pidx = 0;
		
		for (Card c : board.getCards()) {
			switch(c.getCardType()) {
				case WEAPON:
					weapons[widx] = c.getCardName();
					widx++;
					break;
				case PERSON:
					people[pidx] = c.getCardName();
					pidx++;
					break;
				case ROOM:
					rooms[ridx] = c.getCardName();
					ridx++;
					break;
				default:
					break;
			}
			
			
			
			
			
		}

		rooms = Arrays.copyOf(rooms, ridx);
		weapons = Arrays.copyOf(weapons, widx);
		people = Arrays.copyOf(people, pidx);
		
		if(isSuggestion) {
			setTitle("Make your suggestion!");
			//person
			JPanel pBox = new JPanel(new GridLayout(1, 2));
			JLabel pLabel = new JLabel("Was it...");
			person = new JComboBox<>(people);
			pBox.add(pLabel);
			pBox.add(person);
			
			//weapon
			JPanel wBox = new JPanel(new GridLayout(1, 2));
			JLabel wLabel = new JLabel("With the...");
			weapon = new JComboBox<>(weapons);
			wBox.add(wLabel);
			wBox.add(weapon);
			
			//room
			JPanel roomBox = new JPanel(new GridLayout(1, 2)); 
			JTextField room = new JTextField(roomName);
			JLabel roomLabel = new JLabel("In the...");
			room.setEditable(false);
			roomBox.add(roomLabel);
			roomBox.add(room);
			
			room.setBorder(new EtchedBorder());
			person.setBorder(new EtchedBorder());
			weapon.setBorder(new EtchedBorder());
			
			
			person.setSelectedIndex(0);
			weapon.setSelectedIndex(0);
			
			JButton confirm = new JButton("Confirm");
			confirm.addActionListener(new ButtonListener());
			JButton cancel = new JButton("Cancel");
			cancel.setEnabled(false);
			
			add(pBox, BorderLayout.NORTH);
			add(wBox, BorderLayout.NORTH);
			add(roomBox, BorderLayout.NORTH); //idk how to order it to make it look pretty yet
			
			
			add(confirm, BorderLayout.SOUTH);
			add(cancel, BorderLayout.SOUTH);
			
			
			
	
		}
		
		else if(!isSuggestion) { //accusation 
			setTitle("Make your accusation!");
			JPanel pBox = new JPanel(new GridLayout(1, 2));
			JLabel pLabel = new JLabel("It was...");
			person = new JComboBox<>(people);
			pBox.add(pLabel);
			pBox.add(person);
			
			//weapon
			JPanel wBox = new JPanel(new GridLayout(1, 2));
			JLabel wLabel = new JLabel("With the...");
			weapon = new JComboBox<>(weapons);
			wBox.add(wLabel);
			wBox.add(weapon);
			
			//room
			JPanel roomBox = new JPanel(new GridLayout(1, 2)); 
			JLabel roomLabel = new JLabel("In the...");
			room = new JComboBox<>(rooms);
			roomBox.add(roomLabel);
			roomBox.add(room);
			
			room.setBorder(new EtchedBorder());
			person.setBorder(new EtchedBorder());
			weapon.setBorder(new EtchedBorder());
			
			room.setSelectedIndex(0);
			person.setSelectedIndex(0);
			weapon.setSelectedIndex(0);
			
			JButton confirm = new JButton("Confirm");
			confirm.addActionListener(new ButtonListener());
			JButton cancel = new JButton("Cancel");
			cancel.addActionListener(e -> dispose());
			
			
			add(pBox, BorderLayout.NORTH);
			add(wBox, BorderLayout.NORTH);
			add(roomBox, BorderLayout.NORTH); //idk how to order it to make it look pretty yet
			
			
			add(confirm, BorderLayout.SOUTH);
			add(cancel, BorderLayout.SOUTH);
			
			
			
		}
		
		
		
	
	}
	
	private class ButtonListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {

			if(suggestion) { 
				Object p = person.getSelectedItem();
				Object w = weapon.getSelectedItem();
				Object r = roomName;
				//idk if there's a more elegant way to do it but we gotta convert string to card so 
				Card pCard = new Card(); 
				Card rCard = new Card(); 
				Card wCard = new Card();
				for (Card c : board.getCards()) {
					if (c.getCardName().equals(r)){
						rCard = c;
					}
					else if (c.getCardName().equals(w)){
						wCard = c;
					}
					
					else if (c.getCardName().equals(p)){
						pCard = c;
					}
					
				}
				Player player = board.getHumanPlayer();
				GameControlPanel.setGuessField(pCard.getCardName(), rCard.getCardName(),
						wCard.getCardName(), player.getColor());
				board.handleSuggestion(player, board.getPlayers(), rCard, pCard, wCard);
				dispose();
			}
			else { 
				Object p = person.getSelectedItem();
				Object w = weapon.getSelectedItem();
				Object r = room.getSelectedItem();
				//idk if there's a more elegant way to do it but we gotta convert string to card so 
				Card pCard = new Card(); 
				Card rCard = new Card(); 
				Card wCard = new Card();
				for (Card c : board.getCards()) {
					if (c.getCardName().equals(r)) {
						rCard = c;
					} else if (c.getCardName().equals(w)) {
						wCard = c;
					} else if (c.getCardName().equals(p)) {
						pCard = c;
					}
				}

				boolean win = board.checkAccusation(rCard, pCard, wCard);
				String message;
				if (win) {
					message = "Congratulations! You have won Clue!";
				} else {
					Solution solution = board.getSol();
					message = "Unfortunately, you have lost Clue.\nIt was " + solution.getPerson().getCardName()
						+ " in the " + solution.getRoom().getCardName()
						+ " with the " + solution.getWeapon().getCardName() + ".";
				}
				JOptionPane.showMessageDialog(ModalBox.this, message);
				System.exit(0);
			}
			 
		}
		
		
		}
	
	
	
	public static void main(String[] args) {
			board.setConfigFiles("ClueLayout.csv", "ClueSetup.txt");
			board.initialize();
			ModalBox md = new ModalBox(false, "Alchemy Lab");
			// create the panel
			md.setVisible(true);
			
		/*	JFrame frame = new JFrame("modal box"); 
			frame.add(md, BorderLayout.WEST);// create the frame 
			
			//dont set content pane
			frame.setSize(950, 180);  // size the frame
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // allow it to close
			frame.setVisible(true);  */
	}
	
	
}


