package snakeGame;

import java.util.ArrayList;

public class Cell {
	private int x;
	private int y;
	private CellType type;
	
	public Cell(int x, int y, CellType type) {
		this.x = x;
		this.y = y;
		this.type = type;
	}
	//Assumes empty when given no type
	public Cell(int x, int y) {
		this(x, y, CellType.EMPTY);
	}
	
	public void setCell(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	public int getX() {
		return x;
	}
	
	public int getY() {
		return y;
	}
	
	public CellType getType() {
		return type;
	}
	
	public void setType(CellType type) {
		this.type = type;
	}
	
	
	//gives coordinates and type (e.g. 3,2,NORMAL)
	public String toString() {
		return x + "," + y + "," + type;
	}
}
