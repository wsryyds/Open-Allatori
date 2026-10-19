package com.allatori.util;
import java.util.Date;

public abstract class TimestampedRandomGenerator extends RandomGenerator {
    public static long convertDateToValue(Date date) {
        return date.getTime();
    }

    public static long currentTimeMillis() {
        return convertDateToValue(new Date());
    }
}
