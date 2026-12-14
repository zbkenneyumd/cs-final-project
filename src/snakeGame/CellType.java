package snakeGame;

import java.awt.Color;

//This is so helpful I'm so glad I found this online
public enum CellType {
	EMPTY(Color.lightGray), NORMAL(Color.red), SUPER(Color.cyan),
	ROTTEN(Color.black), SNAKE(Color.green);
	
	private Color color;

	private CellType(Color color) {
		this.color = color;
	}
	
	public Color getColor() {
		return color;
	}
}
