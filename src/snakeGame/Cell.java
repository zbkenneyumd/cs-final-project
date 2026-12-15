package snakeGame;

import java.util.ArrayList;

public class Cell {
	private int x;
	private int y;
	private CellType type;
	//This is just so the snake's direction is remembered
	//used for adding tail segments
	private Direc direction;
	
	public Cell(int x, int y, CellType type) {
		this.x = x;
		this.y = y;
		this.type = type;
		direction = Direc.NONE;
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
	//Direction is used to remember snake movement
	public Direc getDirection() {
		return direction;
	}
	public void setDirection(Direc direction) {
		this.direction = direction;
	}
	
	//gives coordinates and type (e.g. 3,2,NORMAL)
	public String toString() {
		return x + "," + y + "," + type;
	}
}
