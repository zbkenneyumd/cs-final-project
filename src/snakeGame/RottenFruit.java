package snakeGame;

public class RottenFruit extends Cell implements FruitInt {
	public RottenFruit(int x, int y) {
		super(x, y, CellType.ROTTEN);
	}
	public RottenFruit() {
		this(0, 0);
	}
	
	public void hitBehavior() {
		
	}
}
