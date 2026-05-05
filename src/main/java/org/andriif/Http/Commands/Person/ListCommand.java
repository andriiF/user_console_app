package org.andriif.Http.Commands.Person;

import org.andriif.Http.Commands.Command;
import org.andriif.Services.PersonService;

public class ListCommand implements Command {
    private final PersonService personService;
    int equalSigns = 60;

    public ListCommand() {
        this.personService = new PersonService();
    }

    @Override
    public void handle() {
        System.out.println("\n=== List of all Persons ===");

        System.out.println(String.format("%-10s %-20s %-10s %-10s", "ID" ,"Name", "Age", "Gender"));
        System.out.println("=".repeat(equalSigns));
        this.personService.getList().forEach(person ->
                System.out.println(String.format("%-10d %-20s %-10d %-10s",
                        person.getId(),
                        person.getName(),
                        person.getAge(),
                        person.getGender()))
        );
        System.out.println("=".repeat(equalSigns));
    }
}
