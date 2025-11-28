package com.tramini.plugin.o;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

/* loaded from: classes7.dex */
public class n extends BroadcastReceiver {
    public static final String o = "n";

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        try {
            String stringExtra = intent.getStringExtra(intent.getAction());
            String stringExtra2 = intent.getStringExtra("data");
            String[] stringArrayExtra = intent.getStringArrayExtra("denied");
            int intExtra = intent.getIntExtra("tksw", 1);
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
                com.tramini.plugin.o.m0.m.o.o().o(new Runnable() { // from class: com.tramini.plugin.o.n.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.tramini.plugin.o.n.n nVarO = com.tramini.plugin.o.n.n.o(context);
                        try {
                            nVarO.m().execSQL("DROP TABLE IF EXISTS 'il'");
                            nVarO.m().execSQL("DROP TABLE IF EXISTS 'il_all'");
                        } catch (Throwable unused) {
                        }
                    }
                });
                com.tramini.plugin.o.m.n.o().o(stringArrayExtra);
                com.tramini.plugin.o.m.n.o().m(stringExtra);
                com.tramini.plugin.o.m.n.o().n(stringExtra2);
                com.tramini.plugin.o.m.n.o().o(intExtra);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
