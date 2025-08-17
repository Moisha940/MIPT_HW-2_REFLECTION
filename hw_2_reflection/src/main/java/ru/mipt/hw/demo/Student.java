package ru.mipt.hw.demo;

public class Student  implements A {
    private String name;

    public Student(String name) {
        this.name = name;

    }

    @Override
    public String getName(Integer a) {
        return name;
    }

    @Override
    public String getName(String a) {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    public void introduce() {
        System.out.println("Привет! Меня зовут" + this.name + ".");
    }
}
