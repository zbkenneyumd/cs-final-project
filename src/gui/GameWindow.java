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
	private MainGame game;
	
	public GameWindow(MainGame game) {
		gameGrid = new JPanel();
		setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
		this.game = game;
	}
	
	//Defines how the game board is drawn
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		//Game background
		g.setColor(Color.lightGray);
		g.fillRect(0, 0, PANEL_WIDTH, PANEL_HEIGHT);
		
		//Fruit and Snake bits
		for (int row = 0; row < GRID_SIZE; row++) {
			for (int col = 0; col < GRID_SIZE; col++) {
				//This gets the color for the current object in the cell
				g.setColor(game.getBoard().getCellType(col, row).getColor());
				System.out.println(game.getBoard().getCellType(col, row));
				g.fillRect(row*CELL_SIZE, col*CELL_SIZE, CELL_SIZE, CELL_SIZE);
			}
		}
		
		//Grid lines
		g.setColor(Color.darkGray);
		for (int row = 0; row < GRID_SIZE; row++) {
			for (int col = 0; col < GRID_SIZE; col++) {
				g.drawRect(row*CELL_SIZE, col*CELL_SIZE, CELL_SIZE, CELL_SIZE);
			}
		}
	}
}
