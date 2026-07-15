package com.thwel.javaChessGame;

import java.awt.Color;

import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.SwingConstants;

public class ChessSquareComponent extends JButton {
	private int row;
	private int col;

	public ChessSquareComponent(int row, int col) {
		this.row = row;
		this.col = col;
		initButton();
	}

	private void initButton() {
		// set preferred size
		setPreferredSize(new Dimension(64, 64));

		// set Color
		if ((row + col) % 2 == 0) {
			setBackground(Color.LIGHT_GRAY);
		} else {
			setBackground(new Color(173, 216, 230)); // soft-light-blue
		}

		// set alignment center
		setHorizontalAlignment(SwingConstants.CENTER);
		setVerticalAlignment(SwingConstants.CENTER);

		// set font size
		setFont(new Font("Serif", Font.BOLD, 36));
	}

	public void setPieceSymbol(String symbol, Color color) {
		this.setText(symbol);
		this.setForeground(color); // for adjustment better visibility against background.

	}

	public void clearPieceSymbol() {
		this.setText("");

	}

}
