package com.thinkup.basead.exoplayer.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PowerManager;
import com.thinkup.basead.exoplayer.mn.m00;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes7.dex */
public final class o {
    public static final int m = 1;
    private static final int m0 = 7;
    private static final String[] mm = null;
    private static final String mo = "Requirements";
    public static final int n = 2;
    public static final int o = 0;
    public static final int o0 = 3;
    private static final int om = 8;
    private static final int on = 16;
    public static final int oo = 4;
    private final int mn;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.thinkup.basead.exoplayer.scheduler.o$o, reason: collision with other inner class name */
    public @interface InterfaceC0483o {
    }

    private o(int i, boolean z, boolean z2) {
        this(i | (z ? 16 : 0) | (z2 ? 8 : 0));
    }

    private static void oo() {
    }

    public final boolean m() {
        return (this.mn & 16) != 0;
    }

    public final boolean n() {
        return (this.mn & 8) != 0;
    }

    public final int o() {
        return this.mn & 7;
    }

    public final int o0() {
        return this.mn;
    }

    public final String toString() {
        return super.toString();
    }

    public o(int i) {
        this.mn = i;
    }

    private boolean m(Context context) {
        int i;
        boolean zIsActiveNetworkMetered;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        int i2 = this.mn & 7;
        if (i2 == 0) {
            return true;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected() || ((i = m00.o) >= 23 && ((activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(16)))) {
            return false;
        }
        if (i2 == 1) {
            return true;
        }
        if (i2 == 3) {
            return !activeNetworkInfo.isRoaming();
        }
        if (i >= 16) {
            zIsActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
        } else {
            int type = activeNetworkInfo.getType();
            zIsActiveNetworkMetered = (type == 1 || type == 7 || type == 9) ? false : true;
        }
        if (i2 == 2) {
            return !zIsActiveNetworkMetered;
        }
        if (i2 == 4) {
            return zIsActiveNetworkMetered;
        }
        throw new IllegalStateException();
    }

    private boolean n(Context context) {
        if (!m()) {
            return true;
        }
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    private static boolean o(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        if (m00.o < 23) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(16)) ? false : true;
    }

    private boolean o0(Context context) {
        if (!n()) {
            return true;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        int i = m00.o;
        return i >= 23 ? !powerManager.isDeviceIdleMode() : i >= 20 ? !powerManager.isInteractive() : !powerManager.isScreenOn();
    }

    private static boolean o(ConnectivityManager connectivityManager, NetworkInfo networkInfo) {
        if (m00.o >= 16) {
            return connectivityManager.isActiveNetworkMetered();
        }
        int type = networkInfo.getType();
        return (type == 1 || type == 7 || type == 9) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ca A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean o(android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.scheduler.o.o(android.content.Context):boolean");
    }
}
