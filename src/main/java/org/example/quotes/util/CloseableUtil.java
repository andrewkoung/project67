package org.example.quotes.util;

public class CloseableUtil {

    private CloseableUtil() {}

    /** Closes the resource, swallowing any exception. */
    public static void closeSilently(AutoCloseable resource) {
        if (resource == null) return;
        try {
            resource.close();
        } catch (Exception ignored) {
        }
    }

    /** If the object implements AutoCloseable, close it silently. */
    public static void closeIfCloseable(Object obj) {
        if (obj instanceof AutoCloseable ac) {
            closeSilently(ac);
        }
    }
}
