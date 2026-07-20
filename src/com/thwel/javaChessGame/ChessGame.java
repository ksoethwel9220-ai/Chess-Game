package com.thwel.javaChessGame;

import java.util.ArrayList;
import java.util.List;

public class ChessGame {
	private ChessBoard board;
	private boolean whiteTurn = true;

	public ChessGame() {
		this.board = new ChessBoard();
	}

	public ChessBoard getBoard() {
		return this.board;
	}

	public void resetGame() {
		this.board = new ChessBoard();
		this.whiteTurn = true;
	}
	
	public PieceColor getCurrentPlayerColor() {
		return whiteTurn ? PieceColor.WHITE : PieceColor.BLACK;
	}

	private Position selectedPosition;

	public boolean isPieceSelected() {
		return selectedPosition != null;
	}
	
	public boolean handleSquareSelection(int row, int col) {
		if (selectedPosition == null) {
			Piece selectedPiece = board.getPiece(row, col);

			if (selectedPiece != null
					&& selectedPiece.getColor() == (whiteTurn ? PieceColor.WHITE : PieceColor.BLACK)) {
				selectedPosition = new Position(row, col);
				return false;}
			
			} else {
				boolean moveMade = makeMove(selectedPosition, new Position(row, col));
				selectedPosition = null;
				return moveMade;
			}
			return false;
		}

	
	public boolean makeMove(Position start, Position end) {
		Piece movingPiece = board.getPiece(start.getRow(), start.getColumn());
		if (movingPiece == null || movingPiece.getColor() != (whiteTurn ? PieceColor.WHITE : PieceColor.BLACK)) {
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
			if (kingPosition == null) {
				return true;
			}
		for (int row = 0; row < board.getBoard().length; row++) {
			for (int col = 0; col < board.getBoard()[row].length; col++) {
				Piece piece = board.getPiece(row, col);
				if (piece != null && piece.getColor() != kingColor) {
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
		return null; // King not found, should not happen in a valid game state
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
		boolean inCheck = isInCheck(kingColor);
		// undo move
		board.setPiece(from.getRow(), from.getColumn(), board.getPiece(to.getRow(), to.getColumn()));
		board.setPiece(to.getRow(), to.getColumn(), temp);

		return inCheck;

	}

	public List<Position> getLegalMoveForPieceAt(Position position) {
		Piece selectedPiece = board.getPiece(position.getRow(), position.getColumn());
		if (selectedPiece == null) return new ArrayList<>();
		
		List<Position> legalMoves = new ArrayList<>();
		switch (selectedPiece.getClass().getSimpleName()) {
		case "Pawn":
			addPawnMove(position,selectedPiece.getColor(),legalMoves);
			break;
		case "Rook":
			addLineMove(position,new int[][] {{1,0},{-1,0},{0,1},{0,-1}},legalMoves);
			break;
		case "Knight":
			addSingleMove(position,new int[][] {{2,1},{2,-1},{-2,1},{-2,-1},{1,2},{1,-2},{-1,2},{-1,-2}},legalMoves);
			break;
		case "Bishop":
			addLineMove(position,new int[][] {{1,1},{1,-1},{-1,1},{-1,-1}},legalMoves);
			break;
		case "Queen":
			addLineMove(position,new int[][] {{1,0},{-1,0},{0,1},{0,-1},{1,1},{1,-1},{-1,1},{-1,-1}},legalMoves);
			break;
		case "King":
			addSingleMove(position,new int[][] {{1,0},{-1,0},{0,1},{0,-1},{1,1},{1,-1},{-1,1},{-1,-1}},legalMoves);
			break;
		}
		return legalMoves;
	}

	private void addPawnMove(Position position, PieceColor color, List<Position> legalMoves) {
		// for one move
		int direction = color == PieceColor.WHITE ? -1 : 1 ;
		Position newPos = new Position(position.getRow() + direction, position.getColumn());
		if (isPositionOnBoard(newPos) && board.getPiece(newPos.getRow(), newPos.getColumn()) == null) {
			legalMoves.add(newPos);
		}
		// for double move direction
		if((color == PieceColor.WHITE && position.getRow() == 6) || (color == PieceColor.BLACK && position.getRow() == 1)) {
			newPos = new Position(position.getRow() +2 * direction, position.getColumn());
		Position intermediatePos = new Position(position.getRow() + direction, position.getColumn());
		if(isPositionOnBoard(newPos) && board.getPiece(newPos.getRow(), newPos.getColumn()) == null && board.getPiece(intermediatePos.getRow(), intermediatePos.getColumn()) == null) {
			legalMoves.add(newPos);
			}
		}
		// capture diagonal
		int[] captureCol = {position.getColumn()-1, position.getColumn()+1 };
		 for(int col : captureCol) {
		newPos = new Position(position.getRow() + direction, col);
		if(isPositionOnBoard(newPos) && board.getPiece(newPos.getRow(), newPos.getColumn()) != null 
				&& board.getPiece(newPos.getRow(), newPos.getColumn()).getColor() != color){
			legalMoves.add(newPos);
			}
		 }
	}

	private void addLineMove(Position position, int[][] directions, List<Position> legalMoves) {
		for (int[] d : directions) {
			Position newPos = new Position(position.getRow() + d[0] , position.getColumn() + d[1]);
			while(isPositionOnBoard(newPos)) {
				if(board.getPiece(newPos.getRow(), newPos.getColumn()) == null) {
					legalMoves.add( new Position(newPos.getRow(),newPos.getColumn()));
					newPos = new Position(newPos.getRow() + d[0], newPos.getColumn() + d[1]);
				}else {
					if(board.getPiece(newPos.getRow(), newPos.getColumn()).getColor() != board.getPiece(position.getRow(), position.getColumn()).getColor()) {
						legalMoves.add(newPos);
					}
					break;
				}
			}
		}
	}
	
	private void addSingleMove(Position position, int[][] moves, List<Position> legalMoves) {
		for (int[] move : moves) {
			Position newPos = new Position(position.getRow() + move[0], position.getColumn() + move[1]);
			if(isPositionOnBoard(newPos) && (board.getPiece(newPos.getRow(), newPos.getColumn()) == null  ||  
					board.getPiece(newPos.getRow(), newPos.getColumn()).getColor() != board.getPiece(position.getRow(), position.getColumn()).getColor())) {
				legalMoves.add(newPos);
			}
		}
	}

	public boolean isGameOver() {
    boolean whiteKing = false;
    boolean blackKing = false;

    for (int row = 0; row < board.getBoard().length; row++) {
        for (int col = 0; col < board.getBoard()[row].length; col++) {

            Piece piece = board.getPiece(row, col);

            if (piece instanceof King) {

                if (piece.getColor() == PieceColor.WHITE) {
                    whiteKing = true;
                } else {
                    blackKing = true;
                }
            }
        }
    }
    	return !(whiteKing && blackKing);
	}

	public PieceColor getWinner() {
	boolean whiteKing = false;
	boolean blackKing = false;

	for (int row = 0; row < board.getBoard().length; row++) {
		for (int col = 0; col < board.getBoard()[row].length; col++) {

			Piece piece = board.getPiece(row, col);

			if (piece instanceof King) {

				if (piece.getColor() == PieceColor.WHITE) {
					whiteKing = true;
				} else {
					blackKing = true;
				}
			}
		}
	}

	if (!whiteKing) {
		return PieceColor.BLACK; // Black wins
	} else if (!blackKing) {
		return PieceColor.WHITE; // White wins
	} else {
		return null; // No winner yet or both kings are present
		}
	}
}
