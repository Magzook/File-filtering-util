package ru.magzook.cft_test.file_filtering.stats;

public interface StatsCollector {
    void onIntRead(String line);

    void onFloatRead(String line);

    void onStringRead(String line);

    void printStats();
}
