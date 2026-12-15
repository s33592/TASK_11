package ex6;
/*
 * Refactoring:
 * - Duplicated code: the eight win checks in winner() were replaced by a
 *   WINNING_LINES table checked in one loop (Replace Conditional Logic with Data),
 *   and the repeated "find empty cell" loops by findWinningMove/findFirstEmptyCell.
 * - Long method: suggestMove() and winner() split with Extract Method
 *   (isWinningLine, isEmpty, ...).
 * - Magic numbers/literals replaced with constants (EMPTY, CELL_COUNT, NO_MOVE).
 * - Removed comments that restated the code; removed a temp variable (Inline Temp).
 * - Second constructor now chains to the first one (this(s)).
 * - Public API and behavior are unchanged.
 */
public class TicTacToe {
	private static final char EMPTY = '-';
	private static final int CELL_COUNT = 9;
	private static final int NO_MOVE = -1;
	private static final int[][] WINNING_LINES = {
			{0, 1, 2}, {3, 4, 5}, {6, 7, 8},   // rows
			{0, 3, 6}, {1, 4, 7}, {2, 5, 8},   // columns
			{0, 4, 8}, {2, 4, 6}               // diagonals
	};

	public StringBuffer board;

	public TicTacToe(String s) {
		board = new StringBuffer(s);
	}

	public TicTacToe(String s, int position, char player) {
		this(s);
		board.setCharAt(position, player);
	}

	public int suggestMove(char player) {
		int winningMove = findWinningMove(player);
		return winningMove != NO_MOVE ? winningMove : findFirstEmptyCell();
	}

	public TicTacToe makeMove(int position, char player) {
		return new TicTacToe(board.toString(), position, player);
	}

	public char winner() {
		for (int[] line : WINNING_LINES) {
			if (isWinningLine(line)) {
				return board.charAt(line[0]);
			}
		}
		return EMPTY;
	}

	private int findWinningMove(char player) {
		for (int i = 0; i < CELL_COUNT; i++) {
			if (isEmpty(i) && makeMove(i, player).winner() == player) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private int findFirstEmptyCell() {
		for (int i = 0; i < CELL_COUNT; i++) {
			if (isEmpty(i)) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private boolean isWinningLine(int[] line) {
		char first = board.charAt(line[0]);
		return first != EMPTY
				&& board.charAt(line[1]) == first
				&& board.charAt(line[2]) == first;
	}

	private boolean isEmpty(int position) {
		return board.charAt(position) == EMPTY;
	}
}