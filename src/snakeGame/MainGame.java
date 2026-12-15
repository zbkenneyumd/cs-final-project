package snakeGame;

import java.util.ArrayList;
import java.util.Random;

public class MainGame {
	public static final int GRID_SIZE = 20;
	//Directions the snake can be moving in
	
	private int score;
	private ArrayList<Cell> snake;
	private int snakeLength;
	private Random rand = new Random();
	private Board board;
	private SuperFruit superFruit;
	private RottenFruit rottenFruit;
	private NormalFruit normalFruit;
	private Direc direction;
	
	public MainGame() {
		board = new Board(GRID_SIZE, GRID_SIZE);
		snake = new ArrayList<Cell>();
		snake.add(new Cell(GRID_SIZE/2,GRID_SIZE/2, CellType.SNAKE));
		snakeLength = snake.size();
		board.setCellType(GRID_SIZE/2, GRID_SIZE/2, CellType.SNAKE);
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
	
	public void moveSnake() {
		int x = snake.get(0).getX();
		int y = snake.get(0).getY();
		Cell newHead;
		
		//y-coordinates go from top to bottom, so direction is inverted here
		if (direction == Direc.UP) {
			newHead = new Cell(x, y-1);
			newHead.setDirection(Direc.UP);
		} else if (direction == Direc.RIGHT) {
			newHead = new Cell(x+1, y);
			newHead.setDirection(Direc.RIGHT);
		} else if (direction == Direc.DOWN) {
			newHead = new Cell(x, y+1);
			newHead.setDirection(Direc.DOWN);
		} else {
			newHead = new Cell(x-1, y);
			newHead.setDirection(Direc.LEFT);
		}
		newHead.setType(CellType.SNAKE);
		
		
		//Add the head in the new location, remove the tail
		snake.add(0, newHead);
		snake.remove(snake.size() - 1);
		System.out.println(newHead.toString() + " Snake length:" + snakeLength);
		
		//Update board information
		board.setCellType(newHead.getX(), newHead.getY(), CellType.SNAKE);
		board.clearCell(x, y);
	}
	
	public void setDirection(Direc direction) {
		this.direction = direction;
	}
	public Direc getDirection() {
		return direction;
	}
	
	public Board getBoard() {
		return board;
	}
}
