package org.example.exceptions;

public class EmptyInventory extends Exception {
    public EmptyInventory(String message) {
        super(message);
    }
}
