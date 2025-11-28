package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzji;
import p313ooOOoooOOo.OOo0OOo0;
import p314ooOOooOO.C6661oOooOoOooO;
import p317ooOo0ooOo0.C6673oOooooOooo;
import p317ooOo0ooOo0.O0O0oO0O0o;
import p317ooOo0ooOo0.O0OOoO0OOo;
import p317ooOo0ooOo0.oOoOoOoO;

/* loaded from: classes3.dex */
final class zzcn {
    private boolean zza;
    private O0OOoO0OOo zzb;

    public zzcn(Context context) {
        try {
            OOo0OOo0.m18854O00ooO00oo(context);
            this.zzb = OOo0OOo0.m18856oOoOoOoO().m18858O0O0oO0O0o(C6661oOooOoOooO.f18984O0O0oO0O0o).mo18848oOooOoOooO("PLAY_BILLING_LIBRARY", zzji.class, C6673oOooooOooo.m18980oOooooOooo("proto"), new O0O0oO0O0o() { // from class: com.android.billingclient.api.zzcm
                @Override // p317ooOo0ooOo0.O0O0oO0O0o
                public final Object apply(Object obj) {
                    return ((zzji) obj).zzM();
                }
            });
        } catch (Throwable unused) {
            this.zza = true;
        }
    }

    public final void zza(zzji zzjiVar) {
        if (this.zza) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.zzb.mo18851oOooOoOooO(oOoOoOoO.m18973O00ooO00oo(zzjiVar));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingLogger", "logging failed.");
        }
    }
}
