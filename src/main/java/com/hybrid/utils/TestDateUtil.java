package com.hybrid.utils;


import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class TestDateUtil {


    private TestDateUtil() {
    }

    private static final ZoneId DEFAULT_ZONE = ZoneId.systemDefault();

    public static String convertFormat(String dateStr, String fromFormat, String toFormat) {
        DateTimeFormatter source = DateTimeFormatter.ofPattern(fromFormat);
        DateTimeFormatter target = DateTimeFormatter.ofPattern(toFormat);
        LocalDateTime dateTime = LocalDateTime.parse(dateStr, source);
        return dateTime.format(target);
    }

    public static String getCurrentDateTime(String format) {
        if (format != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
            return LocalDateTime.now().format(formatter);
        } else
            return LocalDateTime.now().toString();
    }

    public static String addDaysToCurrentDate(int days, String format) {
        Instant newInstant = Instant.now().plus(days, ChronoUnit.DAYS);
        return DateTimeFormatter.ofPattern(format)
                .withZone(DEFAULT_ZONE)
                .format(newInstant);
    }

    public static String subtractDaysToCurrentDate(int days, String format) {
        Instant newInstant = Instant.now().minus(days, ChronoUnit.DAYS);
        return DateTimeFormatter.ofPattern(format)
                .withZone(DEFAULT_ZONE)
                .format(newInstant);
    }

    public static String addTimeTOCurrentDateTime(int hours, int minutes, int seconds, String format) {
        Instant newInstant = Instant.now()
                .plus(hours, ChronoUnit.HOURS)
                .plus(minutes, ChronoUnit.MINUTES)
                .plus(seconds, ChronoUnit.SECONDS);
        return DateTimeFormatter.ofPattern(format)
                .withZone(DEFAULT_ZONE)
                .format(newInstant);
    }

    public static String subtractTimeTOCurrentDateTime(int hours, int minutes, int seconds, String format) {
        Instant newInstant = Instant.now()
                .minus(hours, ChronoUnit.HOURS)
                .minus(minutes, ChronoUnit.MINUTES)
                .minus(seconds, ChronoUnit.SECONDS);
        return DateTimeFormatter.ofPattern(format)
                .withZone(DEFAULT_ZONE)
                .format(newInstant);
    }

    public static long differenceInDays(String startDate, String endDate, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        LocalDate start = LocalDate.parse(startDate, formatter);
        LocalDate end = LocalDate.parse(endDate, formatter);
        return ChronoUnit.DAYS.between(start, end);
    }

    public static long difference(String startDateTime, String endDateTime, String format, ChronoUnit unit) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        LocalDateTime start = LocalDateTime.parse(startDateTime, formatter);
        LocalDateTime end = LocalDateTime.parse(endDateTime, formatter);
        return unit.between(start, end);
    }

    public static Instant toInstant(Date date) {
        return date.toInstant();
    }

    public static Date toDate(Instant instant) {
        return Date.from(instant);
    }

    public static String formatInstant(Instant instant, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format)
                .withZone(DEFAULT_ZONE);
        return formatter.format(instant);
    }

    public static Instant parseToInstant(String dateStr, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format).withZone(DEFAULT_ZONE);
        return LocalDateTime.parse(dateStr, formatter).atZone(DEFAULT_ZONE).toInstant();
    }

    public static String getFutureDateFromNow(int days, String format) {
        return LocalDate.now().plusDays(days)
                .format(DateTimeFormatter.ofPattern(format));
    }

    public static String getPastDateFromNow(int days, String format) {
        return LocalDate.now().minusDays(days)
                .format(DateTimeFormatter.ofPattern(format));
    }

    public static boolean isBefore(String date1, String date2, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        LocalDate d1 = LocalDate.parse(date1, formatter);
        LocalDate d2 = LocalDate.parse(date2, formatter);
        return d1.isBefore(d2);
    }

    public static boolean isAfter(String date1, String date2, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        LocalDate d1 = LocalDate.parse(date1, formatter);
        LocalDate d2 = LocalDate.parse(date2, formatter);
        return d1.isAfter(d2);
    }

    public static long getCurrentEpochMillis() {
        return Instant.now().toEpochMilli();
    }

    public static long getCurrentEpochSeconds() {
        return Instant.now().getEpochSecond();
    }

}
