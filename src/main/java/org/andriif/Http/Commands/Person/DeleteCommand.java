package org.andriif.Http.Commands.Person;

import org.andriif.Http.Commands.Command;
import org.andriif.Services.IOService;
import org.andriif.Services.PersonService;

public class DeleteCommand implements Command {
    private final PersonService personService = new PersonService();
    private final IOService ioService = new IOService();

    @Override
    public void handle() {
        System.out.println("\n=== Deleting Person ===");

        int id = this.ioService.readInt("Enter ID: ");

        if (id == 0) {
            System.out.println("ID cannot be zero!");
            return;
        }

        this.personService.delete(id);

        System.out.println("Person deleted successfully!");
    }

}
