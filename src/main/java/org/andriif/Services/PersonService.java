package org.andriif.Services;

import org.andriif.Models.Person;
import org.andriif.Repository.PersonRepository;

import java.util.List;

public class PersonService {
    private final PersonRepository repository;

    public PersonService() {
        this.repository = new PersonRepository();
    }

    public void create(Person person) {
        this.repository.create(person);
    }

    public Person find(int id) {
        return this.repository.find(id);
    }

    public void delete(int id) {
        this.repository.delete(id);
    }

    public void update(int id, Person person) {
        this.repository.update(id, person);
    }

    public List<Person> getList() {
        return this.repository.getAll();
    }
}
