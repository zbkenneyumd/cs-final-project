package snakeGame;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class MainGame {
	public static final int GRID_SIZE = 20;
	public static final int GAME_PAUSED = 0;
	public static final int GAME_ON = 1;
	public static final int GAME_OVER = -1;
	public static boolean DEBUG = false;
	//Directions the snake can be moving in
	private int score;
	private int gameState;
	private ArrayList<Cell> snake;
	private int tailProtection;	//How many updates the tail should be preserved
	private Random rand = new Random();
	private Board board;
	private SuperFruit superFruit;
	private RottenFruit rottenFruit;
	private NormalFruit normalFruit;
	private Player player;
	private Direc direction;
	private Direc nextDirection;
	
	public MainGame() {
		board = new Board(GRID_SIZE, GRID_SIZE);
		gameState = GAME_PAUSED;
		player = new Player("", 0);
		//Snake setup
		snake = new ArrayList<Cell>();
		snake.add(new Cell(GRID_SIZE/2,GRID_SIZE/2, CellType.SNAKE));
		tailProtection = 2;
		board.setCellType(GRID_SIZE/2, GRID_SIZE/2, CellType.SNAKE);
		direction = Direc.UP;	//snake starts moving upward
		nextDirection = Direc.UP;
		//Fruit setup
		superFruit = new SuperFruit();
		rottenFruit = new RottenFruit();
		normalFruit = new NormalFruit();
		randomizeFruit(superFruit);
		randomizeFruit(rottenFruit);
		randomizeFruit(normalFruit);
	}
	
	private void randomizeFruit(Cell fruitCell) {
		int randX = rand.nextInt(GRID_SIZE);
		int randY = rand.nextInt(GRID_SIZE);
		//Fruit can't be placed on top of an occupied cell
		if (board.getCellType(randX, randY) == CellType.EMPTY) {
			board.clearCell(fruitCell.getX(), fruitCell.getY());
			fruitCell.setCell(randX, randY);
			board.setCellType(randX, randY, fruitCell.getType());
		} else {
			if (DEBUG) System.out.println("FRUIT RERANDOMIZED!");
			randomizeFruit(fruitCell);
		}
	}
	
	public void moveSnake() {
		direction = nextDirection;
		Cell nextHead = nextCell();
		checkCollision(nextHead);
		if (gameState == -1) {
			return;
		}
		nextHead.setType(CellType.SNAKE);
		
		//remove old cell if tail is not protected
		if (tailProtection == 0) {
			Cell tail = snake.get(snake.size()-1);
			snake.remove(snake.size() - 1);
			board.clearCell(tail.getX(), tail.getY());
		}  else {
			tailProtection--;
			if (DEBUG) System.out.println("Tail protected!");
		}
		//Add the head in the new location
		snake.add(0, nextHead);
		board.setCellType(nextHead.getX(), nextHead.getY(), CellType.SNAKE);
		if (DEBUG) {
			for (Cell cell : snake) {
				System.out.print(cell.toString() + ", ");
			}
		}
	}
	//Finds the next cell the snake will go to and returns it
	//Also verifies that the cell is within the game board (if not it kills snake)
	public Cell nextCell() {
		int x = snake.get(0).getX();
		int y = snake.get(0).getY();
		Cell nextCell;
		
		//y-coordinates go from top to bottom, so direction is inverted here
		if (direction == Direc.UP && y > 0) {
			nextCell = board.getCell(x, y-1);
		} else if (direction == Direc.RIGHT && x < GRID_SIZE-1) {
			nextCell = board.getCell(x+1, y);
		} else if (direction == Direc.DOWN && y < GRID_SIZE-1) {
			nextCell = board.getCell(x, y+1);
		} else if (direction == Direc.LEFT && x > 0) {
			nextCell = board.getCell(x-1, y);
		} else {
			if (DEBUG) System.out.println("Hit a wall!");
			killSnake();
			return new Cell(0,0);
		}
		return nextCell;
	}
	
	//This checks if a cell (head) is somewhere it shouldn't be
	//Helper for moveSnake()
	public void checkCollision(Cell nextHead) {
		CellType nextCellType = board.getCellType(nextHead.getX(), nextHead.getY());
		//Defines behavior for hitting a snake or various fruit
		if (nextCellType == CellType.SNAKE) {
			if (DEBUG) System.out.println("Snake hit itself!");
			killSnake();
		} 
		//NORMAL FRUIT COLLISION BEHAVIOR
		else if (nextCellType == CellType.NORMAL) {
			if (DEBUG) System.out.println("Ate a normal fruit!");
			score += normalFruit.getScoreChange();
			tailProtection += normalFruit.getLengthChange();
			randomizeFruit(normalFruit);
		}
		//ROTTEN FRUIT COLLISION BEHAVIOR
		else if (nextCellType == CellType.ROTTEN) {
			if (DEBUG) System.out.println("Ate a rotten fruit!");
			score += rottenFruit.getScoreChange();
			resetTailProtection();	//snake loses any potential growth
			randomizeFruit(rottenFruit);
		}
		//SUPER FRUIT COLLISION BEHAVIOR
		else if (nextCellType == CellType.SUPER) {
			if (DEBUG) System.out.println("Ate a super fruit!");
			score += superFruit.getScoreChange();
			tailProtection += superFruit.getLengthChange();
			randomizeFruit(superFruit);
		}
		
	}
	
	public void addTailProtection(int n) {
		tailProtection += n;
	}
	public void resetTailProtection() {
		tailProtection = 0;
	}
	
	public void addScore(int n) {
		score += n;
	}
	public void resetScore() {
		score = 0;
	}
	
	//Protects against making the snake move against itself, killing it
	public void setDirection(Direc direction) {
		if (direction == Direc.UP && this.direction != Direc.DOWN) {
			nextDirection = direction;
		} else if (direction == Direc.RIGHT && this.direction != Direc.LEFT) {
			nextDirection = direction;
		} else if (direction == Direc.DOWN && this.direction != Direc.UP) {
			nextDirection = direction;
		} else if (direction == Direc.LEFT && this.direction != Direc.RIGHT) {
			nextDirection = direction;
		}
	}
	
	public Direc getDirection() {
		return direction;
	}
	
	public Board getBoard() {
		return board;
	}
	
	public int getState() {
		return gameState;
	}
	public void setState(int state) {
		gameState = state;
	}
	public void setUsername(String user) {
		player.setUsername(user);
	}
	
	//Whatever happens when the snake needs to die goes in here
	public void killSnake() {
		gameState = -1;
	}
	public void welcomePlayer() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Welcome to snake!\n"
				+ "-----------------------------------------\n"
				+ "There are three fruits:\n"
				+ "Normal (red): Adds 1 length and 10 score\n"
				+ "Super (cyan): Adds 3 length and 25 score\n"
				+ "Rotten (black): Removes 50 score\n"
				+ "-----------------------------------------\n"
				+ "Enter starts the game, escape closes it.\n"
				+ "Don't hit the wall or yourself. Have fun!\n");
		System.out.print("Enter a username to continue: ");
		while (true) {
			String username = scanner.nextLine();
			if (username.contains(" ") || username.contains("\\")) {
				System.out.println("Username cannot contain a space or backslash \"\\\"!");
				System.out.print("New username: ");
			} else if (username.length() < 1 || username.length() > 12) {
				System.out.println("Username must be between 0 and 13 characters!");
				System.out.print("New username: ");
			} else {
				player.setUsername(username);
				break;
			}
		}
		scanner.close();
		System.out.println("Press enter to start!");
	}
	public void endGame() {
		player.setScore(score);
		System.out.println("\n==========GAME OVER==========");
		ScoreManager.addPlayer(player);
		System.out.print(ScoreManager.playerIndex(player) + " ");
		System.out.println(player);
		System.out.println("==========LEADERBOARD========");
		if (ScoreManager.loadPlayers().size() > 9) {
			System.out.println(ScoreManager.playersToString(10));
		} else {
			System.out.println(ScoreManager.playersToString());
		}
	}
	public boolean getDebug() {
		return DEBUG;
	}
}
