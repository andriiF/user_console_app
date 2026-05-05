package org.andriif.Repository;

import org.andriif.Models.Person;
import org.andriif.Parsers.XmlParser;

import java.util.List;

public class PersonRepository {
    private static final String XML_FILE_PATH = "db/persons.xml";
    private static final String ROOT_TAG = "persons";
    private static final String ITEM_TAG = "person";

    private final XmlParser xmlParser;

    public PersonRepository() {
        this.xmlParser = new XmlParser(XML_FILE_PATH, ROOT_TAG, ITEM_TAG);
    }

    public List<Person> getAll() {
        return xmlParser.load(Person::fromElement);
    }

    public void create(Person person) {
        List<Person> persons = xmlParser.load(Person::fromElement);
        int nextId = persons.stream().mapToInt(Person::getId).max().orElse(0) + 1;
        person.setId(nextId);
        persons.add(person);
        xmlParser.save(persons, Person::toElement);
    }

    public void update(int id, Person updatedPerson) {
        List<Person> persons = xmlParser.load(Person::fromElement);

        for (int i = 0; i < persons.size(); i++) {
            if (persons.get(i).getId() == id) {
                updatedPerson.setId(id);
                persons.set(i, updatedPerson);
                break;
            }
        }

        xmlParser.save(persons, Person::toElement);
    }

    public Person find(int id) {
        List<Person> persons = xmlParser.load(Person::fromElement);
        for (Person person : persons) {
            if (person.getId() == id) {
                return person;
            }
        }
        return null;
    }

    public void delete(int id) {
        List<Person> persons = xmlParser.load(Person::fromElement);
        persons.removeIf(person -> person.getId() == id);
        xmlParser.save(persons, Person::toElement);
    }
}
