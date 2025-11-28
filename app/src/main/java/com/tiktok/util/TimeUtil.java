package com.tiktok.util;

import j$.util.DesugarTimeZone;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes7.dex */
public class TimeUtil {
    private static DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public static String dateStr(int i) {
        Calendar calendar = Calendar.getInstance();
        if (i != 0) {
            calendar.add(5, i);
        }
        return sdf.format(calendar.getTime());
    }

    public static String getISO8601Timestamp(Date date) {
        df.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        return df.format(date);
    }

    public static boolean isNowAfter(String str, int i) {
        return dateStr(-i).equals(str);
    }
}
