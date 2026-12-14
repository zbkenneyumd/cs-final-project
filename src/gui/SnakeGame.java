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
            JFrame frame = new JFrame(title);
            GameWindow gameWindow = new GameWindow();

            frame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            gameWindow.setBorder(BorderFactory.createMatteBorder(4,4,4,4,Color.darkGray));
            frame.setLayout(new GridBagLayout());
            frame.add(gameWindow);
            frame.setVisible(true);
        });
		
		
		
		
		
	}
}
