package org.example.collectionClasses;

import org.example.collectionClasses.app.managers.AppController;
import org.example.collectionClasses.app.managers.CommandRequest;
import org.example.collectionClasses.app.managers.CommandResult;

import java.util.Scanner;



/**
 * Entry point for the application.
 */
public class Main {

        public static void main(String[] args) {
            AppController appController = new AppController();
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.print("> ");
                String inputLine = scanner.nextLine().trim();

                CommandRequest request = new CommandRequest(inputLine);
                CommandResult result = appController.processCommand(request);

                System.out.println(result.getMessage());

                if (!result.isSuccess() && !inputLine.equals("exit")) {
                    System.out.println("Type 'help' to see available commands.");
                }
            }
        }
}

