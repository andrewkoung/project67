package org.example.quotes.util;

public class PathUtil {

    private PathUtil() {}

    /**
     * Strips a single trailing slash from the path, if present.
     * Returns the path unchanged when it does not end with "/".
     */
    public static String normalizeBase(String basePath) {
        if (basePath != null && basePath.endsWith("/")) {
            return basePath.substring(0, basePath.length() - 1);
        }
        return basePath;
    }
}
