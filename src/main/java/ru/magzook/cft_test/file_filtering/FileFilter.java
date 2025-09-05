package ru.magzook.cft_test.file_filtering;

import ru.magzook.cft_test.file_filtering.misc.ExceptionLogger;
import ru.magzook.cft_test.file_filtering.misc.WriterFactory;
import ru.magzook.cft_test.file_filtering.stats.FullStatsCollector;
import ru.magzook.cft_test.file_filtering.stats.StatsCollector;
import ru.magzook.cft_test.file_filtering.stats.NullStatsCollector;
import ru.magzook.cft_test.file_filtering.stats.ShortStatsCollector;
import ru.magzook.cft_test.file_filtering.util.DatatypeMatcher;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileFilter {
    private List<String> inputFilesPaths;
    private WriterFactory writerFactory;
    private StatsCollector statsCollector;

    public void run(String[] args) {
        parseArgs(args);
        processFiles();
        finish();
    }

    private void parseArgs(String[] args) {
        String outputFilesDirectory = System.getProperty("user.dir");
        String outputFilenamesPrefix = "";
        boolean appendMode = false;
        inputFilesPaths = new ArrayList<>();
        statsCollector = new NullStatsCollector();

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            try {
                switch (arg) {
                    case "-o" -> outputFilesDirectory = args[++i];
                    case "-p" -> outputFilenamesPrefix = args[++i];
                    case "-a" -> appendMode = true;
                    case "-s" -> statsCollector = new ShortStatsCollector();
                    case "-f" -> statsCollector = new FullStatsCollector();
                    default -> inputFilesPaths.add(arg);
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                ExceptionLogger.throwMissingValueAfterOption(arg);
            }
        }

        writerFactory = new WriterFactory(
                outputFilesDirectory,
                outputFilenamesPrefix,
                appendMode
        );
    }

    private void processFiles() {
        for (String inputFilePath : inputFilesPaths) {
            processFile(inputFilePath);
        }
    }

    private void processFile(String inputFilePath) {
        File inputFile = new File(inputFilePath);
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))
        ) {
            String line;
            BufferedWriter writer;
            while ((line = reader.readLine()) != null) {
                if (DatatypeMatcher.isInteger(line)) {
                    statsCollector.onIntRead(line);
                    writer = writerFactory.getIntWriter();
                }
                else if (DatatypeMatcher.isFloat(line)) {
                    statsCollector.onFloatRead(line);
                    writer = writerFactory.getFloatWriter();
                }
                else {
                    statsCollector.onStringRead(line);
                    writer = writerFactory.getStringWriter();
                }
                try {
                    writer.write(line);
                    writer.newLine();
                } catch (IOException e) {
                    ExceptionLogger.throwWrite(e);
                }
            }
        } catch (FileNotFoundException e) {
            ExceptionLogger.throwInputFileNotFound(inputFilePath);
        } catch (IOException e) {
            ExceptionLogger.throwResourceClose(e);
        }
    }

    private void finish() {
        statsCollector.printStats();
        writerFactory.closeAll();
    }
}
