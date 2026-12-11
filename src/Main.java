import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean gameOver = false;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter name for player X:");
        String name1 = input.nextLine();
        System.out.println("Enter name for player O:");
        String name2 = input.nextLine();
        Player p1 = new Player(name1, "X", false);
        Player p2 = new Player(name2, "O", true);
        Player currentPlayer = p1;
        Board board = new Board();
        boolean acierto;
        while (!gameOver) {
            System.out.println(board);
            if (currentPlayer.isAi()) {
                acierto = true;
                board.shootAi(currentPlayer, currentPlayer == p1 ? p2 : p1);
            } else {
                System.out.println(currentPlayer.getName() +"(" + currentPlayer.getSymbol() + ") enter row:");
                int row = input.nextInt();
                System.out.println(currentPlayer.getName() +"(" + currentPlayer.getSymbol() + ") enter column:");
                int col = input.nextInt();
                if (board.shoot(row, col, currentPlayer)) {
                    acierto = true;
                } else {
                    acierto = false;
                    System.out.println("Only empty cells. Play again");
                }
            }
            if (board.wins(currentPlayer)) {
                System.out.println(board);
                System.out.println("You win: " + currentPlayer.getName());
                gameOver = true;
            } else {
                if (board.draw()) {
                    System.out.println(board);
                    System.out.println("It is a draw");
                    gameOver = true;
                }
            }
            if (acierto) {
                if (currentPlayer == p1) {
                    currentPlayer = p2;
                } else {
                    currentPlayer = p1;
                }
            }
        }

    }
}
