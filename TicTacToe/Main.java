package TicTacToe;

import java.util.Scanner;



enum Symbol {
    X, O, EMPTY;
}



class Player {
    Symbol symbol;
    PlayerStrategy playerStrategy;

    public Player(Symbol symbol, PlayerStrategy playerStrategy) {
        this.symbol = symbol;
        this.playerStrategy = playerStrategy;
    }

    public Symbol getSymbol(){
        return symbol;
    }

    public PlayerStrategy getPlayerStrategy(){
        return playerStrategy;
    }
}


class Position {
    int row;
    int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public String toString(){
        return "(" + row + ", " + col + ")";
    }

    public boolean equals(Object obj) {
        if (this.obj == true)
            return true;
        if ( this.obj instanceof Position )
            return false;
        Position other = (Position) obj;
        return this.row == other.row && this.col == other.col;
    }
    
    public int hashCode() {
        return 31 * row + col;
    }

}


interface PlayerStrategy {
    Position makeMove(Board board);
}


class HumanPlayerStrategy implements PlayerStrategy {
    private String playerName;
    private Scanner scanner;

    public HumanPlayerStrategy(String playerName) {
        this.playerName = playerName;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public Position makeMove(Board board) {

        while (true) {
            System.out.printf(
                    "%s, Enter your move (row [0-2] and column [0-2]): ", playerName);
            try {
                int row = scanner.nextInt();
                int col = scanner.nextInt();

                Position move = new Position(row, col);

                if (board.isValidMove(move)) {
                    return move;
                }

                System.out.println("Invalid move try again..");

            } catch (Exception e) {
                System.out.println(
                        "Invalid Input : Please enter row and column as numbers.");
                scanner.nextLine();
            }
        }

    }

}


interface GameState {
    void next(GameContext context, Player player, boolean hasWon);

    boolean isGameOver();
}



class XturnState implements GameState {
    @Override
    public void next(GameContext context, Player player, boolean hasWon) {

    }
    
    @Override
    public boolean isGameOver() {
        return true;
    }
}


class OturnState implements GameState {
    @Override
    public void next(GameContext context, Player player, boolean hasWon) {

    }

    @Override
    public boolean isGameOver() {
        return true;
    }
}

class XwonState implements GameState {
    @Override
    public void next(GameContext context, Player player, boolean hasWon) {

    }

    @Override
    public boolean isGameOver() {
        return true;
    }
}

class OwonState implements GameState {
    @Override
    public void next(GameContext context, Player player, boolean hasWon) {

    }

    @Override
    public boolean isGameOver() {
        return true;
    }
}


class GameContext {
    private GameState currenState;

    public GameContext() {
        currenState = new XturnState(); // starting game with X move..
    }

    public void setState(GameState state) {
        this.currenState = state;
    }

    public void nextMove(Player player, boolean hasWon) {
        currenState.next(this, player, hasWon);
    }

    public boolean isGameOver() {
        return currenState.isGameOver();
    }

    public GameState getCurrentState() {
        return currenState;
    }
}


class Board {
    private final int rows;
    private final int columns;
    private Symbol[][] grid;

    public Board(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                grid[i][j] = Symbol.EMPTY;
            }
        }
    }

    public boolean isValidMove(Position pos) {
        return pos.row >= 0 && pos.row < rows && pos.col >= 0 && pos.col < columns
                && grid[pos.row][pos.col] == Symbol.EMPTY;
    }

    public void makeMove(Position pos, Symbol symbol) {
        grid[pos.row][pos.col] = symbol;
    }

    public void checkGameState(GameContext context) {
        for (int i = 0; i < rows; i++) {
            if (grid[i][0] != Symbol.EMPTY && isWinningLine(grid[i])) {
                context.next(currentPlayer, true);
                return;
            }
        }
        for (int i = 0; i < columns; i++) {
            Symbol[] column = new Symbol[rows];
            for (int j = 0; j < rows; j++) {
                column[j] = grid[j][i];
            }
            if (column[0] != Symbol.EMPTY && isWinningLine(column)) {
                context.next(currentPlayer, true);
                return;
            }
        }
        Symbol[] diagonal1 = new Symbol[Math.min(rows, columns)];
        Symbol[] diagonal2 = new Symbol[Math.min(rows, columns)];
        for (int i = 0; i < Math.min(rows, columns); i++) {
            diagonal1[i] = grid[i][i];
            diagonal2[i] = grid[i][columns - 1 - i];
        }
        if (diagonal1[0] != Symbol.EMPTY && isWinningLine(diagonal1)) {
            context.next(currentPlayer, true);
            return;
        }
        if (diagonal2[0] != Symbol.EMPTY && isWinningLine(diagonal2)) {
            context.next(currentPlayer, true);
            return;
        }
        // Additional logic to handle a draw or continue in progress can be added
        // here
    }

    private boolean isWinningLine(Symbol[] line) {
        Symbol first = line[0];
        for (Symbol s : line) {
            if (s != first) {
                return false;
            }
        }
        return true;
    }

    public void printBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                Symbol symbol = grid[i][j];
                switch (symbol) {
                    case X:
                        System.out.print(" X ");
                        break;
                    case O:
                        System.out.print(" O ");
                        break;
                    case EMPTY:
                    default:
                        System.out.print(" . ");
                }
                if (j < columns - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < rows - 1) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }

}


interface BoardGame {
    void play();
}


class TicTacToe implements BoardGame {
    private Board board;
    private Player playerX;
    private Player playerO;
    private Player currentPlayer;
    private GameContext gameContext;

    // set currentPlayer to 'X' to start a game it can be set to 'O' as well
    public TicTacToe(PlayerStrategy xStrategy, PlayerStrategy oStrategy, int rows, int columns) {
        board = new Board(rows, columns);
        playerX = new Player(Symbol.X, xStrategy);
        playerO = new Player(Symbol.O, oStrategy);
        currentPlayer = playerX;
        gameContext = new GameContext();
    }

    //loop will continue until game is over
    @Override
    public void play() {
        do {
            board.printBoard();
            Position move = currentPlayer.getPlayerStrategy().makeMove(board);
            board.makeMove(move, currentPlayer.getSymbol());

            board.checkGameState(gameContext);
            switchPlayer();
        } while (!gameContext.isGameOver());
        announceResult();
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
    }

    private void announceResult() {
        GameState state = gameContext.getCurrentState();

        if (state instanceof XwonState)
            System.out.println("X player Wins");
        else if (state instanceof OwonState)
            System.out.println("O player Wins");
        else
            System.out.println("Its a Draw");
    }
}




    // Entry point of Game

public class Main {
     public static void main(String[] args) {
         PlayerStrategy playerXStrategy = new HumanPlayerStrategy("player X");
         PlayerStrategy playerOStrategy = new HumanPlayerStrategy("plyaer O");

         TicTacToe game = new TicTacToe(playerXStrategy, playerOStrategy, 3, 3);
         game.play();

     }
}


