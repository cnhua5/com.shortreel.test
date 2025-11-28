package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
public class ggo {
    private static String fxn = null;
    private static String gff = null;
    private static volatile boolean hm = true;
    private static String kg;

    public static class fxn extends com.bytedance.sdk.component.tw.tw {
        public static AtomicBoolean fxn = new AtomicBoolean(false);
        private static final AtomicLong kg = new AtomicLong(0);

        public fxn(String str, int i) {
            super(str, i);
        }

        public static void fxn() {
            if (fxn.get()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = kg;
            if (jCurrentTimeMillis - atomicLong.get() < TTAdConstant.AD_MAX_EVENT_TIME) {
                return;
            }
            atomicLong.set(jCurrentTimeMillis);
            yws.kg((com.bytedance.sdk.component.tw.tw) new fxn("UpdateSimStatusTask", 5));
        }

        @Override // java.lang.Runnable
        public void run() {
            fxn.set(true);
            ggo.rb();
            fxn.set(false);
        }
    }

    public static String fxn() {
        fxn.fxn();
        return fxn;
    }

    public static String gff() {
        fxn.fxn();
        return gff;
    }

    public static String kg() {
        try {
            fxn.fxn();
            if (!hm) {
                StringBuilder sb = new StringBuilder("getMCC");
                sb.append(hm ? "Have SIM card" : "No SIM card, MCC returns null");
                com.bytedance.sdk.component.utils.dx.gff("MCC", sb.toString());
                return null;
            }
            Configuration configuration = com.bytedance.sdk.openadsdk.core.rmu.fxn().getResources().getConfiguration();
            int i = configuration.mcc;
            String strValueOf = i != 0 ? String.valueOf(i) : kg;
            com.bytedance.sdk.component.utils.dx.gff("MCC", "config=" + configuration.mcc + ",sMCC=" + kg);
            return strValueOf;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("SimUtils", th.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void rb() {
        String simOperatorName;
        String simOperator;
        String strSubstring;
        if (com.bytedance.sdk.openadsdk.core.rmu.fxn() == null) {
            return;
        }
        hm = true;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) com.bytedance.sdk.openadsdk.core.rmu.fxn().getSystemService("phone");
            try {
                int simState = telephonyManager.getSimState();
                if (simState == 0 || simState == 1) {
                    hm = false;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff("SimUtils", th.getMessage());
            }
            String str = null;
            try {
                simOperatorName = telephonyManager.getSimOperatorName();
            } catch (Throwable unused) {
                simOperatorName = null;
            }
            try {
                simOperator = telephonyManager.getNetworkOperator();
            } catch (Throwable unused2) {
                simOperator = null;
            }
            if (simOperator == null || simOperator.length() < 5) {
                try {
                    simOperator = telephonyManager.getSimOperator();
                } catch (Throwable unused3) {
                }
            }
            if (TextUtils.isEmpty(simOperator) || simOperator.length() <= 4) {
                strSubstring = null;
            } else {
                String strSubstring2 = simOperator.substring(0, 3);
                strSubstring = simOperator.substring(3);
                str = strSubstring2;
            }
            if (!TextUtils.isEmpty(simOperatorName)) {
                fxn = simOperatorName;
            }
            if (!TextUtils.isEmpty(str)) {
                kg = str;
            }
            if (TextUtils.isEmpty(strSubstring)) {
                return;
            }
            gff = strSubstring;
        } catch (Throwable unused4) {
        }
    }
}
