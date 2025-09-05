package ru.magzook.cft_test.file_filtering.stats;

import ru.magzook.cft_test.file_filtering.misc.MyProperties;

public class ShortStatsCollector implements StatsCollector {
    protected int intCount, floatCount, stringCount;

    public void onIntRead(String line) {
        intCount++;
    }

    public void onFloatRead(String line) {
        floatCount++;
    }

    public void onStringRead(String line) {
        stringCount++;
    }

    public void printStats() {
        System.out.println(MyProperties.get("INTEGERS") + ": " + intCount);
        System.out.println(MyProperties.get("FLOATS") + ": " + floatCount);
        System.out.println(MyProperties.get("STRINGS") + ": " + stringCount);
    }
}
