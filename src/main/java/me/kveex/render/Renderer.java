package me.kveex.render;


import me.kveex.logic.GameInfo;
import me.kveex.logic.obj.Board;
import me.kveex.logic.obj.Cursor;

public class Renderer {
    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void drawCloseScreen() {
        clearScreen();

        StringBuilder byeMessage = new StringBuilder();
        GameInfo gameInfo = GameInfo.getInstance();

        if (gameInfo.getBoard().getRemaining() != 0) {
            byeMessage.append("See you next time!\n");
        } else {


            byeMessage.append("You won!\n")
                    .append("Errors: ").append(gameInfo.getErrorsAmount())
                    .append("\n")
                    .append("Filled: ").append(gameInfo.getBoard().getFilledAmount())
                    .append("\n");

            if (gameInfo.getMadeMovesAmount() == 1) {
                byeMessage.append("!!! ONE LINER !!!");
            } else {
                byeMessage.append("Made moves: ").append(gameInfo.getMadeMovesAmount());
            }
        }

        System.out.println(byeMessage);
    }

    public static void draw() {
        clearScreen();

        StringBuilder ui = new StringBuilder();

        String statsString = drawStats();
        String boardString = drawBoard();

        ui.append(statsString);
        ui.append(boardString);

        System.out.println(ui);
    }

    private static String drawStats() {
        StringBuilder stats = new StringBuilder();
        GameInfo gameInfo = GameInfo.getInstance();

        stats.append(" Errors: ").append(gameInfo.getErrorsAmount())
                .append("         ")
                .append("Unfilled: ").append(gameInfo.getBoard().getRemaining())
                .append("\n");

        return stats.toString();
    }

    private static String drawBoard() {
        StringBuilder matrix = new StringBuilder();

        Board board = GameInfo.getInstance().getBoard();
        Cursor cursor = GameInfo.getInstance().getCursor();

        matrix.append("- - - - - - - - - - - - - - - -\n");

        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                if (x % 3 == 0) matrix.append("|");

                boolean cursorOnPos = cursor.getY() == y && cursor.getX() == x;

                String valueStart = cursorOnPos ? ">" : " ";
                String valueEnd = cursorOnPos ? "<" : " ";

                matrix.append(valueStart).append(board.getValue(y, x)).append(valueEnd);
                if (x == 8) matrix.append("|");
            }

            if (y % 3 == 2) {
                matrix.append("\n- - - - - - - - - - - - - - - -");
            }

            if (y != 8) matrix.append("\n");
        }

        return matrix.toString();
    }
}
