package snakeGame;

import java.util.ArrayList;

public class Cell {
	private int x;
	private int y;
	private String type;
	private String[] allowedTypes = {"SNAKE", "ROTTEN", "NORMAL", "SUPER"};
	private static ArrayList<Cell> occupiedCells;
	
	public Cell(int x, int y, String type) {
		this.x = x;
		this.y = y;
		this.type = type;
		occupiedCells.add(this);
	}
	
	//Checks occupiedCells for a coordinate, returns true if found
	public static boolean isLocationEmpty(int x, int y) {
		for (Cell cell : occupiedCells) {
			if (cell.toString().contains(x + "," + y)) {
				return false;
			}
		}
		return true;
	}
	
	//Tries to find and remove a cell based on a coordinate, returns false if not found
	public static boolean clearLocation(int x, int y) {
		for (Cell cell : occupiedCells) {
			if (cell.toString().contains(x + "," + y)) {
				occupiedCells.remove(occupiedCells.indexOf(cell));
				return true;
			}
		}
		return false;
	}
	
	public int getX() {
		return x;
	}
	
	public void setX(int x) {
		this.x = x;
	}
	
	public int getY() {
		return y;
	}
	
	public void setY(int y) {
		this.y = y;
	}
	
	public String getType() {
		return type;
	}
	
	public void setType(String newType) {
		for (String type : allowedTypes) {
			if (type.equals(newType)) {
				type = newType;
			}
		}
		throw new UnsupportedOperationException("Invalid type!");
	}
	
	
	//gives coordinates and type (e.g. 3,2,NORMAL)
	public String toString() {
		return x + "," + y + "," + type;
	}
}
