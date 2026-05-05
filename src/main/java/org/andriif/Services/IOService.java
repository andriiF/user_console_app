package org.andriif.Services;

import java.util.Scanner;

public class IOService {

    private final Scanner scanner;

    public IOService() {
        this.scanner = new Scanner(System.in);
    }

    public String readString(String prompt) {
        System.out.print(prompt);
        return this.scanner.nextLine();
    }

    public int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);

                String in = this.scanner.nextLine();
                int value = 0;
                if (!in.isEmpty()) {
                    value = Integer.parseInt(in);
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
