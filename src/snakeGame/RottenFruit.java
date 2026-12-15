package snakeGame;

public class RottenFruit extends Cell implements FruitInt {
	private static final int SCORE_CHANGE = -50;
	private static final int LENGTH_CHANGE = 0;
	
	public RottenFruit(int x, int y) {
		super(x, y, CellType.ROTTEN);
	}
	public RottenFruit() {
		this(0, 0);
	}
	
	public int getScoreChange() {
		return SCORE_CHANGE;
	}
	public int getLengthChange() {
		return LENGTH_CHANGE;
	}
}
