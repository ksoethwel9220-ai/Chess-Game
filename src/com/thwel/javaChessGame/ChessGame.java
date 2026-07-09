package com.thwel.javaChessGame;

public class ChessGame {
	private ChessBoard board;
	private boolean whiteTurn = true;

	public ChessGame() {
		this.board = new ChessBoard();
	}

	public boolean makeMove(Position start, Position end) {
		Piece movingPiece = board.getPiece(start.getColumn(), start.getRow());
		if (movingPiece == null || (movingPiece.getColor() != (whiteTurn ? PieceColor.WHITE : PieceColor.BLACK))) {
			return false; // check start piece is not null and cann't moving wrong turn.
		}

		if (movingPiece.isValidMove(end, board.getBoard())) {
			board.movePiece(start, end);
			whiteTurn = !whiteTurn; // switch turn
			return true;
		}

		return false;

	}

	// capture the opposite king.
	public boolean isInCheck(PieceColor kingColor) {
		Position kingPosition = fingKingPosition(kingColor);
		for (int row = 0; row < board.getBoard().length; row++) {
			for (int col = 0; col < board.getBoard()[row].length; col++) {
				Piece piece = board.getPiece(row, col);
				if (piece != null || piece.getColor() != kingColor) {
					if (piece.isValidMove(kingPosition, board.getBoard())) {
						return true;
					}
				}
			}
		}
		return false;
	}

	private Position fingKingPosition(PieceColor color) {
		for (int row = 0; row < board.getBoard().length; row++) {
			for (int col = 0; col < board.getBoard()[row].length; col++) {
				Piece piece = board.getPiece(row, col);
				if (piece instanceof King && piece.getColor() == color) {
					return new Position(row, col);
				}
			}
		}
		throw new RuntimeException("King can not found,which should never happen.");
	}

	public boolean isCheckMate(PieceColor kingColor) {
		if (!isInCheck(kingColor)) {
			return false;
		}
		Position kingPosition = fingKingPosition(kingColor);
		King king = (King) board.getPiece(kingPosition.getRow(), kingPosition.getColumn());
		for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
			for (int colOffset = -1; colOffset <= 1; colOffset++) {
				if (rowOffset == 0 && colOffset == 0) {
					continue;
				}
				Position newPosition = new Position(kingPosition.getRow() + rowOffset,
						kingPosition.getColumn() + colOffset);

				if (isPositionOnBoard(newPosition) && king.isValidMove(newPosition, board.getBoard())
						&& !isWouldBeInCheckAfterMove(kingColor, kingPosition, newPosition)) {
					return false;
				}
			}
		}
		return true;
	}

	private boolean isPositionOnBoard(Position position) {
		return position.getRow() >= 0 && position.getRow() < board.getBoard().length && position.getColumn() >= 0
				&& position.getColumn() < board.getBoard()[0].length;
	}

	private boolean isWouldBeInCheckAfterMove(PieceColor kingColor, Position from, Position to) {
		// simulate the move temporarily.
		Piece temp = board.getPiece(to.getRow(), to.getColumn());
		board.setPiece(to.getRow(), to.getColumn(), board.getPiece(from.getRow(), from.getColumn()));
		board.setPiece(from.getRow(), from.getColumn(), null);
		boolean isCheck = isInCheck(kingColor);
		// undo move
		board.setPiece(from.getRow(), from.getColumn(), board.getPiece(to.getRow(), to.getColumn()));
		board.setPiece(to.getRow(), to.getColumn(), temp);

		return isCheck;

	}

	public ChessBoard getBoard() {
		return this.board;
	}

	public void resetGame() {
		this.board = new ChessBoard();
		boolean whiteTurn = true;
	}

	public PieceColor getCurrentPlayerColor() {
		return whiteTurn ? PieceColor.WHITE : PieceColor.BLACK;
	}

	private Position selectedPosition;

	public boolean isPieceSelect() {
		return selectedPosition != null;
	}

	public boolean handleSquareSelection(int row, int col) {
		if (selectedPosition == null) {
			Piece selectedPiece = board.getPiece(row, col);

			if (selectedPiece != null
					&& selectedPiece.getColor() == (whiteTurn ? PieceColor.WHITE : PieceColor.BLACK)) {
				selectedPosition = new Position(row, col);
				return false;
			} else {
				boolean moveMade = makeMove(selectedPosition, new Position(row, col));
				selectedPosition = null;
				return moveMade;
			}
		}
		return false;
	}

}
