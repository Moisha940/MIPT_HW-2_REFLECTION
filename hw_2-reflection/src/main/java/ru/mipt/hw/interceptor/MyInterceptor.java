package ru.mipt.hw.interceptor;

import net.bytebuddy.implementation.bind.annotation.AllArguments;
import net.bytebuddy.implementation.bind.annotation.Origin;
import net.bytebuddy.implementation.bind.annotation.RuntimeType;
import ru.mipt.hw.annotations.Cache;
import ru.mipt.hw.annotations.Setter;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MyInterceptor<T> {

    private final T inputObject;
    private final Map<MethodKey, Object> cachedMethods;

    public MyInterceptor(T inputObject) {
        this.inputObject = inputObject;
        this.cachedMethods = new HashMap<>();
    }

    @RuntimeType
    public Object intercept(@AllArguments Object[] args,
                            @Origin Method method) throws Exception {

        final MethodKey methodKey = new MethodKey(method, args);

        if (cachedMethods.containsKey(methodKey)) {
            System.out.println("Оригинальны метод не выполняется. Результат взят из кэша.");
            return cachedMethods.get(methodKey);
        }

        Object result = method.invoke(inputObject, args);

        if (hasAnnotation(method, Cache.class)) {
            cachedMethods.put(methodKey, result);
        }

        if (hasAnnotation(method, Setter.class)) {
            cachedMethods.clear();
        }
        return result;
    }


    private boolean hasAnnotation(Method method, Class<? extends Annotation> annotation) {
        if (method.isAnnotationPresent(annotation)) {
            return true;
        }

        Class<?> clazz = inputObject.getClass();
        while (clazz != Object.class) {
            if (hasAnnotationInInterfaces(method, clazz, annotation)) {
                return true;
            }
            clazz = clazz.getSuperclass();
        }
        return false;
    }

    private boolean hasAnnotationInInterfaces(Method method, Class<?> clazz, Class<? extends Annotation> annotation) {
        if (clazz == null || clazz == Object.class) {
            return false;
        }

        for (Class<?> interfaze : clazz.getInterfaces()) {
            try {
                Method ifaceMethod = interfaze.getMethod(method.getName(), method.getParameterTypes());
                if (ifaceMethod.isAnnotationPresent(annotation)) {
                    return true;
                }
                if (hasAnnotationInInterfaces(ifaceMethod, interfaze, annotation)) {
                    return true;
                }
            } catch (NoSuchMethodException e) {
            }
        }
        return false;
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
