import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

  static char[][] board = new char[3][3];
  static boolean isHumanTurn;
  static char humanSymbol;
  static char computerSymbol;
  static boolean gameOver = false;

  public static void main(String[] args) {
    initializeBoard();
    tossAndAssignSymbols();
    displayTossResult();

    while (!gameOver) {
      printBoard();

      if (isHumanTurn) {
        System.out.println("\n--- Human Turn (" + humanSymbol + ") ---");
        int slot = getUserSlot();
        int row = getRowFromSlot(slot);
        int col = getColFromSlot(slot);

        if (isValidMove(row, col)) {
          placeMove(row, col, humanSymbol);
          if (hasWon(humanSymbol)) {
            printBoard();
            System.out.println("Congratulations! You won!");
            gameOver = true;
          } else if (isDraw()) {
            printBoard();
            System.out.println("It's a draw!");
            gameOver = true;
          }
          isHumanTurn = false;
        } else {
          System.out.println("Invalid move! Try again.");
        }
      } else {
        System.out.println("\n--- Computer Turn (" + computerSymbol + ") ---");
        computerMove();
        if (hasWon(computerSymbol)) {
          printBoard();
          System.out.println("Computer wins! Better luck next time.");
          gameOver = true;
        } else if (isDraw()) {
          printBoard();
          System.out.println("It's a draw!");
          gameOver = true;
        }
        isHumanTurn = true;
      }
    }
  }

  static void initializeBoard() {
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {
        board[i][j] = '-';
      }
    }
  }

  static void printBoard() {
    System.out.println("-------- Current Board --------");
    System.out.println("-------------");
    for (int i = 0; i < 3; i++) {
      System.out.print("| ");
      for (int j = 0; j < 3; j++) {
        System.out.print(board[i][j] + " | ");
      }
      System.out.print("\n");
      System.out.println("-------------");
    }
    System.out.println("\n");
  }

  static void tossAndAssignSymbols() {
    Random rand = new Random();
    int player = rand.nextInt(2);
    if (player == 1) {
      humanSymbol = 'X';
      computerSymbol = 'O';
      isHumanTurn = true;
    } else {
      humanSymbol = 'O';
      computerSymbol = 'X';
    }
  }

  static void displayTossResult() {
    System.out.println("-------- Toss Results --------");
    System.out.println("The first player is: " + ((humanSymbol == 'X') ? "Human" : "Computer"));
    System.out.println("The symbol for the human player is : " + humanSymbol);
    System.out.println("The symbol for the computer is : " + computerSymbol);
    System.out.println("----------------" + "\n");
  }

  static int getUserSlot() {
    Scanner input = new Scanner(System.in);
    int slotNumber = 0;
    System.out.println("Enter the slot number (1-9) for new move: ");
    while (slotNumber < 1 || slotNumber > 9) {
      slotNumber = input.nextInt();
      System.out.println("----------------");
      if (slotNumber < 0 || slotNumber > 9) {
        System.out.println("Enter a valid slot number (1-9): ");
      }
    }
    return slotNumber;
  }

  static int getRowFromSlot(int slot) {
    return (int) ((slot - 1) / 3);
  }

  static int getColFromSlot(int slot) {
    return (int) ((slot - 1) % 3);
  }

  static boolean isValidMove(int row, int col) {
    if (board[row][col] == '-') {
      return true;
    }
    return false;
  }

  static void placeMove(int row, int col, char symbol) {
    board[row][col] = symbol;
  }

  static void computerMove() {
    Random random = new Random();
    boolean moved = false;

    while (!moved) {
      int slot = random.nextInt(9) + 1;
      int row = getRowFromSlot(slot);
      int col = getColFromSlot(slot);

      if (isValidMove(row, col)) {
        placeMove(row, col, computerSymbol);
        System.out.println("Computer placed " + computerSymbol + " in slot " + slot);
        moved = true;
      }
    }
  }

  static boolean hasWon(char symbol) {
    for (int i = 0; i < 3; i++) {
      if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) ||
          (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)) {
        return true;
      }
    }
    if ((board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
        (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)) {
      return true;
    }
    return false;
  }

  static boolean isDraw() {
    for (int r = 0; r < 3; r++) {
      for (int c = 0; c < 3; c++) {
        if (board[r][c] == '-') {
          return false;
        }
      }
    }
    return true;
  }
}
