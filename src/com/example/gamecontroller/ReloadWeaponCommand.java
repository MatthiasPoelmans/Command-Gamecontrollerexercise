package com.example.gamecontroller;

public class ReloadWeaponCommand implements Command {
    private final GameController gameController;

    public ReloadWeaponCommand(GameController gameController) {
        this.gameController = gameController;
    }

    @Override
    public void execute() {
        gameController.actionCircle();
    }
}