package _00_IntroToStacks;

import java.awt.event.KeyListener;
import java.util.Stack;
import java.awt.event.KeyEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class _02_TextUndoRedo implements KeyListener {

	JFrame frame;
	JPanel panel;
	JLabel label;
	Stack<Character> characters = new Stack<Character>();

	public void createUI() {
		frame = new JFrame();
		panel = new JPanel();
		label = new JLabel();

		frame.setSize(500, 200);

		panel.add(label);
		frame.add(panel);

		frame.setVisible(true);

		frame.addKeyListener(this);

	}

	public static void main(String[] args) {
		/*
		 * Create a JFrame with a JPanel and a JLabel.
		 */

		/*
		 * Every time a key is pressed, add that character to the JLabel. It should look
		 * like a basic text editor.
		 */

		/*
		 * Make it so that every time the BACKSPACE key is pressed, the last character
		 * is erased from the JLabel.
		 */

		/*
		 * Save that deleted character onto a Stack of Characters.
		 */

		/*
		 * Choose a key to be the Undo key. Make it so that when that key is pressed,
		 * the top Character is popped off the Stack and added back to the JLabel.
		 */

		_02_TextUndoRedo obj = new _02_TextUndoRedo();

		obj.createUI();

	}

	@Override
	public void keyPressed(KeyEvent arg0) {
		// TODO Auto-generated method stub

		label.setText(label.getText() + arg0.getKeyChar());
		if (arg0.getKeyCode() == 8) {
			char deleted = label.getText().charAt(label.getText().length() - 2);
			characters.push(deleted);
			label.setText(label.getText().substring(0, label.getText().length() - 2));
		}
		if (arg0.getKeyCode() == 37) {
			if (!characters.isEmpty())
				label.setText(label.getText().substring(0, label.getText().length() - 1) + characters.pop());

		}
	}

	@Override
	public void keyReleased(KeyEvent arg0) {
		// TODO Auto-generated method stub

	}

	@Override
	public void keyTyped(KeyEvent arg0) {
		// TODO Auto-generated method stub

	}
}
