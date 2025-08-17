package ru.mipt.hw;

import org.junit.Before;
import org.junit.Test;
import ru.mipt.hw.annotations.Cache;
import ru.mipt.hw.annotations.Setter;
import ru.mipt.hw.util.Utils;

import static org.junit.Assert.assertEquals;

public class CustomInvocationHandlerTest {

    public interface TestInterface {
        @Cache
        int cachedMethod(int a);

        @Cache
        String cachedMethodNoArgs();

        int nonCachedMethod();

        @Setter
        void setterMethod();

        @Cache
        int cachedMethodWithObjects(String s1, String s2);
    }

    static class TestImpl implements TestInterface {
        int cachedMethodCalls = 0;
        int cachedMethodNoArgsCalls = 0;
        int nonCachedMethodCalls = 0;
        int setterMethodCalls = 0;
        int cachedMethodWithObjectsCalls = 0;

        @Override
        public int cachedMethod(int a) {
            cachedMethodCalls++;
            return a * 2;
        }

        @Override
        public String cachedMethodNoArgs() {
            cachedMethodNoArgsCalls++;
            return "hello";
        }

        @Override
        public int nonCachedMethod() {
            nonCachedMethodCalls++;
            return 42;
        }

        @Override
        public void setterMethod() {
            setterMethodCalls++;
        }

        @Override
        public int cachedMethodWithObjects(String s1, String s2) {
            cachedMethodWithObjectsCalls++;
            return (s1 + s2).length();
        }
    }

    private TestInterface proxy;
    private TestImpl impl;

    @Before
    public void setUp() {
        impl = new TestImpl();
        proxy = Utils.cache(impl);
    }

    @Test
    public void testCachedMethodSameArgs() {
        int res1 = proxy.cachedMethod(5);
        assertEquals(10, res1);
        assertEquals(1, impl.cachedMethodCalls);

        int res2 = proxy.cachedMethod(5);
        assertEquals(10, res2);
        assertEquals(1, impl.cachedMethodCalls);
    }

    @Test
    public void testCachedMethodDifferentArgs() {
        int res1 = proxy.cachedMethod(5);
        assertEquals(10, res1);
        assertEquals(1, impl.cachedMethodCalls);

        int res2 = proxy.cachedMethod(6);
        assertEquals(12, res2);
        assertEquals(2, impl.cachedMethodCalls);
    }

    @Test
    public void testCachedMethodNoArgs() {
        String res1 = proxy.cachedMethodNoArgs();
        assertEquals("hello", res1);
        assertEquals(1, impl.cachedMethodNoArgsCalls);

        String res2 = proxy.cachedMethodNoArgs();
        assertEquals("hello", res2);
        assertEquals(1, impl.cachedMethodNoArgsCalls);
    }

    @Test
    public void testNonCachedMethod() {
        int res1 = proxy.nonCachedMethod();
        assertEquals(42, res1);
        assertEquals(1, impl.nonCachedMethodCalls);

        int res2 = proxy.nonCachedMethod();
        assertEquals(42, res2);
        assertEquals(2, impl.nonCachedMethodCalls);
    }

    @Test
    public void testSetterClearsCache() {
        int res1 = proxy.cachedMethod(5);
        assertEquals(10, res1);
        assertEquals(1, impl.cachedMethodCalls);

        int res2 = proxy.cachedMethod(5);
        assertEquals(10, res2);
        assertEquals(1, impl.cachedMethodCalls);

        proxy.setterMethod();
        assertEquals(1, impl.setterMethodCalls);

        int res3 = proxy.cachedMethod(5);
        assertEquals(10, res3);
        assertEquals(2, impl.cachedMethodCalls);
    }

    @Test
    public void testCachedMethodWithNullArgs() {
        int res1 = proxy.cachedMethodWithObjects(null, "world");
        assertEquals(9, res1);
        assertEquals(1, impl.cachedMethodWithObjectsCalls);

        int res2 = proxy.cachedMethodWithObjects(null, "world");
        assertEquals(9, res2);
        assertEquals(1, impl.cachedMethodWithObjectsCalls);
    }

    @Test
    public void testCachedMethodWithDifferentObjects() {
        int res1 = proxy.cachedMethodWithObjects("hello", "world");
        assertEquals(10, res1);
        assertEquals(1, impl.cachedMethodWithObjectsCalls);

        int res2 = proxy.cachedMethodWithObjects("hello", "world");
        assertEquals(10, res2);
        assertEquals(1, impl.cachedMethodWithObjectsCalls);

        int res3 = proxy.cachedMethodWithObjects("hello", "universe");
        assertEquals(13, res3);
        assertEquals(2, impl.cachedMethodWithObjectsCalls);
    }
}