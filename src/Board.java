public class Board {

    private static final String EMPTY = "·";
    private String[][] board;

    public Board() {
        board = new String[3][3];
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                board[row][col] = EMPTY;
            }
        }
    }

    @Override
    public String toString() {
        String s = "  ";
        for(int i = 1; i <= board[0].length; i++) {
            s += i + " ";
        }
        s += "\n";
        for (int row = 0; row < board.length; row++) {
            s += (row + 1) + " ";
            for (int col = 0; col < board[0].length; col++) {
                s += board[row][col] + " ";
            }
            s += "\n";
        }
        return s;
    }

    public void shootAi(Player playerAi, Player human) {
        // Primera regla. Si la IA puede ganar, ganar
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (board[row][col].equals(EMPTY)) {
                    shoot(row + 1, col + 1, playerAi);
                    if (wins(playerAi)) {
                        return;
                    } else {
                        board[row][col] = EMPTY;
                    }
                }
            }
        }
        // Segunda regla. Bloquear
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (shoot(row + 1, col + 1, human)) {
                    if (wins(human)) {
                        board[row][col] = playerAi.getSymbol();
                        return;
                    } else {
                        board[row][col] = EMPTY;
                    }
                }
            }
        }
        // Tercera regla. Elegir el centro
        if (board[1][1].equals(EMPTY)) {
            board[1][1] = playerAi.getSymbol();
            return;
        }
        // Cuarta regla. Posición aleatoria
        int row = (int) (Math.random() * board.length);
        int col = (int) (Math.random() * board.length);
        while (!board[row][col].equals(EMPTY)) {
            row = (int) (Math.random() * board.length);
            col = (int) (Math.random() * board.length);
        }
        board[row][col] = playerAi.getSymbol();
    }

    public boolean shoot(int row, int col, Player player) {
        if (board[row - 1][col - 1].equals(EMPTY)) {
            board[row - 1][col - 1] = player.getSymbol();
            return true;
        }
        return false;
    }

    public boolean wins(Player player) {
        // filas
        for (int row = 0; row < board.length; row++) {
            int aciertos = 0;
            for (int col = 0; col < board[0].length; col++) {
                if (board[row][col].equals(player.getSymbol())) {
                    aciertos++;
                    if (aciertos == 3) {
                        return true;
                    }
                }
            }
        }
        // columnas
        for (int col = 0; col < board[0].length; col++) {
            int aciertos = 0;
            for (int row = 0; row < board.length; row++) {
                if (board[row][col].equals(player.getSymbol())) {
                    aciertos++;
                    if (aciertos == 3) {
                        return true;
                    }
                }
            }
        }
        // diagonal natural
        int aciertos = 0;
        for (int i = 0; i <  board.length; i++) {
            if (board[i][i].equals(player.getSymbol())) {
                aciertos++;
                if (aciertos == 3) {
                    return true;
                }
            }
        }
        // diagonal invertida
        aciertos = 0;
        for (int row = 0; row < board.length; row++) {
            if (board[row][2 - row].equals(player.getSymbol())) {
                aciertos++;
                if (aciertos == 3){
                    return true;
                }
            }
        }

        return false;
    }

    // Hay que comprobar antes el wins()
    public boolean draw() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (board[row][col].equals(EMPTY)) {
                    return false;
                }
            }
        }
        return true;
    }


}

