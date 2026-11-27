import java.util.Random;

public class Board {

    private static final int ROWS = 9;
    private static final int COLUMNS = 9;
    private static final int MINES = 10;

    private Square[][] squares;
    private Random random = new Random();

    //array

    public Board() {
        squares = new Square[ROWS][COLUMNS];

        for (int row = 0; row < ROWS; row++) {

            for (int column = 0; column < COLUMNS; column++) {

                squares[row][column] = new Square(row, column);

            }

        }

    }

    public Square getSquare(int row, int column) {
        return squares[row][column];
    }

    public void placeMines() {
        int row = random.nextInt(ROWS);
        int column = random.nextInt(COLUMNS);
    }
}
