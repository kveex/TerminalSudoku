package me.kveex.logic.obj;

import java.io.Serializable;
import java.util.Random;

public class Board implements Serializable {
    private final int[][] matrix = new int[9][9];
    private int filledAmount = 0;
    private int remaining;

    public Board(int removed) {
        fillDiagonal();
        fillRest(0, 0);

        if (removed == 0) {
            Random random = new Random();

            int removedAmount = random.nextInt(15, 51);
            remaining = removedAmount;
            removeDigits(removedAmount);
        } else {
            removeDigits(removed);
            remaining = removed;
        }
    }

    private boolean usedInBox(int startY, int startX, int value) {
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                if (matrix[startY + y][startX + x] == value) return true;
            }
        }
        return false;
    }

    private boolean usedInCol(int column, int value) {
        for (int y = 0; y < 9; y++) {
            if (matrix[y][column] == value) return true;
        }

        return false;
    }

    private boolean usedInRow(int row, int value) {
        for (int x = 0; x < 9; x++) {
            if (matrix[row][x] == value) return true;
        }

        return false;
    }

    private boolean checkIfSafe(int row, int column, int value) {
        int startY = row - row % 3;
        int startX = column - column % 3;
        
        return !usedInBox(startY, startX, value) && !usedInCol(column, value) && !usedInRow(row, value);
    }

    private void fillBox(int startY, int startX) {
        Random random = new Random();
        int value;

        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {

                do {
                    value = random.nextInt(9) + 1;
                } while (usedInBox(startY, startX, value));

                matrix[startY + y][startX + x] = value;
            }
        }
    }

    private void fillDiagonal() {
        for (int xy = 0; xy < 9; xy += 3) {
            fillBox(xy, xy);
        }
    }

    private boolean fillRest(int row, int column) {
        if (row == 9) return true;

        if (column == 9) return fillRest(row + 1, 0);

        if (matrix[row][column] != 0) return fillRest(row, column + 1);

        for (int value = 1; value <= 9; value++) {
            if (checkIfSafe(row, column, value)) {
                matrix[row][column] = value;
                if (fillRest(row, column + 1)) return true;
                matrix[row][column] = 0;
            }
        }

        return false;
    }

    private void removeDigits(int amount) {
        Random random = new Random();

        while (amount > 0) {
            int cellIndex = random.nextInt(81);

            int row = cellIndex / 9;
            int column = cellIndex % 9;

            if (matrix[row][column] != 0) {
                matrix[row][column] = 0;
                amount--;
            }
        }
    }


    public int getValue(int y, int x) {
        return matrix[y][x];
    }

    public boolean setValue(int y, int x, int value) {
        if (matrix[y][x] != 0) return false;

        if (!checkIfSafe(y, x, value)) return false;

        matrix[y][x] = value;

        return true;
    }

    public void markFilled() {
        this.filledAmount += 1;
        this.remaining -= 1;
    }

    public boolean isFilled() {
        return remaining == 0;
    }

    public int getRemaining() {
        return remaining;
    }

    public int getFilledAmount() {
        return filledAmount;
    }
}
