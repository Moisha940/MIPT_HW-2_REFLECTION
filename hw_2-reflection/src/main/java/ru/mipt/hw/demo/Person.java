package ru.mipt.hw.demo;

import ru.mipt.hw.annotations.Cache;

public class Person implements B {

    @Cache
    public String sayHello() {
        return  "Оригинальный метод sayHello";
    }

    @Cache
    public String sayHelloOverride() {
        return  "Оригинальный метод sayHelloOverrided";
    }

    @Override
    @Cache
    public String methodInterfaceB() {
        return "Оригинальный метод methodInterfaceB";
    }
}
