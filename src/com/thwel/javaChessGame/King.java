package com.thwel.javaChessGame;

public class King extends Piece {
	public King(PieceColor color, Position position) {
		super(color, position);
	}

	@Override
	public boolean isValidMove(Position newPosition, Piece[][] board) {
		int rowDiff = Math.abs(position.getRow() - newPosition.getRow());
		int columnDiff = Math.abs(position.getColumn() - newPosition.getColumn());

		// King can move one square any direction.
		boolean isMoveOneSquare = rowDiff <= 1 && columnDiff <= 1 && !(rowDiff == 0 && columnDiff == 0);

		if (isMoveOneSquare) {
			return false;
		}

		Piece distinationPiece = board[newPosition.getRow()][newPosition.getColumn()];
		return (distinationPiece == null || distinationPiece.getColor() != this.getColor());

	}
}
