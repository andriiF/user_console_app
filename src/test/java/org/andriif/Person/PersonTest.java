package org.andriif.Person;

import org.andriif.Models.Person;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void defaultConstructorCreatesEmptyPerson() {
        Person person = new Person();
        assertEquals(0, person.getId());
        assertNull(person.getName());
        assertEquals(0, person.getAge());
        assertNull(person.getGender());
    }

    @Test
    void constructorSetsFields() {
        Person person = new Person("Alice", 30, "Female");
        assertEquals("Alice", person.getName());
        assertEquals(30, person.getAge());
        assertEquals("Female", person.getGender());
    }

    @Test
    void settersUpdateFields() {
        Person person = new Person();
        person.setId(5);
        person.setName("Bob");
        person.setAge(25);
        person.setGender("Male");

        assertEquals(5, person.getId());
        assertEquals("Bob", person.getName());
        assertEquals(25, person.getAge());
        assertEquals("Male", person.getGender());
    }
}
