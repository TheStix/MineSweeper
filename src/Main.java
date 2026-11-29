import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.input.MouseButton;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class Main extends Application {

    private Board board;
    private Button[][] buttons = new Button[9][9];
//start
        @Override
        public void start(Stage stage) {
            GridPane grid = new GridPane();

            board = new Board();

            Label mineCounter = new Label("Minor kvar: 10");
            Button newGameButton = new Button("Nytt spel");

            newGameButton.setOnAction(event -> startNewGame(mineCounter));

            createBoardUI(grid, mineCounter);

            stage.setTitle("Mine sweeper");

            VBox root = new VBox(10);
            root.getChildren().addAll(mineCounter, newGameButton, grid);

            Scene scene = new Scene(root);
            stage.setScene(scene);

            stage.show();
        }

        private void createBoardUI(GridPane grid, Label mineCounter) {

            for (int row = 0; row < 9; row++) {
                for (int column = 0; column < 9; column++) {
                    Button button = new Button();
                    int buttonRow = row;
                    int buttonColumn = column;
                    button.setFocusTraversable(false);

                    buttons[row][column] = button;

                    button.setPrefSize(40, 40);

                    button.setOnAction(event -> handleLeftClick(buttonRow, buttonColumn, mineCounter));

                    button.setOnMouseClicked(event -> {
                        if (event.getButton() == MouseButton.SECONDARY) {
                            handleRightClick(buttonRow, buttonColumn, mineCounter);
                        }
                    });

                    grid.add(button, column, row);
                }
            }
        }

        // vänsterclick
        private void handleLeftClick(int row, int column, Label mineCounter) {
            Square square = board.getSquare(row, column);

            if (board.isGameOver() || square.isFlagged()) {
                return;
            }

            board.ensureFirstClickSafe(square);

            if (square.isMine()) {
                board.endGame();
                updateBoard();
                mineCounter.setText("Du förlorade!");

            } else {
                board.reveal(square);
                updateBoard();

                if (board.checkWin()) {
                    board.endGame();
                    mineCounter.setText("Du vann!");
                }
            }
        }

        //högerklick

    private void handleRightClick(int row, int column, Label mineCounter) {
            if (board.isGameOver()) {
                return;
            }

            Square square = board.getSquare(row, column);

            board.toggleFlag(square);
            updateBoard();
            mineCounter.setText("Minor kvar: " + (10 - board.countFlags()));
    }

        //starta nytt spel
        private void startNewGame(Label mineCounter) {
            board = new Board();

            mineCounter.setText("Minor kvar: 10");

            for (int row = 0; row < 9; row++) {
                for (int column = 0; column < 9; column++)  {
                    buttons[row][column].setText("");
                    buttons[row][column].setDisable(false);
                    }
                }

        }

        // updatera spelplan
        private void updateBoard() {
            for (int row = 0; row < 9; row++) {
                for (int column = 0; column < 9; column++) {
                    Square square = board.getSquare(row, column);
                    Button button = buttons[row][column];

                    if (square.isRevealed())    {
                        button.setText(String.valueOf(square.getNearbyMines()));
                        button.setDisable(true);
                    } else if (square.isFlagged()) {
                        button.setText("\uD83D\uDEA9");
                    } else {
                        button.setText("");
                    }

                    if (board.isGameOver() && square.isMine()) {
                        button.setText("\uD83D\uDCA3");
                        button.setDisable(true);
                    }
                }
            }
        }

        public static void main(String[] args) {
            launch(args);
        }
    }

