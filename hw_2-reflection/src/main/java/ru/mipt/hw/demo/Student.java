package ru.mipt.hw.demo;

public class Student extends Person implements A {

    public String introduce() {
        return "Оригинальный метод introduce";
    }

    @Override
    public String sayHelloOverride() {
        return  "Оригинальный метод sayHelloOverride из Student";
    }

    @Override
    public String methodInterfaceA() {
        return "Оригинальный methodInterfaceA";
    }
}
