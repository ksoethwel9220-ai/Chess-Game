package com.thwel.javaChessGame;

public class Rook extends Piece {
	public Rook(PieceColor color, Position position) {
		super(color, position);
	}

	@Override
	public boolean isValidMove(Position newPosition, Piece[][] board) {
		// Rook can move vertically & horizontally .

		if (position.getRow() == newPosition.getRow()) {
			int startColumn = (Math.min(position.getColumn(), newPosition.getColumn() + 1));
			int endColumn = (Math.max(position.getColumn(), newPosition.getColumn()));
			for (int column = startColumn; column < endColumn; column++) {
				if (board[newPosition.getRow()][column] != null) {
					return false; // there is a piece in the way.
				}
			}
		} else if (position.getColumn() == newPosition.getColumn()) {
			int startRow = (Math.min(position.getRow(), newPosition.getRow() + 1));
			int endRow = (Math.max(position.getRow(), newPosition.getRow()));
			for (int row = startRow; row < endRow; row++) {
				if (board[row][newPosition.getColumn()] != null) {
					return false; // there is a piece in the way.
				}
			}
		} else {
			return false; // Not a valid hook move.
		}

		Piece destinationPiece = board[newPosition.getRow()][newPosition.getColumn()];
		if (destinationPiece == null) {
			return true; // destination is empty, move is valid.
		} else if (destinationPiece.getColor() != getColor()) {
			return true; // destination has an opposite's piece, capture is valid.
		}

		return false; // the destination has a piece of a same color, move is invalid.
	}
}
