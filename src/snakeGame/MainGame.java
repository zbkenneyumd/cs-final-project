package snakeGame;

import java.util.ArrayList;
import java.util.Random;

public class MainGame {
	public static final int GRID_SIZE = 20;
	
	private int score;
	private ArrayList<Cell> snake;
	private Random rand = new Random();
	private Board board;
	private SuperFruit superFruit;
	private RottenFruit rottenFruit;
	private NormalFruit normalFruit;
	
	public MainGame() {
		board = new Board(GRID_SIZE, GRID_SIZE);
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
		if (board.getCellType(randX, randY) == CellType.EMPTY) {
			board.clearCell(cell.getX(), cell.getY());
			cell.setCell(randX, randY);
			board.setCellType(randX, randY, cell.getType());
		} else {
			randomizeCell(cell);
		}
	}
	
	public Board getBoard() {
		return board;
	}
}
