package org.example.collectionClasses.app.managers;

import java.util.NoSuchElementException;
import java.util.Scanner;
public class InputManager {
    private Scanner scanner;

    public InputManager(Scanner scanner) {
        this.scanner = scanner;
    }

    public String nextLine() {
        try {
            if (scanner.hasNextLine()) {
                return scanner.nextLine().trim();
            }
        } catch (NoSuchElementException e) {
            System.err.println("Input stream closed unexpectedly.");
        }
        return null;
    }

    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

    public Scanner getScanner() {
        return scanner;
    }
}