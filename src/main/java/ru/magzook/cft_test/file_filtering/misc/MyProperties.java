package ru.magzook.cft_test.file_filtering.misc;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/**
 * Custom Properties class. Reads a file line-by-line, treating '=' as a delimiter
 */
public class MyProperties {
    private static final Map<String, String> propertyMap = new HashMap<>();
    static {
        try (InputStream is = MyProperties.class.getResourceAsStream("/file_filtering/messages_for_user_ru.txt");
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {

            String line;
            while ((line = br.readLine()) != null) {
                StringTokenizer st = new StringTokenizer(line, "=");
                propertyMap.put(st.nextToken(), st.nextToken());
            }

        } catch (IOException e) {
            System.err.println("Internal error: failed to read the configuration file");
            throw new RuntimeException(e);
        }
    }

    public static String get(String key) {
        String property = propertyMap.get(key);
        if (property == null) {
            System.err.println("Internal error: could not find property: " + key);
            return "??????";
        }
        return property;
    }
}
