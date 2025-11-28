package com.thinkup.expressad.videocommon.m;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* loaded from: classes7.dex */
public final class mo extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                    n.o().m();
                } else if (activeNetworkInfo.getType() == 1) {
                    n.o().o(true);
                } else if (activeNetworkInfo.getType() == 0) {
                    n.o().n();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
