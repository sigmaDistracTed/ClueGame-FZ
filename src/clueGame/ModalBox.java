package clueGame;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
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
	
	private JDialog box; 
	private static Board board = Board.getInstance();
	
	public ModalBox(boolean isSuggestion, String roomName) { 
		box = new JDialog();
		setModal(true);
		setLayout(new GridLayout(4, 2));
		setSize(950, 180);
		
		board.setConfigFiles("ClueLayout.csv", "ClueSetup.txt");
		board.initialize();
		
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
		
		if(isSuggestion) {
			setTitle("Make your accusation!");
			JTextField room = new JTextField(roomName);
			room.setEditable(false);
			JComboBox<String> person = new JComboBox<>(people);
			JComboBox<String> weapon = new JComboBox<>(weapons);
			
			add(room);
			add(person);
			add(weapon);
			
			
	
		}
		
		else if(!isSuggestion) { //accusation 
			setTitle("Make your accusation!");
			JComboBox<String> room = new JComboBox<>(rooms);
			JComboBox<String> person = new JComboBox<>(people);
			JComboBox<String> weapon = new JComboBox<>(weapons);
			
			room.setBorder(new EtchedBorder());
			person.setBorder(new EtchedBorder());
			weapon.setBorder(new EtchedBorder());
			
			room.setSelectedIndex(0);
			person.setSelectedIndex(0);
			weapon.setSelectedIndex(0);
			
		//	room.addActionListener(rooms);
			
			add(room);
			add(person);
			add(weapon);
			
		}
		
		JButton confirm = new JButton("Confirm");
		JButton cancel = new JButton("Cancel");
		add(confirm);
		add(cancel);
		
		
		
		
	}
	
	
	
	public static void main(String[] args) {
			
		
			
			ModalBox md = new ModalBox(true, "Alchemy Lab");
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


