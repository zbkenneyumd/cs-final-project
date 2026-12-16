package snakeGame;

public class SuperFruit extends Cell implements FruitInt {	
	private static final int SCORE_CHANGE = 25;
	private static final int LENGTH_CHANGE = 3;
	
	public SuperFruit(int x, int y) {
		super(x, y, CellType.SUPER);
	}
	public SuperFruit() {
		this(0, 0);
	}
	
	public int getScoreChange() {
		return SCORE_CHANGE;
	}
	public int getLengthChange() {
		return LENGTH_CHANGE;
	}
}
