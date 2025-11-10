package com.example.gamecontroller;

public class SwapWeaponCommand implements Command {
    private final GameController gameController;

    public SwapWeaponCommand(GameController gameController) {
        this.gameController = gameController;
    }

    @Override
    public void execute() {
        gameController.actionTriangle();
    }
}