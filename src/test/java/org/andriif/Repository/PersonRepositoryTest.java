package org.andriif.Repository;

import org.andriif.Models.Person;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class PersonRepositoryTest {
    private static final String DB_FILE = "db/persons.xml";
    private PersonRepository repository;

    @BeforeEach
    void setUp() {
        new File("db").mkdirs();
        new File(DB_FILE).delete();
        repository = new PersonRepository();
    }

    @AfterEach
    void tearDown() {
        new File(DB_FILE).delete();
    }

    @Test
    void createAssignsIdStartingAtOne() {
        Person person = new Person("Alice", 30, "Female");
        repository.create(person);
        assertEquals(1, person.getId());
    }

    @Test
    void createAutoIncrementsId() {
        repository.create(new Person("Alice", 30, "Female"));
        Person second = new Person("Bob", 25, "Male");
        repository.create(second);
        assertEquals(2, second.getId());
    }

    @Test
    void getAllReturnsAllPersons() {
        repository.create(new Person("Alice", 30, "Female"));
        repository.create(new Person("Bob", 25, "Male"));
        assertEquals(2, repository.getAll().size());
    }

    @Test
    void findReturnsCorrectPerson() {
        Person alice = new Person("Alice", 30, "Female");
        repository.create(alice);

        Person found = repository.find(alice.getId());
        assertNotNull(found);
        assertEquals("Alice", found.getName());
        assertEquals(30, found.getAge());
        assertEquals("Female", found.getGender());
    }

    @Test
    void findReturnsNullForMissingId() {
        assertNull(repository.find(999));
    }

    @Test
    void updateChangesPersonData() {
        Person alice = new Person("Alice", 30, "Female");
        repository.create(alice);

        repository.update(alice.getId(), new Person("Alice Updated", 31, "Female"));

        Person updated = repository.find(alice.getId());
        assertEquals("Alice Updated", updated.getName());
        assertEquals(31, updated.getAge());
    }

    @Test
    void deleteRemovesPerson() {
        Person alice = new Person("Alice", 30, "Female");
        repository.create(alice);

        repository.delete(alice.getId());

        assertNull(repository.find(alice.getId()));
    }

    @Test
    void deleteOnlyRemovesTargetPerson() {
        Person alice = new Person("Alice", 30, "Female");
        Person bob = new Person("Bob", 25, "Male");
        repository.create(alice);
        repository.create(bob);

        repository.delete(alice.getId());

        assertEquals(1, repository.getAll().size());
        assertNotNull(repository.find(bob.getId()));
    }
}
