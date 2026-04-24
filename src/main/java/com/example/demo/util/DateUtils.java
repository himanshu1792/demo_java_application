package com.example.demo.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * Legacy date utilities using java.util.Date / SimpleDateFormat / Calendar —
 * whole class should migrate to java.time (LocalDate / LocalDateTime / DateTimeFormatter).
 * SimpleDateFormat is not thread-safe; java.time types are immutable.
 */
public final class DateUtils {

    private static final String PATTERN = "yyyy-MM-dd";

    private DateUtils() {}

    public static Date parse(String input) {
        SimpleDateFormat sdf = new SimpleDateFormat(PATTERN, Locale.US);
        try {
            return sdf.parse(input);
        } catch (ParseException e) {
            throw new IllegalArgumentException("bad date: " + input, e);
        }
    }

    public static String format(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat(PATTERN, Locale.US);
        return sdf.format(date);
    }

    public static Date addDays(Date date, int days) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DAY_OF_MONTH, days);
        return cal.getTime();
    }

    public static int daysBetween(Date a, Date b) {
        long diff = b.getTime() - a.getTime();
        return (int) (diff / (1000L * 60 * 60 * 24));
    }

    public static boolean isWeekend(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        int day = cal.get(Calendar.DAY_OF_WEEK);
        return day == Calendar.SATURDAY || day == Calendar.SUNDAY;
    }
}
