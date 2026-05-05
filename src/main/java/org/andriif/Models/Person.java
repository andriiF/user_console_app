package org.andriif.Models;

import org.w3c.dom.Element;

public class Person implements Xmlable {
    int id;
    String name;
    int age;
    String gender;
    String[] xmlFields = {"id", "name", "age", "gender"};

    public Person() {
    }

    public Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String getTag() {
        return "person";
    }

    @Override
    public String[] getXmlFields() {
        return xmlFields;
    }

    public static Person fromElement(Element el) {
        try {
            return Xmlable.fromElement(el, Person.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
