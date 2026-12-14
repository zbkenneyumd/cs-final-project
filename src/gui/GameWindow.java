package gui;

import java.awt.*;
import javax.swing.*;
import snakeGame.MainGame;

//Represents the window for the actual game
public class GameWindow extends JComponent {
	private static final int GRID_SIZE = MainGame.GRID_SIZE;
	private static final int CELL_SIZE = 30;
	public static final int PANEL_WIDTH = CELL_SIZE * GRID_SIZE;
	public static final int PANEL_HEIGHT = CELL_SIZE * GRID_SIZE;
	private JPanel gameGrid;
	
	public GameWindow() {
		gameGrid = new JPanel();
		setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
	}
	
	//Defines how the game board is drawn
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		g.setColor(Color.lightGray);
		g.fillRect(0, 0, PANEL_WIDTH, PANEL_HEIGHT);
		
		//Does grid lines
		g.setColor(Color.darkGray);
		for (int row = 0; row < GRID_SIZE; row++) {
			for (int col = 0; col < GRID_SIZE; col++) {
				g.drawRect(row*CELL_SIZE, col*CELL_SIZE, CELL_SIZE, CELL_SIZE);
			}
		}
	}
}
