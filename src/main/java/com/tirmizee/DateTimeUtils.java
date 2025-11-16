package com.tirmizee;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;

public final class DateTimeUtils {

    private DateTimeUtils() {}

    public static Instant toEndOfDay(Instant instant, ZoneId zone) {
        if (instant == null || zone == null) {
            throw new IllegalArgumentException("instant and zone must be not null");
        }

        LocalDateTime localDateTime = LocalDateTime.ofInstant(instant, zone);
        LocalDateTime endOfDay = localDateTime.toLocalDate().atTime(LocalTime.MAX);
        return endOfDay.atZone(zone).toInstant();
    }
    public static Instant toEndOfDay(Instant instant) {
        return toEndOfDay(instant, ZoneId.systemDefault());
    }

}
