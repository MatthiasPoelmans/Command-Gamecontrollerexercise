package com.example.gamecontroller;

public class JumpCommand implements Command {
    private final GameController gameController;

    public JumpCommand(GameController gameController) {
        this.gameController = gameController;
    }

    @Override
    public void execute() {
        gameController.actionCross();
    }
}