package ru.magzook.cft_test.file_filtering.misc;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriterFactory {
    private static final String OUTPUT_FILENAME_SUFFIX_INT = "integers.txt";
    private static final String OUTPUT_FILENAME_SUFFIX_FLOAT = "floats.txt";
    private static final String OUTPUT_FILENAME_SUFFIX_STRING = "strings.txt";

    private final String outputDirectoryStr, outputFilenamesPrefix;
    private final boolean appendMode;

    private BufferedWriter intWriter, floatWriter, stringWriter;
    private boolean directoryPrepared = false;
    private File outputDirectory;

    public WriterFactory(String outputDirectoryStr, String outputFilenamesPrefix, boolean appendMode) {
        this.outputDirectoryStr = outputDirectoryStr;
        this.outputFilenamesPrefix = outputFilenamesPrefix;
        this.appendMode = appendMode;
    }

    public BufferedWriter getIntWriter() {
        if (intWriter == null) {
            intWriter = createWriter(OUTPUT_FILENAME_SUFFIX_INT);
        }
        return intWriter;
    }

    public BufferedWriter getFloatWriter() {
        if (floatWriter == null) {
            floatWriter = createWriter(OUTPUT_FILENAME_SUFFIX_FLOAT);
        }
        return floatWriter;
    }

    public BufferedWriter getStringWriter() {
        if (stringWriter == null) {
            stringWriter = createWriter(OUTPUT_FILENAME_SUFFIX_STRING);
        }
        return stringWriter;
    }

    private BufferedWriter createWriter(String outputFilenameSuffix) {
        if (!directoryPrepared) {
            prepareOutputDirectory();
            directoryPrepared = true;
        }
        FileWriter fileWriter = null;
        File outputFile = new File(outputDirectory, outputFilenamesPrefix + outputFilenameSuffix);
        try {
            fileWriter = new FileWriter(outputFile, appendMode);
        } catch (IOException e) {
            ExceptionLogger.throwOutputFileFailedToCreateOrOpen(e);
        }
        assert fileWriter != null;
        return new BufferedWriter(fileWriter);
    }

    private void prepareOutputDirectory() {
        outputDirectory = new File(outputDirectoryStr);
        if (outputDirectory.exists()) {
            return;
        }
        boolean created = outputDirectory.mkdirs();
        if (!created) {
            ExceptionLogger.throwOutputDirectoryFailedToCreate(outputDirectoryStr);
        }
    }

    public void closeAll() {
        BufferedWriter[] writers = { intWriter, floatWriter, stringWriter };
        for (var writer : writers) {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    ExceptionLogger.throwResourceClose(e);
                }
            }
        }
    }
}
