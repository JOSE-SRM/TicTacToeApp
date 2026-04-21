import java.util.Random;

public class TicTacToe {

  static char[][] board = new char[3][3];
  static boolean isHumanTurn;
  static char humanSymbol;
  static char computerSymbol;

  public static void main(String[] args) {
    initializeBoard();
    printBoard();
    tossAndAssignSymbols();
    displayTossResult();

  }

  static void initializeBoard() {
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {
        board[i][j] = '-';
      }
    }
  }

  static void printBoard() {
    System.out.println("-------------");
    for (int i = 0; i < 3; i++) {
      System.out.print("| ");
      for (int j = 0; j < 3; j++) {
        System.out.print(board[i][j] + " | ");
      }
      System.out.print("\n");
      System.out.println("-------------");
    }
  }

  static void tossAndAssignSymbols() {
    Random rand = new Random();
    int player = rand.nextInt(2);
    if (player == 1) {
      humanSymbol = 'X';
      computerSymbol = 'O';
    } else {
      humanSymbol = 'O';
      computerSymbol = 'X';
    }
  }

  static void displayTossResult() {
    System.out.println("The first player is: " + ((humanSymbol == 'X') ? "Human" : "Computer"));
    System.out.println("The symbol for the human player is : " + humanSymbol);
    System.out.println("The symbol for the computer is : " + computerSymbol);
  }
}
