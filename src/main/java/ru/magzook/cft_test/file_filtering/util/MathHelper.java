package ru.magzook.cft_test.file_filtering.util;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;

public class MathHelper {

    public static String averageOfInts(BigInteger sum, int count) {
        return new BigDecimal(sum)
                .divide(new BigDecimal(count), 2, RoundingMode.HALF_UP)
                .stripTrailingZeros()
                .toPlainString();
    }

    public static String averageOfFloats(BigDecimal sum, int count) {
        return sum
                .divide(new BigDecimal(count), new MathContext(20))
                .stripTrailingZeros()
                .toString();
    }
}
