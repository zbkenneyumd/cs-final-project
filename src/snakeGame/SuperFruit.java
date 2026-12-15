package snakeGame;

public class SuperFruit extends Cell implements FruitInt {	
	private static int scoreChange = 25;
	private static int lengthChange = 3;
	
	public SuperFruit(int x, int y) {
		super(x, y, CellType.SUPER);
	}
	public SuperFruit() {
		this(0, 0);
	}
	
	public int getScoreChange() {
		return scoreChange;
	}
	public int getLengthChange() {
		return lengthChange;
	}
}
