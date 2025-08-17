package ru.mipt.hw;

import ru.mipt.hw.demo.A;
import ru.mipt.hw.demo.Student;
import ru.mipt.hw.util.Utils;

public class App {
    public static void main( String[] args ) {
        A proxy = Utils.cache(new Student("Misha"));
        System.out.println(proxy.getName(10));
        System.out.println(proxy.getName("10"));
        System.out.println(proxy.getName(10));
        System.out.println(proxy.getName("10"));
        proxy.setName("Ivan");
        System.out.println(proxy.getName(10));
        System.out.println(proxy.getName("10"));
        System.out.println(proxy.getName("10"));
        System.out.println(proxy.getName(10));


    }
}
