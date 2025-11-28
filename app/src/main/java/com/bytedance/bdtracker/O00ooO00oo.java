package com.bytedance.bdtracker;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;

/* renamed from: com.bytedance.bdtracker.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class O00ooO00oo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean f8179oOoOoOoO = false;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static long f8180oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static oOooOoOooO f8181oOooooOooo = oOooOoOooO.UNKNOWN;

    /* renamed from: com.bytedance.bdtracker.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        UNKNOWN(-1),
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5),
        MOBILE_5G(6),
        WIFI_24GHZ(7),
        WIFI_5GHZ(8),
        MOBILE_3G_H(9),
        MOBILE_3G_HP(10);

        public final int a;

        oOooOoOooO(int i) {
            this.a = i;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean m6921oOooOoOooO() {
            return (this == UNKNOWN || this == NONE) ? false : true;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m6917oOOoooOOoo(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isConnected()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static oOooOoOooO m6918oOoOoOoO(Context context, boolean z) {
        if (!f8179oOoOoOoO && context != null) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                intentFilter.addAction("android.net.wifi.STATE_CHANGE");
                context.getApplicationContext().registerReceiver(new h3(), intentFilter);
            } finally {
                try {
                } finally {
                }
            }
        }
        if (f8181oOooooOooo == oOooOoOooO.UNKNOWN) {
            f8181oOooooOooo = m6919oOooOoOooO(context);
        }
        if (z && System.currentTimeMillis() - f8180oOooOoOooO > 2000) {
            f8181oOooooOooo = m6919oOooOoOooO(context);
            f8180oOooOoOooO = System.currentTimeMillis();
        }
        return f8181oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOooOoOooO m6919oOooOoOooO(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return oOooOoOooO.WIFI;
                }
                if (type == 0) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (telephonyManager != null) {
                        int networkType = telephonyManager.getNetworkType();
                        if (networkType != 3) {
                            if (networkType == 20) {
                                return oOooOoOooO.MOBILE_5G;
                            }
                            if (networkType != 5 && networkType != 6) {
                                switch (networkType) {
                                    default:
                                        switch (networkType) {
                                            case 13:
                                                return oOooOoOooO.MOBILE_4G;
                                        }
                                    case 8:
                                    case 9:
                                    case 10:
                                        return oOooOoOooO.MOBILE_3G;
                                }
                            }
                        }
                        return oOooOoOooO.MOBILE_3G;
                    }
                }
                return oOooOoOooO.MOBILE;
            }
            return oOooOoOooO.NONE;
        } catch (Throwable unused) {
            return oOooOoOooO.MOBILE;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m6920oOooooOooo(Context context, boolean z) {
        oOooOoOooO ooooooooooM6918oOoOoOoO = m6918oOoOoOoO(context, z);
        return ooooooooooM6918oOoOoOoO == oOooOoOooO.WIFI ? "wifi" : ooooooooooM6918oOoOoOoO == oOooOoOooO.WIFI_24GHZ ? "wifi24ghz" : ooooooooooM6918oOoOoOoO == oOooOoOooO.WIFI_5GHZ ? "wifi5ghz" : ooooooooooM6918oOoOoOoO == oOooOoOooO.MOBILE_2G ? "2g" : ooooooooooM6918oOoOoOoO == oOooOoOooO.MOBILE_3G ? "3g" : ooooooooooM6918oOoOoOoO == oOooOoOooO.MOBILE_3G_H ? "3gh" : ooooooooooM6918oOoOoOoO == oOooOoOooO.MOBILE_3G_HP ? "3ghp" : ooooooooooM6918oOoOoOoO == oOooOoOooO.MOBILE_4G ? "4g" : ooooooooooM6918oOoOoOoO == oOooOoOooO.MOBILE_5G ? "5g" : ooooooooooM6918oOoOoOoO == oOooOoOooO.MOBILE ? "mobile" : "";
    }
}
