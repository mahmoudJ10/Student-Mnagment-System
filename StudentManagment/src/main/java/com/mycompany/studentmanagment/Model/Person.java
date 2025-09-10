

package com.mycompany.studentmanagment.model;


public abstract class Person {
    protected String name;
    protected String email;
    protected int id;
    protected int age;

    public Person(int id, String name, String email, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    // Abstract method (Abstraction)
    public abstract String getRole();

    // Getters and Setters (Encapsulation)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-15s | Email: %-20s | Age: %2d | Role: %s",
                id, name, email, age, getRole());
    }
}