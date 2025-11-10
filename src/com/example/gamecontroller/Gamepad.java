package com.example.gamecontroller;

import java.util.HashMap;
import java.util.Map;

public class Gamepad {
    private final Map<String, Command> buttonMappings = new HashMap<>();

    public void mapButton(String button, Command command) {
        buttonMappings.put(button, command);
    }

    public void pressButton(String button) {
        Command command = buttonMappings.get(button);
        if (command != null) {
            command.execute();
        } else {
            System.out.println("No command mapped to " + button);
        }
    }
}