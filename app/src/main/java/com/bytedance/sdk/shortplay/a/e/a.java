package com.bytedance.sdk.shortplay.a.e;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.shortplay.a.e;

/* loaded from: classes4.dex */
public final class a {
    private static int a = -1;
    private static int b = -1;

    /* renamed from: com.bytedance.sdk.shortplay.a.e.a$a, reason: collision with other inner class name */
    public static class C0233a extends BroadcastReceiver {
        private C0233a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            NetworkInfo networkInfo;
            int i;
            if (intent == null || (networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo")) == null || networkInfo.getState() != NetworkInfo.State.CONNECTED) {
                return;
            }
            int unused = a.a = networkInfo.getType();
            if (a.a == 0) {
                int unused2 = a.b = -1;
                switch (networkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        i = 2;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        int unused3 = a.b = 3;
                        return;
                    case 13:
                    case 18:
                        i = 4;
                        break;
                    case 19:
                    default:
                        String subtypeName = networkInfo.getSubtypeName();
                        if (TextUtils.isEmpty(subtypeName)) {
                            return;
                        }
                        if (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) {
                            int unused4 = a.b = 3;
                            return;
                        }
                        return;
                    case 20:
                        i = 5;
                        break;
                }
                int unused5 = a.b = i;
            }
        }

        public /* synthetic */ C0233a(byte b) {
            this();
        }
    }

    public static int a() {
        return b;
    }

    public static int b() {
        return a;
    }

    public static void a(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            C0233a c0233a = new C0233a((byte) 0);
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(c0233a, intentFilter, 4);
            } else {
                context.registerReceiver(c0233a, intentFilter);
            }
        } catch (Exception e) {
            e.a("", e);
        }
    }
}
