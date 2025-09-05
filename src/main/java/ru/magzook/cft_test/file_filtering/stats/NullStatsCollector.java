package ru.magzook.cft_test.file_filtering.stats;

/**
 * Placeholder class used when Stats Collector is not specified. Does nothing itself but prevents NullPointerException
 */
public class NullStatsCollector implements StatsCollector {

    @Override
    public void onIntRead(String line) {}

    @Override
    public void onFloatRead(String line) {}

    @Override
    public void onStringRead(String line) {}

    @Override
    public void printStats() {}
}
