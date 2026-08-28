package me.kveex;

import me.kveex.logic.GameInfo;
import me.kveex.render.Renderer;

import java.io.*;

public class Main {
    static void main(String[] args) {
        int removedAmount = 0;

        for (String arg : args) {
            if (arg.contains("--only-draw")) {
                GameInfo.load(1);
                Renderer.draw();
                return;
            }

            if (arg.contains("--removed-amount")) {
                try {
                    removedAmount = Integer.parseInt(arg.split("=")[1]);

                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        GameInfo gameInfo = GameInfo.load(removedAmount);

        do {
            Renderer.draw();
            Console console = System.console();

            if (console == null) {
                return;
            }

            gameInfo.getCursor().handleInputLine(console.readLine());
            gameInfo.tryEnd();
        } while (gameInfo.isRunning());

        GameInfo.save();

        Renderer.drawCloseScreen();
    }


}
