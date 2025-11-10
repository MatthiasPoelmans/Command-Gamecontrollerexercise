package com.example.gamecontroller;

public class CrouchCommand implements Command {
    private final GameController gameController;

    public CrouchCommand(GameController gameController) {
        this.gameController = gameController;
    }

    @Override
    public void execute() {
        gameController.actionCircle();
    }
}