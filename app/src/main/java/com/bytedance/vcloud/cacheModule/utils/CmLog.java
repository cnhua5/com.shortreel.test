package com.bytedance.vcloud.cacheModule.utils;

import android.util.Log;
import com.bytedance.vcloud.cacheModule.BuildConfig;
import com.bytedance.vcloud.cacheModule.CacheModuleLoader;
import com.bytedance.vcloud.cacheModule.CalledByNative;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class CmLog {
    private static final String FORMAT = "<%s>%s";
    private static final String PROP_KEY = "debug.cacheModule.log.enable";
    private static final String TAG = "PlaylistCacheModule";
    private static final String VERSION_FORMAT = "[%s]<%s>%s";
    private static AlogCallback sAlogCallback = null;
    private static final Map<LogLevel, Boolean> sLogLevelMap = new HashMap();
    private static volatile boolean sPropLogOpened = false;

    public interface AlogCallback {
        void onLogCallback(LogLevel logLevel, String str, String str2);
    }

    public enum LogLevel {
        V,
        D,
        I,
        W,
        E
    }

    static {
        CacheModuleLoader.loadLibrary();
        initDefaultLogLevel();
        initLogLevelFromProp();
        sAlogCallback = null;
    }

    private static native void _log(int i, String str, String str2);

    private static native void _setAlogJavaFunc(boolean z);

    private static native void _setAlogWriteFunc(long j);

    private static native void _turnLogLevel(int i, boolean z);

    private static LogLevel convertLevel(int i) {
        LogLevel logLevel = LogLevel.V;
        if (i != logLevel.ordinal()) {
            LogLevel logLevel2 = LogLevel.D;
            if (i == logLevel2.ordinal()) {
                return logLevel2;
            }
            LogLevel logLevel3 = LogLevel.I;
            if (i == logLevel3.ordinal()) {
                return logLevel3;
            }
            LogLevel logLevel4 = LogLevel.W;
            if (i == logLevel4.ordinal()) {
                return logLevel4;
            }
            LogLevel logLevel5 = LogLevel.E;
            if (i == logLevel5.ordinal()) {
                return logLevel5;
            }
        }
        return logLevel;
    }

    public static void d(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.D;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), TAG, String.format("<%s>%s", str, str2));
        }
    }

    public static void defaultSystemLog(int i, String str, String str2) {
        if (i == LogLevel.E.ordinal()) {
            Log.e(str, str2);
            return;
        }
        if (i == LogLevel.W.ordinal()) {
            Log.w(str, str2);
            return;
        }
        if (i == LogLevel.I.ordinal()) {
            Log.i(str, str2);
        } else if (i == LogLevel.D.ordinal()) {
            Log.d(str, str2);
        } else if (i == LogLevel.V.ordinal()) {
            Log.v(str, str2);
        }
    }

    public static void e(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.E;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), TAG, String.format(VERSION_FORMAT, BuildConfig.VERSION, str, str2));
        }
    }

    public static void i(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.I;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), TAG, String.format(VERSION_FORMAT, BuildConfig.VERSION, str, str2));
        }
    }

    private static synchronized void initDefaultLogLevel() {
        turnLogLevelInner(LogLevel.W, true);
    }

    private static void initLogLevelFromProp() {
        new Thread(new Runnable() { // from class: com.bytedance.vcloud.cacheModule.utils.CmLog.1
            /* JADX WARN: Removed duplicated region for block: B:55:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:60:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:72:? A[SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() throws java.lang.Throwable {
                /*
                    r10 = this;
                    java.lang.String r0 = "PlaylistCacheModule"
                    r1 = 0
                    java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L92
                    java.lang.String r3 = "getprop debug.cacheModule.log.enable"
                    java.lang.Process r2 = r2.exec(r3)     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L92
                    if (r2 != 0) goto L11
                    goto Lb6
                L11:
                    java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L92
                    java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L92
                    r3.<init>(r2)     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L92
                    java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L88 java.io.IOException -> L8a
                    r2.<init>(r3)     // Catch: java.lang.Throwable -> L88 java.io.IOException -> L8a
                    java.lang.String r1 = "start read prop: debug.cacheModule.log.enable"
                    android.util.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    java.io.StringWriter r1 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    r1.<init>()     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    r4 = 1024(0x400, float:1.435E-42)
                    char[] r4 = new char[r4]     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    r5 = 0
                    r6 = r5
                L2f:
                    int r7 = r2.read(r4)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    r8 = -1
                    if (r7 != r8) goto L37
                    goto L3e
                L37:
                    int r6 = r6 + r7
                    boolean r7 = r2.ready()     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    if (r7 != 0) goto L2f
                L3e:
                    r1.write(r4, r5, r6)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    java.lang.String r4 = "\n"
                    java.lang.String r5 = ""
                    java.lang.String r1 = r1.replaceAll(r4, r5)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    r4.<init>()     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    java.lang.String r5 = "prop debug.cacheModule.log.enable = "
                    r4.append(r5)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    r4.append(r1)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    java.lang.String r5 = " , len :"
                    r4.append(r5)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    r4.append(r6)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    android.util.Log.w(r0, r4)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    java.lang.String r4 = "true"
                    boolean r1 = r4.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    com.bytedance.vcloud.cacheModule.utils.CmLog.access$002(r1)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    boolean r1 = com.bytedance.vcloud.cacheModule.utils.CmLog.access$000()     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    if (r1 == 0) goto L81
                    com.bytedance.vcloud.cacheModule.utils.CmLog.access$100()     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L7f
                    goto L81
                L7c:
                    r0 = move-exception
                    r1 = r2
                    goto Lb7
                L7f:
                    r1 = move-exception
                    goto L96
                L81:
                    r2.close()     // Catch: java.io.IOException -> L84
                L84:
                    r3.close()     // Catch: java.io.IOException -> Lb6
                    goto Lb6
                L88:
                    r0 = move-exception
                    goto Lb7
                L8a:
                    r2 = move-exception
                    r9 = r2
                    r2 = r1
                    r1 = r9
                    goto L96
                L8f:
                    r0 = move-exception
                    r3 = r1
                    goto Lb7
                L92:
                    r2 = move-exception
                    r3 = r1
                    r1 = r2
                    r2 = r3
                L96:
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c
                    r4.<init>()     // Catch: java.lang.Throwable -> L7c
                    java.lang.String r5 = "get prop debug.cacheModule.log.enable exception : "
                    r4.append(r5)     // Catch: java.lang.Throwable -> L7c
                    java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L7c
                    r4.append(r1)     // Catch: java.lang.Throwable -> L7c
                    java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L7c
                    android.util.Log.w(r0, r1)     // Catch: java.lang.Throwable -> L7c
                    if (r2 == 0) goto Lb3
                    r2.close()     // Catch: java.io.IOException -> Lb3
                Lb3:
                    if (r3 == 0) goto Lb6
                    goto L84
                Lb6:
                    return
                Lb7:
                    if (r1 == 0) goto Lbc
                    r1.close()     // Catch: java.io.IOException -> Lbc
                Lbc:
                    if (r3 == 0) goto Lc1
                    r3.close()     // Catch: java.io.IOException -> Lc1
                Lc1:
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.vcloud.cacheModule.utils.CmLog.AnonymousClass1.run():void");
            }
        }).start();
    }

    private static void log(int i, String str, String str2) {
        try {
            _log(i, str, str2);
        } catch (UnsatisfiedLinkError unused) {
            defaultSystemLog(i, str, str2);
        }
    }

    @CalledByNative
    private static void nOnLogCallback(int i, String str, String str2) {
        AlogCallback alogCallback = sAlogCallback;
        if (alogCallback == null) {
            return;
        }
        alogCallback.onLogCallback(convertLevel(i), str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void openAllLogLevel() {
        turnLogLevelInner(LogLevel.V, true);
    }

    public static void setAlogCallback(AlogCallback alogCallback) {
        sAlogCallback = alogCallback;
        if (CacheModuleLoader.inited) {
            try {
                _setAlogJavaFunc(sAlogCallback != null);
            } catch (UnsatisfiedLinkError e) {
                Log.w(TAG, "api-native not match: " + e.getMessage());
            }
        }
    }

    public static void setAlogWriteFunc(long j) {
        if (CacheModuleLoader.inited) {
            try {
                _setAlogWriteFunc(j);
            } catch (UnsatisfiedLinkError e) {
                Log.w(TAG, "api-native not match: " + e.getMessage());
            }
        }
    }

    public static void turnLogLevel(LogLevel logLevel, boolean z) {
        if (sPropLogOpened) {
            return;
        }
        turnLogLevelInner(logLevel, z);
    }

    private static void turnLogLevelInner(LogLevel logLevel, boolean z) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel2 = LogLevel.V;
        boolean z2 = false;
        map.put(logLevel2, Boolean.valueOf(z && logLevel.ordinal() <= logLevel2.ordinal()));
        LogLevel logLevel3 = LogLevel.D;
        map.put(logLevel3, Boolean.valueOf(z && logLevel.ordinal() <= logLevel3.ordinal()));
        LogLevel logLevel4 = LogLevel.I;
        map.put(logLevel4, Boolean.valueOf(z && logLevel.ordinal() <= logLevel4.ordinal()));
        LogLevel logLevel5 = LogLevel.W;
        map.put(logLevel5, Boolean.valueOf(z && logLevel.ordinal() <= logLevel5.ordinal()));
        LogLevel logLevel6 = LogLevel.E;
        if (z && logLevel.ordinal() <= logLevel6.ordinal()) {
            z2 = true;
        }
        map.put(logLevel6, Boolean.valueOf(z2));
        if (CacheModuleLoader.inited) {
            try {
                _turnLogLevel(logLevel.ordinal(), z);
            } catch (UnsatisfiedLinkError e) {
                Log.w(TAG, "api-native not match: " + e.getMessage());
            }
        }
    }

    public static void v(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.V;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), TAG, String.format("<%s>%s", str, str2));
        }
    }

    public static void w(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.W;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), TAG, String.format(VERSION_FORMAT, BuildConfig.VERSION, str, str2));
        }
    }
}
