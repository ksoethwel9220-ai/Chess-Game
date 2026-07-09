package com.thwel.javaChessGame;

public class Bishop extends Piece {
	public Bishop(PieceColor color, Position position) {
		super(color, position);
	}

	@Override
	public boolean isValidMove(Position newPosition, Piece[][] board) {
		// check the move
		int rowDiff = Math.abs(position.getRow() - newPosition.getRow());
		int columnDiff = Math.abs(position.getColumn() - newPosition.getColumn());

		if (rowDiff != columnDiff) {
			return false;
		}
		// move for diagonal
		int rowStep = newPosition.getRow() > position.getRow() ? 1 : -1;
		int columnStep = newPosition.getColumn() > position.getColumn() ? 1 : -1;
		int step = rowDiff - 1; // number of square to check for obstruction.

		// Check for obstructions along the path
		for (int i = 1; i < step; i++) {
			if (board[position.getRow() + 1 * rowStep][position.getColumn() + 1 * columnStep] != null) {
				return false;
			}
		}

		// Check the destination square for capturing or moving to an empty square
		Piece destinationPiece = board[newPosition.getRow()][newPosition.getColumn()];
		if (destinationPiece == null) {
			return true;
		} else if (destinationPiece.getColor() != this.getColor()) {
			return true; // The destination has an opponent's piece, capture is valid
		}

		return false;
	}

}
