package ru.mipt.hw.handler;

import ru.mipt.hw.annotations.Cache;
import ru.mipt.hw.annotations.Setter;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CustomInvocationHandler <T> implements InvocationHandler {

    private final T inputObject;
    private final Map<MethodKey, Object> cachedMethods;

    public CustomInvocationHandler(T inputObject) {
        this.inputObject = inputObject;
        this.cachedMethods = new HashMap<>();
    }


    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        final MethodKey methodKey = new MethodKey(method, args);

        if (cachedMethods.containsKey(methodKey)) {
            System.out.println("Оригинальны метод не выполняется. Результат взят из кэша.");
            return cachedMethods.get(methodKey);
        }

        Object result = method.invoke(inputObject, args);

        if (method.isAnnotationPresent(Cache.class)) {
            cachedMethods.put(methodKey, result);
        }

        if (method.isAnnotationPresent(Setter.class)) {
            cachedMethods.clear();
        }

        return result;
    }

    private record MethodKey(Method method, Object[] methodArgs) {

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            MethodKey mk = (MethodKey) o;
            return method.equals(mk.method) &&
                    Arrays.equals(methodArgs, mk.methodArgs);
        }

        @Override
        public int hashCode() {
            return 31 * method.hashCode() + Arrays.hashCode(methodArgs);
        }
    }
}
