package ru.magzook.cft_test.file_filtering.stats;

import ru.magzook.cft_test.file_filtering.misc.MyProperties;
import ru.magzook.cft_test.file_filtering.util.MathHelper;

import java.math.BigDecimal;
import java.math.BigInteger;

public class FullStatsCollector extends ShortStatsCollector {

    protected BigInteger minInt, maxInt, sumInt;
    protected BigDecimal minFloat, maxFloat, sumFloat;

    protected int minStringLength = Integer.MAX_VALUE;
    protected int maxStringLength = 0;

    @Override
    public void onIntRead(String line) {
        super.onIntRead(line);
        BigInteger bi = new BigInteger(line);
        if (intCount == 1) {
            minInt = bi;
            maxInt = bi;
            sumInt = bi;
        }
        else {
            minInt = bi.min(minInt);
            maxInt = bi.max(maxInt);
            sumInt = sumInt.add(bi);
        }
    }

    @Override
    public void onFloatRead(String line) {
        super.onFloatRead(line);
        BigDecimal bd = new BigDecimal(line).stripTrailingZeros();
        if (floatCount == 1) {
            minFloat = bd;
            maxFloat = bd;
            sumFloat = bd;
        }
        else {
            minFloat = bd.min(minFloat);
            maxFloat = bd.max(maxFloat);
            sumFloat = sumFloat.add(bd);
        }
    }

    @Override
    public void onStringRead(String line) {
        super.onStringRead(line);
        minStringLength = Integer.min(minStringLength, line.length());
        maxStringLength = Integer.max(maxStringLength, line.length());
    }

    @Override
    public void printStats() {
        System.out.println(MyProperties.get("INTEGERS") + ": ");
        printStatAndValue("COUNT", intCount);
        if (intCount > 0) {
            printStatAndValue("MIN", minInt);
            printStatAndValue("MAX", maxInt);
            printStatAndValue("SUM", sumInt);
            printStatAndValue("AVG", MathHelper.averageOfInts(sumInt, intCount));
        }
        System.out.println();

        System.out.println(MyProperties.get("FLOATS") + ": ");
        printStatAndValue("COUNT", floatCount);
        if (floatCount > 0) {
            printStatAndValue("MIN", minFloat);
            printStatAndValue("MAX", maxFloat);
            printStatAndValue("SUM", sumFloat);
            printStatAndValue("AVG", MathHelper.averageOfFloats(sumFloat, floatCount));
        }
        System.out.println();

        System.out.println(MyProperties.get("STRINGS") + ": ");
        printStatAndValue("COUNT", stringCount);
        if (stringCount > 0) {
            printStatAndValue("SHORTEST", minStringLength);
            printStatAndValue("LONGEST", maxStringLength);
        }
    }

    protected void printStatAndValue(String property, Object value) {
        System.out.println(MyProperties.get(property) + ": " + value);
    }
}
