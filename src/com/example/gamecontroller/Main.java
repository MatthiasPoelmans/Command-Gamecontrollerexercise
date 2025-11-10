package com.example.gamecontroller;

public class Main {
    public static void main(String[] args) {
        // Create receiver
        GameController controller = new GameController();

        // Create commands
        Command jumpCmd = new JumpCommand(controller);
        Command crouchCmd = new CrouchCommand(controller);
        Command swapCmd = new SwapWeaponCommand(controller);
        Command useCmd = new ReloadWeaponCommand(controller);

        // Create invoker
        Gamepad gamepad = new Gamepad();

        // === DEFAULT MAPPING ===
        System.out.println("DEFAULT CONTROLLER MAPPING");
        gamepad.mapButton("X", jumpCmd);
        gamepad.mapButton("Circle", crouchCmd);
        gamepad.mapButton("Triangle", swapCmd);
        gamepad.mapButton("Square", useCmd);

        gamepad.pressButton("X");
        gamepad.pressButton("Circle");

        System.out.println("\n REMAPPING: Swap X and Circle");

        // === REMAP AT RUNTIME ===
        gamepad.mapButton("X", crouchCmd);
        gamepad.mapButton("Circle", jumpCmd);

        gamepad.pressButton("X");
        gamepad.pressButton("Circle");
    }
}