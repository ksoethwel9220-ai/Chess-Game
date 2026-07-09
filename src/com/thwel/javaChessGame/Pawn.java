package com.thwel.javaChessGame;

public class Pawn extends Piece {
	public Pawn(PieceColor color, Position position) {
		super(color, position);
	}

	@Override
	public boolean isValidMove(Position newPosition, Piece[][] board) {
		int forwardDirection = color == PieceColor.WHITE ? -1 : 1;
		int rowDiff = (newPosition.getRow() - position.getRow()) * forwardDirection;
		int columnDiff = newPosition.getColumn() - position.getColumn();

		// forward move
		if (columnDiff == 0 && rowDiff == 1 && board[newPosition.getRow()][newPosition.getColumn()] == null) {
			return true; // move forward one square
		}

		// initial two-square move
		boolean isStartingPoint = (color == PieceColor.WHITE && position.getRow() == 6)
				|| (color == PieceColor.BLACK && position.getRow() == 1);

		// move two-square
		if (columnDiff == 0 && rowDiff == 2 && isStartingPoint
				&& board[newPosition.getRow()][newPosition.getColumn()] == null) {
			// check middleRow
			int midRow = position.getRow() + forwardDirection;
			if (board[midRow][newPosition.getColumn()] == null) {
				return true;
			}
		}

		// diagonal capture
		if (Math.abs(columnDiff) == 1 && rowDiff == 1 && board[newPosition.getRow()][newPosition.getColumn()] != null
				&& board[newPosition.getRow()][newPosition.getColumn()].color != this.color) {
			return true;
		}

		return false;
	}
}
