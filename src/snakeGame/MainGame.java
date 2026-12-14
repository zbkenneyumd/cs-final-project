package snakeGame;

import java.util.ArrayList;
import java.util.Random;

public class MainGame {
	public static final int GRID_SIZE = 20;
	Random rand = new Random();
	
	private int score;
	private ArrayList<Cell> snake;
	private SuperFruit superFruit;
	private RottenFruit rottenFruit;
	private NormalFruit normalFruit;
	
	public MainGame() {
		snake = new ArrayList<Cell>();
		superFruit = new SuperFruit();
		rottenFruit = new RottenFruit();
		normalFruit = new NormalFruit();
		randomizeCell(superFruit);
		randomizeCell(rottenFruit);
		randomizeCell(normalFruit);
	}
	
	private void randomizeCell(Cell cell) {
		int randX = rand.nextInt(GRID_SIZE);
		int randY = rand.nextInt(GRID_SIZE);
		//Fruit can't be placed on top of an occupied cell
		if (Cell.isLocationEmpty(randX, randY)) {
			cell.setX(randX);
			cell.setY(randY);
		}
		randomizeCell(cell);	//Recursion ??
	}
	
}
