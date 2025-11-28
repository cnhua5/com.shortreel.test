package com.ss.mediakit.medialoader;

import android.util.Log;
import java.util.Locale;

/* loaded from: classes6.dex */
public class AVMDLLog {
    public static final String FORMAT = "<%s>%s";
    public static final int LOG_DEBUG = 1;
    public static final int LOG_ERROR = 6;
    public static final int LOG_INFO = 2;
    public static final int LOG_KILL = 4;
    public static final int LOG_TRACK = 3;
    public static final int LOG_VERBOSE = 0;
    public static final int LOG_WARN = 5;
    public static int LogTurnOn = 112;
    private static final String TAG = "AVMDLLog";
    public static int enableLogOptimization;

    @FunctionalInterface
    public interface LogMessageSupplier {
        String get();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static /* synthetic */ String m13043O000oO000o(String str) {
        return str;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static /* synthetic */ String m13044O00ooO00oo(String str) {
        return str;
    }

    public static void d(String str, final String str2) {
        log(1, str, new LogMessageSupplier() { // from class: com.ss.mediakit.medialoader.oOoOŞoOoO๓Ş
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLLog.m13046oOoOoOoO(str2);
            }
        });
    }

    public static void e(String str, final String str2) {
        log(6, str, new LogMessageSupplier() { // from class: com.ss.mediakit.medialoader.O00ooťO00ooӂť
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLLog.m13043O000oO000o(str2);
            }
        });
    }

    public static void i(String str, LogMessageSupplier logMessageSupplier) {
        log(2, str, logMessageSupplier);
    }

    public static boolean isLogLevelEnabled(int i) {
        return i >= 0 && i <= 6 && ((LogTurnOn >> i) & 1) == 1;
    }

    public static void kill(String str, final String str2) {
        log(4, str, new LogMessageSupplier() { // from class: com.ss.mediakit.medialoader.oOoooĚoOoooюĚ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLLog.m13044O00ooO00oo(str2);
            }
        });
    }

    private static void log(int i, String str, LogMessageSupplier logMessageSupplier) {
        String str2;
        int i2 = enableLogOptimization;
        if (i2 == 0) {
            str2 = logMessageSupplier.get();
        } else if (i2 == 2) {
            return;
        } else {
            str2 = null;
        }
        if (isLogLevelEnabled(i)) {
            if (str2 == null) {
                str2 = logMessageSupplier.get();
            }
            printLog(i, str, str2);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ String m13045oOOoooOOoo(String str) {
        return str;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ String m13046oOoOoOoO(String str) {
        return str;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ String m13047oOooOoOooO(String str) {
        return str;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ String m13048oOooooOooo(String str) {
        return str;
    }

    private static void printLog(int i, String str, String str2) {
        String str3 = String.format(Locale.US, "<%s>%s", str, str2);
        switch (i) {
            case 0:
                Log.v(TAG, str3);
                break;
            case 1:
                Log.d(TAG, str3);
                break;
            case 2:
                Log.i(TAG, str3);
                break;
            case 3:
                Log.i(TAG, "[TRACK] " + str3);
                break;
            case 4:
                Log.wtf(TAG, "[KILL] " + str3);
                break;
            case 5:
                Log.w(TAG, str3);
                break;
            case 6:
                Log.e(TAG, str3);
                break;
            default:
                Log.w(TAG, "[UNKNOWN LEVEL] " + str3);
                break;
        }
    }

    public static void track(String str, final String str2) {
        log(3, str, new LogMessageSupplier() { // from class: com.ss.mediakit.medialoader.O000oŠO000o͗Š
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLLog.m13045oOOoooOOoo(str2);
            }
        });
    }

    public static final void turnOn(int i, int i2) {
        LogTurnOn = (i2 << i) | ((~(1 << i)) & LogTurnOn);
    }

    public static void v(String str, final String str2) {
        log(0, str, new LogMessageSupplier() { // from class: com.ss.mediakit.medialoader.O0O0oŦO0O0oࢼŦ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLLog.m13047oOooOoOooO(str2);
            }
        });
    }

    public static void w(String str, final String str2) {
        log(5, str, new LogMessageSupplier() { // from class: com.ss.mediakit.medialoader.oOOooşoOOooವş
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLLog.m13048oOooooOooo(str2);
            }
        });
    }

    public static void d(String str, LogMessageSupplier logMessageSupplier) {
        log(1, str, logMessageSupplier);
    }

    public static void e(String str, LogMessageSupplier logMessageSupplier) {
        log(6, str, logMessageSupplier);
    }

    public static void kill(String str, LogMessageSupplier logMessageSupplier) {
        log(4, str, logMessageSupplier);
    }

    public static void track(String str, LogMessageSupplier logMessageSupplier) {
        log(3, str, logMessageSupplier);
    }

    public static void v(String str, LogMessageSupplier logMessageSupplier) {
        log(0, str, logMessageSupplier);
    }

    public static void w(String str, LogMessageSupplier logMessageSupplier) {
        log(5, str, logMessageSupplier);
    }
}
