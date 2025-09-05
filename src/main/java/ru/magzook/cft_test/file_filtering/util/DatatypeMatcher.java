package ru.magzook.cft_test.file_filtering.util;


import java.util.regex.Pattern;

public class DatatypeMatcher {

    private static final Pattern intPattern = Pattern.compile("[-+]?\\d+");
    private static final Pattern floatPattern = Pattern.compile(
            "[-+]?" +
            "(" +
                    "(((\\d+\\.\\d+)|(\\d+\\.)|(\\.\\d+))([Ee][-+]?\\d+)?)" +
                    "|" +
                    "(\\d+[Ee][-+]?\\d+)" +
            ")"
    );

    public static boolean isInteger(String input) {
        return intPattern.matcher(input).matches();
    }

    public static boolean isFloat(String input) {
        return floatPattern.matcher(input).matches();
    }
}
