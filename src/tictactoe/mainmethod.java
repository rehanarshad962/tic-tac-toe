package tictactoe;

import java.util.Scanner;

enum Player {
	X, O;
}

class Board {
	private char[][] grid;

	public Board() {
		grid = new char[3][3];
		initialize();
	}

	public void initialize() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				grid[i][j] = '-';
			}
		}
	}

	public void printBoard() {
		for (int i = 0; i < 3; i++) {
			System.out.println(grid[i][0] + "|" + grid[i][1] + "|" + grid[i][2]);
			if (i > 2) {
				System.out.println("___________");
			}
		}
	}

	public boolean placeMove(int row, int col, Player player) {
		if (row < 0 || row > 2 || col < 0 || col > 2 || grid[row][col] != '-') {
			return false;
		}
		grid[row][col] = player.name().charAt(0);
		return true;

	}

	public boolean checkWin(Player player) {
		char p = player.toString().charAt(0);

		for (int i = 0; i < 3; i++) {
			if (grid[i][0] == p && grid[i][1] == p && grid[i][2] == p) {
				return true;
			}
			if (grid[0][i] == p && grid[1][i] == p && grid[2][i] == p) {
				return true;
			}
		}
		if (grid[0][0] == p && grid[1][1] == p && grid[2][2] == p) {
			return true;
		}
		if (grid[0][2] == p && grid[1][1] == p && grid[2][0] == p) {
			return true;
		}
		return false;
	}
public boolean isDraw() {
	for (int i = 0; i < 3; i++) {
		for (int j = 0; j < 3; j++) {
			if(grid[i][j] == '-') {
				return false;
			}
		}
	}
	return true;
}

}
class Game {
	private Board board;
	private Player currentplayer;
	private Scanner sc;
	
	public Game() {
		board = new Board();
		currentplayer = Player.X;
		sc = new Scanner(System.in);
		
	}
	public void start() {
		while (true) {
			board.printBoard();
			
			System.out.println("Player " + currentplayer + " Enter row and column: ");
			int row = sc.nextInt();
			int col = sc.nextInt();
			if(!board.placeMove(row,col,currentplayer)) {
				System.out.println("Invalid Move. Try again.");
				continue;
			}
		if(board.checkWin(currentplayer)) {
			board.printBoard();
			System.out.println("Player " + currentplayer + " wins");
			break;
		}
		if(board.isDraw()) {
			board.printBoard();
			System.out.println("it's Draw");
			break;
		}
		switchPlayer();
	}
	}
		public void switchPlayer() {
			currentplayer = (currentplayer == Player.X) ? Player.O : Player.X;
		}
}
public class mainmethod {

	public static void main(String[] args) {
			Game game = new Game();
			game.start();
	}
}
