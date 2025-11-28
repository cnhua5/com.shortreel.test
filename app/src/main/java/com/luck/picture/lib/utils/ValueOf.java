package com.luck.picture.lib.utils;

import com.thinkup.core.common.n.mo;

/* loaded from: classes6.dex */
public class ValueOf {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T to(Object obj, T t) {
        return obj == 0 ? t : obj;
    }

    public static boolean toBoolean(Object obj) {
        return toBoolean(obj, false);
    }

    public static double toDouble(Object obj) {
        return toDouble(obj, 0);
    }

    public static float toFloat(Object obj, long j) {
        if (obj == null) {
            return j;
        }
        try {
            return Float.parseFloat(obj.toString().trim());
        } catch (Exception unused) {
            return j;
        }
    }

    public static int toInt(Object obj, int i) {
        if (obj != null) {
            try {
                String strTrim = obj.toString().trim();
                return strTrim.contains(mo.on0) ? Integer.parseInt(strTrim.substring(0, strTrim.lastIndexOf(mo.on0))) : Integer.parseInt(strTrim);
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public static long toLong(Object obj, long j) {
        if (obj != null) {
            try {
                String strTrim = obj.toString().trim();
                return strTrim.contains(mo.on0) ? Long.parseLong(strTrim.substring(0, strTrim.lastIndexOf(mo.on0))) : Long.parseLong(strTrim);
            } catch (Exception unused) {
            }
        }
        return j;
    }

    public static String toString(Object obj) {
        try {
            return obj.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean toBoolean(Object obj, boolean z) {
        if (obj == null) {
            return false;
        }
        try {
            return !"false".equals(obj.toString().trim().trim());
        } catch (Exception unused) {
            return z;
        }
    }

    public static double toDouble(Object obj, int i) {
        if (obj == null) {
            return i;
        }
        try {
            return Double.parseDouble(obj.toString().trim());
        } catch (Exception unused) {
            return i;
        }
    }

    public static float toFloat(Object obj) {
        return toFloat(obj, 0L);
    }

    public static int toInt(Object obj) {
        return toInt(obj, 0);
    }

    public static long toLong(Object obj) {
        return toLong(obj, 0L);
    }
}
