package com.bytedance.vodsetting;

/* loaded from: classes4.dex */
class Log {
    private static final String FORMAT = "<%s> %s";
    private static final String TAG = "VodSettings";
    private static boolean debugSwitch = false;

    public static final void e(String str, String str2) {
        if (debugSwitch) {
            android.util.Log.e(TAG, String.format(FORMAT, str, str2));
        }
    }

    public static void setDebugSwitch(boolean z) {
        debugSwitch = z;
    }

    public static final void v(String str, String str2) {
        if (debugSwitch) {
            android.util.Log.i(TAG, String.format(FORMAT, str, str2));
        }
    }
}
