package com.thinkup.basead.m;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes7.dex */
public final class on extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        String stringExtra2;
        String action = intent.getAction();
        if (action != null) {
            stringExtra = intent.getStringExtra("receiver_extra_offer_id");
            stringExtra2 = intent.getStringExtra("receiver_extra_click_id");
            switch (action) {
                case "at_offer_action_1":
                    m0.o(context.getApplicationContext()).o(stringExtra, stringExtra2);
                    break;
                case "at_offer_action_2":
                    m0.o(context.getApplicationContext()).m(stringExtra, stringExtra2);
                    break;
                case "at_offer_action_3":
                    m0.o(context.getApplicationContext()).n(stringExtra, stringExtra2);
                    break;
                case "at_offer_action_4":
                    m0.o(context.getApplicationContext()).o0(stringExtra, stringExtra2);
                    break;
            }
        }
    }
}
