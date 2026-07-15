package com.thwel.javaChessGame;

public class Knight extends Piece {
	public Knight(PieceColor color, Position position) {
		super(color, position);
	}

	@Override
	public boolean isValidMove(Position newPosition, Piece[][] board) {
		// Check move
		if (newPosition.equals(this.position)) {
			return false;
		}
		int rowDiff = Math.abs(this.position.getRow() - newPosition.getRow());
		int columnDiff = Math.abs(this.position.getColumn() - newPosition.getColumn());

		// check the move of L shape pattern
		boolean isValidMove = (rowDiff == 2 && columnDiff == 1) || (rowDiff == 1 && columnDiff == 2);
		if (!isValidMove) {
			return false;
		}

		// Check the destination is empty && capture the opposite piece.
		Piece targetPiece = board[newPosition.getRow()][newPosition.getColumn()];
		if (targetPiece == null) {
			return true;
		} else {
			return targetPiece.getColor() != this.getColor();
		}
	}
}
