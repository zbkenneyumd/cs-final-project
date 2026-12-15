package snakeGame;

public class NormalFruit extends Cell implements FruitInt {
	private static int scoreChange = 10;
	private static int lengthChange = 1;
	
	public NormalFruit(int x, int y) {
		super(x, y, CellType.NORMAL);
	}
	public NormalFruit() {
		this(0, 0);
	}
	
	public int getScoreChange() {
		return scoreChange;
	}
	public int getLengthChange() {
		return lengthChange;
	}
}
