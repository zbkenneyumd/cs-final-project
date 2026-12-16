package gui;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import snakeGame.*;

//Represents the window for the actual game
public class GameWindow extends JComponent {
	private static final int GRID_SIZE = MainGame.GRID_SIZE;
	private static final int CELL_SIZE = 30;
	public static final int PANEL_WIDTH = CELL_SIZE * GRID_SIZE;
	public static final int PANEL_HEIGHT = CELL_SIZE * GRID_SIZE;
	private MainGame game;
	private Timer timer;
	
	public GameWindow(MainGame game, Runnable closeWindow) {
		setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
		this.game = game;
		initializeKeyBinds();
		
		//game moves snake and redraws board every 100 milliseconds
		timer = new Timer(100, new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				game.moveSnake();
				if (game.getState() == -1) {
					timer.stop();
					game.endGame();
					closeWindow.run();
				}
				repaint();
				if (MainGame.DEBUG) System.out.println(game.getDirection() + "\n");
			}
		});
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
				g.setColor(game.getBoard().getCellType(row, col).getColor());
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
	
	//KeyBinds for playing snake
	private void initializeKeyBinds() {
		InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
		ActionMap actionMap = getActionMap();
		
		//Movement binds
		inputMap.put(KeyStroke.getKeyStroke("UP"), "up");
		inputMap.put(KeyStroke.getKeyStroke("DOWN"), "down");
		inputMap.put(KeyStroke.getKeyStroke("LEFT"), "left");
		inputMap.put(KeyStroke.getKeyStroke("RIGHT"), "right");
		inputMap.put(KeyStroke.getKeyStroke("W"), "up");
		inputMap.put(KeyStroke.getKeyStroke("S"), "down");
		inputMap.put(KeyStroke.getKeyStroke("A"), "left");
		inputMap.put(KeyStroke.getKeyStroke("D"), "right");
		//For starting game
		inputMap.put(KeyStroke.getKeyStroke("ENTER"), "enter");
		//For exiting game
		inputMap.put(KeyStroke.getKeyStroke("ESCAPE"), "esc");
		
		//KeyBind functions
		actionMap.put("up", new AbstractAction() {
			public void actionPerformed(ActionEvent e) {
				game.setDirection(Direc.UP);
			}
		});
		actionMap.put("down", new AbstractAction() {
			public void actionPerformed(ActionEvent e) {
				game.setDirection(Direc.DOWN);
			}
		});
		actionMap.put("left", new AbstractAction() {
			public void actionPerformed(ActionEvent e) {
				game.setDirection(Direc.LEFT);
			}
		});
		actionMap.put("right", new AbstractAction() {
			public void actionPerformed(ActionEvent e) {
				game.setDirection(Direc.RIGHT);
			}
		});
		//Starts the game
		actionMap.put("enter", new AbstractAction() {
			public void actionPerformed(ActionEvent e) {
				if (game.getState() == 0) {
					timer.start();
				}
				
			}
		});
		//Closes the whole game
		actionMap.put("esc", new AbstractAction() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
	}

}
