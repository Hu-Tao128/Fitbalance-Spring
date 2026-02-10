package com.fitbalance.develop.Utils;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.sql.Date;

public class DateTimeUtils {
    
    private static final ZoneId TIJUANA_ZONE = ZoneId.of("America/Tijuana");
    
    public static ZonedDateTime nowInTijuana() {
        return ZonedDateTime.now(TIJUANA_ZONE);
    }
    
    public static LocalDateTime todayStartInTijuana() {
        return nowInTijuana().toLocalDate().atStartOfDay();
    }
    
    public static LocalDateTime todayEndInTijuana() {
        return nowInTijuana().toLocalDate().atTime(23, 59, 59, 999999999);
    }
    
    public static String getCurrentWeekday() {
        return nowInTijuana().getDayOfWeek().name().toLowerCase();
    }
    
    public static java.sql.Date toDate(LocalDateTime localDateTime) {
        return new java.sql.Date(localDateTime.atZone(TIJUANA_ZONE).toInstant().toEpochMilli());
    }
    
    public static LocalDateTime atStartOfDayInTijuana(LocalDate date) {
        return date.atStartOfDay();
    }
    
    public static LocalDateTime atEndOfDayInTijuana(LocalDate date) {
        return date.atTime(23, 59, 59, 999999999);
    }
    
    public static String formatIsoDate(LocalDateTime dateTime) {
        return dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }
}