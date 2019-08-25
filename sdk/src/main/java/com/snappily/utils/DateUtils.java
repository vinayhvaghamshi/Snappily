package com.snappily.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateUtils {
    private static SimpleDateFormat dateFormat;

    public static boolean hasSameDate(String mTodayTimestamp, String mPredayTimestamp) {
        dateFormat = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
        return dateFormat.format(new Date(mTodayTimestamp)).equals(dateFormat.format(new Date(mPredayTimestamp)));
    }

    public static String getCurrentTimestamp() {
        return new Date().toString();
    }

    public static String getYyyyMMdd(String mTodayTimestamp) {
        return dateFormat.format(new Date(mTodayTimestamp));
    }

    public static SimpleDateFormat getdd_MMMMDateFormat() {
//        SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd", Locale.getDefault());
//        return dateFormat.format(timestamp);
        return new SimpleDateFormat("dd MMMM", Locale.getDefault());
    }

    public static SimpleDateFormat getdd_MM_MMHHmmDateFormat() {
        return new SimpleDateFormat("dd MMMM HH:mm", Locale.getDefault());
    }

    public static SimpleDateFormat getHHmmDateFormat() {
        return new SimpleDateFormat("HH:mm", Locale.getDefault());
    }

    public static SimpleDateFormat getyyyyMMddDateFormat() {
        return new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
    }

    public static SimpleDateFormat getyyyyMMddHHmmssDateFormat() {
        return new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault());
    }

    public static SimpleDateFormat getdd_M_yyyy_hhmmssDateFormat() {
        return new SimpleDateFormat("dd-M-yyyy hh:mm:ss", Locale.getDefault());
    }

    //    public static boolean hasSameDate(String millisFirst, String millisSecond) {
//        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
//        return dateFormat.format(millisFirst).equals(dateFormat.format(millisSecond));
//    }
    public static String getCurrentTimeSpan() {
        Date date1 = new Date();
//        Log.d("yyyyMMddHHmmss", date1.getTime() + "");
        return date1.toString();
    }

    public static long getCurrentTime() {
        return new Date().getTime();
    }
}
