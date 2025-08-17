package ru.mipt.hw.demo;

import ru.mipt.hw.annotations.Cache;
import ru.mipt.hw.annotations.Setter;

public interface A {
    @Setter
    void setName(String name);
    @Cache
    String getName(Integer a);
    @Cache
    String getName(String a);
}
