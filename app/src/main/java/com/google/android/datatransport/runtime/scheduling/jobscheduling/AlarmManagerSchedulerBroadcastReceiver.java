package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import p015O0O0oO0O0o.oOooOoOooO;
import p313ooOOoooOOo.AbstractC6650O0oOoO0oOo;
import p313ooOOoooOOo.OOo0OOo0;

/* loaded from: classes4.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m8243oOooOoOooO() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY)).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        OOo0OOo0.m18854O00ooO00oo(context);
        AbstractC6650O0oOoO0oOo.oOooOoOooO ooooooooooMo18844oOOoooOOoo = AbstractC6650O0oOoO0oOo.m18838oOooOoOooO().mo18847oOooooOooo(queryParameter).mo18844oOOoooOOoo(oOooOoOooO.m113oOooooOooo(iIntValue));
        if (queryParameter2 != null) {
            ooooooooooMo18844oOOoooOOoo.mo18845oOoOoOoO(Base64.decode(queryParameter2, 0));
        }
        OOo0OOo0.m18856oOoOoOoO().m18857O000oO000o().m19340O0o0oO0o0o(ooooooooooMo18844oOOoooOOoo.mo18846oOooOoOooO(), i, new Runnable() { // from class: ooooȏoooo࣢ȏ.oOooOęoOooOၑę
            @Override // java.lang.Runnable
            public final void run() {
                AlarmManagerSchedulerBroadcastReceiver.m8243oOooOoOooO();
            }
        });
    }
}
