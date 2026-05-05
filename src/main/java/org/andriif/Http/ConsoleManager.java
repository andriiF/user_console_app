package org.andriif.Http;

import org.andriif.Http.Commands.*;
import org.andriif.Http.Commands.Person.CreateCommand;
import org.andriif.Http.Commands.Person.DeleteCommand;
import org.andriif.Http.Commands.Person.ListCommand;
import org.andriif.Http.Commands.Person.UpdateCommand;

import java.util.*;

public class ConsoleManager {
    private final Scanner scanner;
    private final Map<Integer, Command> commandMap = new LinkedHashMap<>();

    public ConsoleManager() {
        commandMap.put(1, new CreateCommand());
        commandMap.put(2, new ListCommand());
        commandMap.put(3, new UpdateCommand());
        commandMap.put(4, new DeleteCommand());
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        displayMenu();
        while (true) {
            int choice = readInt("Enter your choice: ");
            if (choice == 0) {
                displayMenu();
            }
            if (choice == 5) {
                System.out.println("Exiting the program.");
                break;
            }

            Command command = commandMap.get(choice);
            if (command != null) {
                command.handle();
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n=== Person Management System ===");
        System.out.println("0. Show Menu");
        System.out.println("1. Create Person");
        System.out.println("2. List All Persons");
        System.out.println("3. Update Person");
        System.out.println("4. Delete Person");
        System.out.println("5. Exit");
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
