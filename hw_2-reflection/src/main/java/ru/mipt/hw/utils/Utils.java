package ru.mipt.hw.utils;

import net.bytebuddy.ByteBuddy;
import net.bytebuddy.implementation.MethodDelegation;
import net.bytebuddy.matcher.ElementMatchers;
import ru.mipt.hw.interceptor.MyInterceptor;

public class Utils {

    public static <T> T cache(T inputObject) throws InstantiationException, IllegalAccessException {
       MyInterceptor<T> myInterceptor = new MyInterceptor<>(inputObject);

       return (T) new ByteBuddy()
                .subclass(inputObject.getClass())
                .method(ElementMatchers.not(ElementMatchers.isDeclaredBy(Object.class)))
                .intercept(MethodDelegation.to(myInterceptor))
                .make()
                .load(ClassLoader.getSystemClassLoader())
                .getLoaded()
                .newInstance();
    }
}
