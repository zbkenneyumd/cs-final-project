package gui;

import javax.swing.*;
import snakeGame.MainGame;

import java.awt.*;

//This is the class to run to play the actual game
public class SnakeGame  {
	//Size of full window
	public static final int WINDOW_WIDTH = 1200;
	public static final int WINDOW_HEIGHT = 800;
	
	private static String title = "Snake Game";
	
	public static void main(String[] args) {
		MainGame game = new MainGame();
		
		//Sets up the game board and menus
		//Need to add a main menu and maybe an end screen?
		SwingUtilities.invokeLater(() -> {
            //Frame setup
			JFrame frame = new JFrame(title);
            frame.getContentPane().setBackground(Color.BLACK);
            frame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridBagLayout());
            //Game area setup
            GameWindow gameWindow = new GameWindow(game);
            gameWindow.setBorder(BorderFactory.createMatteBorder(4,4,4,4,Color.darkGray));
            frame.add(gameWindow);
            frame.setVisible(true);
        });
		
		game.moveSnake();
		
		
	}
}
