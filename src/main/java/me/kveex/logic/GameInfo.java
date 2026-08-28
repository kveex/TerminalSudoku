package me.kveex.logic;

import me.kveex.logic.obj.Board;
import me.kveex.logic.obj.Cursor;

import java.io.*;

public class GameInfo implements Serializable {
    private static GameInfo instance = null;
    private transient boolean running = true;
    private final Board board;
    private final Cursor cursor;
    private int errorsAmount;
    private int madeMovesAmount;

    public GameInfo(int removed) {
        board = new Board(removed);
        cursor = new Cursor();
        errorsAmount = 0;
        madeMovesAmount = 0;
    }

    public GameInfo(GameInfo gameInfo) {
        board = gameInfo.getBoard();
        cursor = gameInfo.getCursor();
        errorsAmount = gameInfo.getErrorsAmount();
        madeMovesAmount = gameInfo.getMadeMovesAmount();
    }

    public static synchronized GameInfo getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Game instance has not been created yet!");
        }

        return instance;
    }

    public void tryEnd() {
        if (!this.getBoard().isFilled()) return;

        this.running = false;
    }

    public Board getBoard() {
        return board;
    }

    public Cursor getCursor() {
        return cursor;
    }

    public boolean isRunning() {
        return running;
    }

    public int getErrorsAmount() {
        return errorsAmount;
    }

    public int getMadeMovesAmount() {
        return madeMovesAmount;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    public void increaseMadeMovesAmount() {
        this.madeMovesAmount += 1;
    }

    public void increaseErrorsAmount() {
        this.errorsAmount += 1;
    }

    public static void save() {
        try {
            FileOutputStream fileOuy = new FileOutputStream("data.sudoku");
            ObjectOutputStream out = new ObjectOutputStream(fileOuy);
            out.writeObject(instance);
            out.close();
            fileOuy.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static GameInfo load(int removedAmount) {
        try {
            FileInputStream fileIn = new FileInputStream("data.sudoku");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            GameInfo gameInfo = (GameInfo) in.readObject();
            in.close();
            fileIn.close();

            if (gameInfo.getBoard().isFilled()) {
                instance = new GameInfo(removedAmount);
            } else {
                instance = new GameInfo(gameInfo);
            }
        } catch (FileNotFoundException | ClassNotFoundException i) {
            instance = new GameInfo(removedAmount);
        } catch (IOException i) {
            throw new RuntimeException(i);
        }

        return instance;
    }
}
