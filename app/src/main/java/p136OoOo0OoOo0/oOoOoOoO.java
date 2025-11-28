package p136OoOo0OoOo0;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzjm;
import com.google.common.collect.AbstractC5192Oo0oOOo0oO;
import java.util.Objects;

/* renamed from: OoOo0ɨOoOo0ഌɨ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes5.dex */
public final class oOoOoOoO implements AppMeasurementSdk.OnEventListener {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final /* synthetic */ oOOoooOOoo f3875oOooOoOooO;

    public oOoOoOoO(oOOoooOOoo oooooooooo) {
        Objects.requireNonNull(oooooooooo);
        this.f3875oOooOoOooO = oooooooooo;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjq
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        oOOoooOOoo oooooooooo = this.f3875oOooOoOooO;
        if (oooooooooo.f3873oOooOoOooO.contains(str2)) {
            Bundle bundle2 = new Bundle();
            AbstractC5192Oo0oOOo0oO abstractC5192Oo0oOOo0oO = AbstractC1276oOooooOooo.f3881oOooOoOooO;
            String strZza = zzjm.zza(str2);
            if (strZza != null) {
                str2 = strZza;
            }
            bundle2.putString("events", str2);
            oooooooooo.m3238oOooOoOooO().mo18091oOooOoOooO(2, bundle2);
        }
    }
}
