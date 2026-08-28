package me.kveex.logic.obj;

import me.kveex.logic.GameInfo;

import java.io.Serializable;

public class Cursor implements Serializable {
    private static final int MAX_XY = 8;
    private static final int MIN_XY = 0;
    private int x = 0;
    private int y = 0;

    public void moveLeft() {
        this.x -= 1;

        if (this.x < MIN_XY) this.x = MAX_XY;
    }

    public void moveRight() {
        this.x += 1;

        if (this.x > MAX_XY) this.x = MIN_XY;
    }

    public void moveUp() {
        this.y -= 1;

        if (this.y < MIN_XY) this.y = MAX_XY;
    }

    public void moveDown() {
        this.y += 1;

        if (this.y > MAX_XY) this.y = MIN_XY;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void handleInputLine(String input) {
        GameInfo gameInfo = GameInfo.getInstance();

        if (input.equals("e")) {
            gameInfo.setRunning(false);
        } else {
            gameInfo.increaseMadeMovesAmount();

            char[] inputChars = input.toCharArray();

            for (char c : inputChars) {
                try {
                    int value = Integer.parseInt(String.valueOf(c));
                    boolean changed = gameInfo.getBoard().setValue(this.getY(), this.getX(), value);

                    if (changed) {
                        gameInfo.getBoard().markFilled();
                    } else {
                        gameInfo.increaseErrorsAmount();
                    }

                } catch (NumberFormatException _) {
                    if (c == 's') {
                        gameInfo.getCursor().moveDown();
                    } else if (c == 'w') {
                        gameInfo.getCursor().moveUp();
                    } else if (c == 'd') {
                        gameInfo.getCursor().moveRight();
                    } else if (c == 'a') {
                        gameInfo.getCursor().moveLeft();
                    }
                }
            }
        }
    }
}
