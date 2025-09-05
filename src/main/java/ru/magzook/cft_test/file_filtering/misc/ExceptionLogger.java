package ru.magzook.cft_test.file_filtering.misc;

import java.io.IOException;

public class ExceptionLogger {

    public static void throwMissingValueAfterOption(String option) {
        System.err.println(MyProperties.get("MISSING_VALUE_AFTER_OPTION") + ": " + option);
    }

    public static void throwInputFileNotFound(String path) {
        System.err.println(MyProperties.get("INPUT_FILE_FAIL") + ": " + path);
    }

    public static void throwOutputDirectoryFailedToCreate(String outputDirectory) {
        System.err.println(MyProperties.get("OUTPUT_DIRECTORY_FAIL") + ": " + outputDirectory);
        System.exit(1);
    }

    public static void throwOutputFileFailedToCreateOrOpen(Exception e) {
        System.err.println(MyProperties.get("OUTPUT_FILE_FAIL") + ": " + e.getMessage());
        System.exit(2);
    }

    public static void throwWrite(IOException e) {
        System.err.println(MyProperties.get("IO_FAIL"));
        e.printStackTrace();
        System.exit(3);
    }

    public static void throwResourceClose(IOException e) {
        System.err.println(MyProperties.get("IO_FAIL"));
        e.printStackTrace();
    }
}

