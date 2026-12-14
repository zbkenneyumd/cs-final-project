package snakeGame;

public class SuperFruit extends Cell implements FruitInt {	
	public SuperFruit(int x, int y) {
		super(x, y, "SUPER");
	}
	public SuperFruit() {
		this(0, 0);
	}
	
	public void hitBehavior() {
		
	}
}
