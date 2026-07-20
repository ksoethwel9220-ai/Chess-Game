package com.thwel.javaChessGame;

import java.awt.Color;

import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class ChessGameGUI extends JFrame {
	private final ChessSquareComponent[][] squares = new ChessSquareComponent[8][8];
	private final ChessGame game = new ChessGame();
	
	private final Map<Class<? extends Piece>, String> pieceUnicodeMap = new HashMap<>() {
		{
			put(Pawn.class, "\u265F");
			put(Rook.class, "\u265C");
			put(Knight.class, "\u265E");
			put(Bishop.class, "\u265D");
			put(Queen.class, "\u265B");
			put(King.class, "\u265A");
		}
	};
	
	public ChessGameGUI() {
		setTitle("Chess Game");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new GridLayout(8, 8));
		initializeBoard();
		addGameResetOption();
		pack(); // adjust window size to fit the chessBoard.
		setVisible(true);

	}

	private void initializeBoard() {
		for (int row = 0; row < squares.length; row++) {
			for (int col = 0; col < squares[row].length; col++) {
				final int finalRow = row;
				final int finalCol = col; // get each of square on the board
				ChessSquareComponent square = new ChessSquareComponent(row, col);
				// handle every event of click.
				square.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						handleSquareClick(finalRow, finalCol);
					}
				});
				add(square);
				squares[row][col] = square;
			}
		}
		refreshBoard();
	}

	private void refreshBoard() {
		ChessBoard board = game.getBoard();
		for (int row = 0; row < 8; row++) {
			for (int col = 0; col < 8; col++) {
				Piece piece = board.getPiece(row, col); // assuming the ChessBoard has a getPiece method.
				if (piece != null) {
					String symbol = pieceUnicodeMap.get(piece.getClass());
					Color color = (piece.getColor() == PieceColor.WHITE) ? Color.WHITE : Color.BLACK;

					squares[row][col].setPieceSymbol(symbol, color);
				} else {
					squares[row][col].clearPieceSymbol();
				}
			}
		}
	}

	private void handleSquareClick(int row, int col) {
		boolean moveResult = game.handleSquareSelection(row, col);
		clearHighlight();
		// if moved,refresh & check game state without highlight a new move.
		if (moveResult) {
			refreshBoard();
			checkGameState();
			checkGameOver();
		} else if (game.isPieceSelected()) { // if only piece selecting
			highlightLegalMove(new Position(row, col));
		}
		refreshBoard();
	}
	
	private void checkGameState() {
		PieceColor currentPlayer = game.getCurrentPlayerColor();
		boolean inCheck = game.isInCheck(currentPlayer);
		if (inCheck) {
			JOptionPane.showMessageDialog(this, currentPlayer + " is in Check!");
		}
	}
	
	private void highlightLegalMove(Position position) {
		List<Position> legalMove = game.getLegalMoveForPieceAt(position);
		for (Position move : legalMove) {
			squares[move.getRow()][move.getColumn()].setBackground(Color.GREEN);
		}
	}

	private void clearHighlight() {
		for (int row = 0; row < 8; row++) {
			for (int col = 0; col < 8; col++) {
				squares[row][col].setBackground((row + col) % 2 == 0 ? Color.LIGHT_GRAY : new Color(173, 216, 230));
			}
		}
	}
	
	private void addGameResetOption() {
		JMenuBar menuBar = new JMenuBar();
		JMenu gameMenu = new JMenu("Game");
		JMenuItem resetItem = new JMenuItem("Reset");
		resetItem.addActionListener(e -> resetGame());
		gameMenu.add(resetItem);
		menuBar.add(gameMenu);
		setJMenuBar(menuBar);
	}

	private void resetGame() {
		game.resetGame();
		refreshBoard();
	}

	private void checkGameOver() {
		if (game.isGameOver()) {
        	PieceColor winner = game.getWinner();
        	JOptionPane.showMessageDialog(
                this,
                winner + " Wins!");
			int response = JOptionPane.showConfirmDialog(this, "Game Over! Would you like to play again?", "GameOver.",
				JOptionPane.YES_NO_OPTION);
			if (response == JOptionPane.YES_OPTION) {
				resetGame();
			} else {
				System.exit(0);
			}
		}	
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(ChessGameGUI::new);
	}
}
