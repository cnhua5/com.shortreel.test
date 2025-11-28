package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class r8 {
    @Nullable
    @SuppressLint({"MissingPermission"})
    public static NetworkInfo a(Context context) {
        ConnectivityManager connectivityManager;
        if (!w8.a(context, com.kuaishou.weapon.p0.g.b) || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return null;
        }
        try {
            return connectivityManager.getActiveNetworkInfo();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a A[Catch: Exception -> 0x007d, TRY_LEAVE, TryCatch #1 {Exception -> 0x007d, blocks: (B:6:0x0012, B:9:0x001d, B:20:0x0043, B:23:0x004a, B:26:0x0056, B:28:0x0062, B:29:0x0067, B:31:0x0073, B:12:0x0025), top: B:39:0x0012 }] */
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(android.content.Context r4, int r5) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L7d
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            boolean r1 = com.kwai.network.a.w8.a(r4, r1)
            if (r1 == 0) goto L7d
            java.lang.String r1 = "phone"
            java.lang.Object r1 = r4.getSystemService(r1)     // Catch: java.lang.Exception -> L7d
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch: java.lang.Exception -> L7d
            if (r1 != 0) goto L1d
            goto L49
        L1d:
            int r2 = android.telephony.SubscriptionManager.getDefaultDataSubscriptionId()     // Catch: java.lang.Exception -> L7d
            r3 = -1
            if (r2 != r3) goto L25
            goto L43
        L25:
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo()     // Catch: java.lang.Exception -> L7d
            int r4 = r4.targetSdkVersion     // Catch: java.lang.Exception -> L7d
            r3 = 29
            if (r4 < r3) goto L32
            if (r0 < r3) goto L32
            goto L43
        L32:
            java.lang.String r4 = "getServiceStateForSubscriber"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L43
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L43
            java.lang.Object r4 = com.kwai.network.a.n8.a(r1, r4, r0)     // Catch: java.lang.Throwable -> L43
            android.telephony.ServiceState r4 = (android.telephony.ServiceState) r4     // Catch: java.lang.Throwable -> L43
            goto L47
        L43:
            android.telephony.ServiceState r4 = r1.getServiceState()     // Catch: java.lang.Exception -> L7d
        L47:
            if (r4 != 0) goto L4a
        L49:
            return r5
        L4a:
            java.lang.String r0 = "EMUI"
            boolean r0 = com.kwai.network.a.f.b(r0)     // Catch: java.lang.Exception -> L7d
            if (r0 == 0) goto L67
            java.lang.String r0 = "com.huawei.android.telephony.ServiceStateEx"
            java.lang.String r1 = "getConfigRadioTechnology"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> L7d
            java.lang.Object r4 = com.kwai.network.a.n8.a(r0, r1, r4)     // Catch: java.lang.Exception -> L7d
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Exception -> L7d
            if (r4 == 0) goto L7d
            int r5 = r4.intValue()     // Catch: java.lang.Exception -> L7d
            goto L7d
        L67:
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Exception -> L7d
            java.lang.String r0 = "nrState=NOT_RESTRICTED"
            boolean r0 = r4.contains(r0)     // Catch: java.lang.Exception -> L7d
            if (r0 != 0) goto L7b
            java.lang.String r0 = "nrState=CONNECTED"
            boolean r4 = r4.contains(r0)     // Catch: java.lang.Exception -> L7d
            if (r4 == 0) goto L7d
        L7b:
            r5 = 20
        L7d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.r8.a(android.content.Context, int):int");
    }
}
