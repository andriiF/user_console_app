package org.example.Http.Commands.Person;

import org.example.Http.Commands.Command;
import org.example.Models.Person;
import org.example.Services.IOService;
import org.example.Services.PersonService;

public class CreateCommand implements Command {
    private final PersonService personService = new PersonService();
    private final IOService ioService = new IOService();

    @Override
    public void handle() {
        System.out.println("\n=== Create New Person ===");

        String name = this.ioService.readString("Enter name: ");
        int age = this.ioService.readInt("Enter age: ");
        String gender = this.ioService.readString("Enter gender: ");

        Person person = new Person(name, age, gender);
        this.personService.create(person);

        System.out.println("Person created successfully!");
    }

}
