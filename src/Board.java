import java.util.Random;
import java.util.List;
import java.util.ArrayList;

public class Board {

    private static final int ROWS = 9;
    private static final int COLUMNS = 9;
    private static final int MINES = 10;

    private Square[][] squares;
    private boolean gameOver;
    private boolean firstClick = true;
    private Random random = new Random();

    //array

    public Board() {
        squares = new Square[ROWS][COLUMNS];

        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {
                squares[row][column] = new Square(row, column);

            }

        }
        placeMines();
        calculateNearbyMines();

    }

    public Square getSquare(int row, int column) {
        return squares[row][column];
    }

    public void placeMines() {
        int minesPlaced = 0;

        while (minesPlaced < MINES) {
            int row = random.nextInt(ROWS);
            int column = random.nextInt(COLUMNS);

            Square square = squares[row][column];

            if(!square.isMine()) {
                square.setMine(true);
                minesPlaced++;
            }
        }
    }

    public void ensureFirstClickSafe(Square square) {
        if (firstClick) {
            firstClick = false;

            if (square.isMine()) {
                square.setMine(false);
                placeMines();
                calculateNearbyMines();
            }
        }
    }

    public List<Square> getAdjacentSquares(int row, int column) {
        List<Square> adjacentSquares = new ArrayList<>();
        for (int r = row - 1; r <= row +1; r++) {
            for (int c = column - 1; c <= column + 1; c++) {
                if (r >= 0 && r < ROWS && c >= 0 && c < COLUMNS)   {
                    if (r != row || c != column) {
                        adjacentSquares.add(squares [r][c]);
                    }
                }
            }
        }
        return adjacentSquares;
    }

    public void calculateNearbyMines() {
        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {
                Square square = squares[row][column];
                List<Square> adjacentSquares = getAdjacentSquares(row, column);
                int mineCount = 0;
                for (Square adjacent : adjacentSquares) {
                    if (adjacent.isMine()) {
                        mineCount++;
                    }
                }
                square.setNearbyMines(mineCount);
            }
        }
    }

    public void reveal(Square square)  {
        if (square.isRevealed() ||square.isFlagged()) {
            return;
        }
        square.setRevealed(true);
        if (square.getNearbyMines() == 0) {
            List<Square> adjacentSquares = getAdjacentSquares(square.getRow(), square.getColumn());
            for (Square adjacent : adjacentSquares) {
                reveal(adjacent);
            }
        }
    }

    public void toggleFlag(Square square) {
        if (square.isRevealed()) {
            return;
        }
        square.toggleFlag();
    }

    public int countFlags() {
        int flags = 0;

        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {
                if (squares[row][column].isFlagged()) {
                    flags++;
                }
            }
        }
        return flags;
    }

    public boolean checkWin() {
        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {
                Square square = squares[row][column];

                if (!square.isMine() && !square.isRevealed()) {
                    return false;
                }
            }
        }
        return true;
    }

    public void endGame() {
        gameOver = true;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}
