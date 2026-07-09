package com.thwel.javaChessGame;

public class ChessBoard {
	private Piece[][] board;

	public ChessBoard() {
		this.board = new Piece[8][8];
		setupPieces();
	}

	private void setupPieces() {
		// hooks
		board[0][0] = new Rook(PieceColor.BLACK, new Position(0, 0));
		board[0][7] = new Rook(PieceColor.BLACK, new Position(0, 7));
		board[7][0] = new Rook(PieceColor.WHITE, new Position(7, 0));
		board[7][7] = new Rook(PieceColor.WHITE, new Position(7, 7));
		// knight
		board[0][1] = new Knight(PieceColor.BLACK, new Position(0, 1));
		board[0][6] = new Knight(PieceColor.BLACK, new Position(0, 6));
		board[7][1] = new Knight(PieceColor.BLACK, new Position(7, 1));
		board[7][6] = new Knight(PieceColor.WHITE, new Position(7, 6));
		// bishop
		board[0][2] = new Knight(PieceColor.BLACK, new Position(0, 2));
		board[0][5] = new Knight(PieceColor.BLACK, new Position(0, 5));
		board[7][2] = new Knight(PieceColor.WHITE, new Position(7, 2));
		board[7][5] = new Knight(PieceColor.WHITE, new Position(7, 5));
		// Queen
		board[0][3] = new Knight(PieceColor.BLACK, new Position(0, 3));
		board[7][3] = new Knight(PieceColor.WHITE, new Position(7, 3));
		// King
		board[0][4] = new Knight(PieceColor.BLACK, new Position(0, 4));
		board[7][4] = new Knight(PieceColor.WHITE, new Position(7, 4));
		// Pawn
		for (int i = 0; i < 8; i++) {
			board[1][i] = new Pawn(PieceColor.BLACK, new Position(1, i));
			board[6][i] = new Pawn(PieceColor.BLACK, new Position(6, i));
		}
	}

	public void movePiece(Position start, Position end) {
		if (board[start.getRow()][start.getColumn()] != null
				&& board[start.getRow()][start.getColumn()].isValidMove(end, board)) {

			board[end.getRow()][end.getColumn()] = board[start.getRow()][start.getColumn()];
			board[end.getRow()][end.getColumn()].setPosition(end);

			board[start.getRow()][start.getColumn()] = null;
		}
	}

	public Piece[][] getBoard() {
		return board;
	}

	public Piece getPiece(int row, int col) {
		return board[row][col];
	}

	public void setPiece(int row, int col, Piece piece) {
		board[row][col] = piece;
		if (piece != null) {
			piece.setPosition(new Position(row, col));
		}
	}

	private Position newPosition(int row, int col) {
		// TODO Auto-generated method stub
		return null;
	}
}
