package ru.mipt.hw;

import ru.mipt.hw.demo.Student;
import ru.mipt.hw.utils.Utils;


public class App {
    public static void main(String[] args) throws InstantiationException, IllegalAccessException {
        Student proxyStudent = Utils.cache(new Student());

    }
}
