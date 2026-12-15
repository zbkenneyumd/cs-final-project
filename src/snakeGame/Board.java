package snakeGame;

public class Board {
	private Cell[][] board;
	
	public Board(int rows, int cols) {
		board = new Cell[rows][cols];
		//Populates board with empty cells
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				//rows and columns represent y and x values so i and j flip here
				board[i][j] = new Cell(j, i);
			}
		}
	}
	
	public Cell getCell(int x, int y) {
		return board[y][x];
	}
	public CellType getCellType(int x, int y) {
		return board[y][x].getType();
	}
	public void setCellType(int x, int y, CellType cell) {
		board[y][x].setType(cell);
	}
	public boolean isEmpty(int x, int y) {
		if (board[y][x].getType() == CellType.EMPTY) {
			return true;
		}
		return false;
	}
	public void clearCell(int x, int y) {
		board[y][x] = new Cell(x, y);	//replaces position with empty cell
	}
}
