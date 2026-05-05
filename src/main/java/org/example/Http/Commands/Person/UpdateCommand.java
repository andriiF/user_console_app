package org.example.Http.Commands.Person;

import org.example.Http.Commands.Command;
import org.example.Models.Person;
import org.example.Services.IOService;
import org.example.Services.PersonService;

public class UpdateCommand implements Command {

    private final PersonService personService = new PersonService();
    private final IOService ioService = new IOService();

    @Override
    public void handle() {
        System.out.println("\n=== Update Person ===");

        String id = this.ioService.readString("Enter ID: ");

        if (id.isEmpty()) {
            System.out.println("ID cannot be empty!");
            return;
        }

        Person oldPerson = this.personService.find(Integer.parseInt(id));

        String name = this.ioService.readString("Enter name [" + oldPerson.getName() + "]: ");
        name = name.isEmpty() ? oldPerson.getName() : name;

        int age = this.ioService.readInt("Enter age[" + oldPerson.getAge() + "]: ");
        age = age == 0 ? oldPerson.getAge() : age;
        String gender = this.ioService.readString("Enter gender[" + oldPerson.getGender() + "]: ");
        gender = gender.isEmpty() ? oldPerson.getGender() : gender;

        Person person = new Person(name, age, gender);

        this.personService.update(Integer.parseInt(id), person);

        System.out.println("Person updated successfully!");
    }
}
