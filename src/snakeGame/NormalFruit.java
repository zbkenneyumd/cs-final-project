package snakeGame;

public class NormalFruit extends Cell implements FruitInt {
	public NormalFruit(int x, int y) {
		super(x, y, CellType.NORMAL);
	}
	public NormalFruit() {
		this(0, 0);
	}
	
	public void hitBehavior() {
		
	}
}
