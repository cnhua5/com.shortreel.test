package com.bytedance.applog.collector;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.applog.log.LoggerImpl;
import java.util.Collections;
import p186o00o0o00o0.C6210OOo0OOo0;
import p186o00o0o00o0.O0OOoO0OOo;

/* loaded from: classes3.dex */
public class Collector extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.hasExtra("K_DATA")) {
            String[] stringArrayExtra = intent.getStringArrayExtra("K_DATA");
            if (stringArrayExtra == null || stringArrayExtra.length <= 0) {
                LoggerImpl.global().error(Collections.singletonList("Collector"), "Event is null", new Object[0]);
                return;
            } else {
                O0OOoO0OOo.m16353O00ooO00oo(stringArrayExtra);
                return;
            }
        }
        if (intent.hasExtra("K_ADD_CUSTOM_HEADER")) {
            String stringExtra = intent.getStringExtra("K_CUSTOM_HEADER_KEY");
            String stringExtra2 = intent.getStringExtra("K_CUSTOM_HEADER_VALUE");
            String stringExtra3 = intent.getStringExtra("K_APP_ID");
            C6210OOo0OOo0 c6210OOo0OOo0M16359oOooooOooo = O0OOoO0OOo.m16359oOooooOooo(stringExtra3);
            if (c6210OOo0OOo0M16359oOooooOooo != null) {
                c6210OOo0OOo0M16359oOooooOooo.setHeaderInfo(stringExtra, stringExtra2);
                return;
            } else {
                LoggerImpl.global().error(Collections.singletonList("Collector"), "Add custom failed, because find appLogInstance is null, appId: {}, customKey: {}, customValue: {}.", stringExtra3, stringExtra, stringExtra2);
                return;
            }
        }
        if (intent.hasExtra("K_REMOVE_CUSTOM_HEADER")) {
            String stringExtra4 = intent.getStringExtra("K_CUSTOM_HEADER_KEY");
            String stringExtra5 = intent.getStringExtra("K_APP_ID");
            C6210OOo0OOo0 c6210OOo0OOo0M16359oOooooOooo2 = O0OOoO0OOo.m16359oOooooOooo(stringExtra5);
            if (c6210OOo0OOo0M16359oOooooOooo2 != null) {
                c6210OOo0OOo0M16359oOooooOooo2.removeHeaderInfo(stringExtra4);
            } else {
                LoggerImpl.global().error(Collections.singletonList("Collector"), "Remove custom failed, because find appLogInstance is null, appId: {}, customKey: {}.", stringExtra5, stringExtra4);
            }
        }
    }
}
