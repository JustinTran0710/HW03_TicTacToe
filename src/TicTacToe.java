import java.util.Scanner;

public class TicTacToe
{


    private static final int ROW = 3;
    private static final int COL = 3;

    private static String[][] board = new String[ROW][COL];

    private static String player = "X";

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        boolean playAgain;

        do
        {
            clearBoard();

            player = "X";

            boolean gameOver = false;

            System.out.println("\nWelcome to Tic Tac Toe!");

            while (!gameOver)
            {
                display();

                System.out.println("\nPlayer " + player + "'s turn.");

                int rowMove;
                int colMove;

                rowMove = SafeInput.getRangedInt(in, "Enter row (1-3): ", 1, ROW);

                colMove = SafeInput.getRangedInt(in, "Enter column (1-3): ", 1, COL);
                rowMove--;
                colMove--;

                while (!isValidMove(rowMove, colMove))
                {
                    System.out.println("That space is already taken. Try again.");

                    display();

                    rowMove = SafeInput.getRangedInt(in, "Enter row (1-3): ", 1, 3);

                    colMove = SafeInput.getRangedInt(in, "Enter column (1-3): ", 1, 3);

                    rowMove--;
                    colMove--;
                }

                board[rowMove][colMove] = player;

                if (isWin(player))
                {
                    display();

                    System.out.println("\nPlayer " + player + " wins!");

                    gameOver = true;
                }

                else if (isTie())
                {
                    display();

                    System.out.println("\nThe game is a tie!");

                    gameOver = true;
                }

                else
                {
                    if (player.equals("X"))
                    {
                        player = "O";
                    }
                    else
                    {
                        player = "X";
                    }
                }
            }

            playAgain = SafeInput.getYNConfirm(in, "\nWould you like to play again? (Y/N): ");

        } while (playAgain);

        System.out.println("\nThanks for playing!");

        in.close();
    }

    //Clear the board
    private static void clearBoard()
    {
        for (int row = 0; row < ROW; row++)
        {
            for (int col = 0; col < COL; col++)
            {
                board[row][col] = " ";
            }
        }
    }

    //Displays the Board
    private static void display()
    {
        System.out.println();

        for (int row = 0; row < ROW; row++)
        {
            System.out.print(" ");

            for (int col = 0; col < COL; col++)
            {
                System.out.print(board[row][col]);

                if (col < COL - 1)
                {
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if (row < ROW - 1)
            {
                System.out.println("---+---+---");
            }
        }

        System.out.println();
    }

    //Checks if move is valid
    private static boolean isValidMove(int row, int col)
    {
        return board[row][col].equals(" ");
    }

    //Checks for win
    private static boolean isWin(String player)
    {
        return isRowWin(player) || isColWin(player) || isDiagnalWin(player);
    }

    private static boolean isRowWin(String player)
    {
        for (int row = 0; row < ROW; row++)
        {
            if (board[row][0].equals(player) &&
                    board[row][1].equals(player) &&
                    board[row][2].equals(player))
            {
                return true;
            }
        }

        return false;
    }

    private static boolean isColWin(String player)
    {
        for (int col = 0; col < COL; col++)
        {
            if (board[0][col].equals(player) &&
                    board[1][col].equals(player) &&
                    board[2][col].equals(player))
            {
                return true;
            }
        }

        return false;
    }

    private static boolean isDiagnalWin(String player)
    {
        if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player))
        {
            return true;
        }

        if (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player))
        {
            return true;
        }

        return false;
    }

        private static boolean isTie()
        {
            for (int row = 0; row < ROW; row++)
            {
                for (int col = 0; col < COL; col++)
                {
                    if (board[row][col].equals(" "))
                    {
                        return false;
                    }
                }
            }

            return true;
        }

}
/*
Class TicTacToe

    main()

    // Declarations

    num rowMove
    num colMove
    string player = "X"
    string playAgain = "Y"
    boolean gameOver

    while playAgain == "Y"
        clear the board
        player = "X"
        gameOver = false

    while gameOver == false
        display the board
        output "Player", player, "enter your row (1-3):"
        input rowMove
        output "Player", player, "enter your column (1-3):"
        input colMove
        rowMove = rowMove - 1
        colMove = colMove - 1

    while the move is not valid
      output "That space is already taken. Try again."
      output "Enter your row (1-3):"
      input rowMove
      output "Enter your column (1-3):"
      input colMove
      rowMove = rowMove - 1
      colMove = colMove - 1
    end while

    put player in the board at rowMove, colMove

    if player has won then
      display the board
      output "Player", player, "wins!"
      gameOver = true
    else if the game is a tie then
      display the board
      output "The game is a tie!"
      gameOver = true
    else
      if player == "X" then
        player = "O"
      else
        player = "X"
      endIf
    endIf
  end while

  output "Do you want to play again? (Y/N)"
  input playAgain
end while
output "Thanks for playing!"
return

end main

endClass
     */