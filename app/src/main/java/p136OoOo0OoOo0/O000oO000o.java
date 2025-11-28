package p136OoOo0OoOo0;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Objects;

/* renamed from: OoOo0ɨOoOo0ഌɨ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O000oO000o implements AppMeasurementSdk.OnEventListener {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final /* synthetic */ O00ooO00oo f3867oOooOoOooO;

    public O000oO000o(O00ooO00oo o00ooO00oo) {
        Objects.requireNonNull(o00ooO00oo);
        this.f3867oOooOoOooO = o00ooO00oo;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjq
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        if (str == null || !AbstractC1276oOooooOooo.m3240oOoOoOoO(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j);
        bundle2.putBundle("params", bundle);
        this.f3867oOooOoOooO.m3237oOooOoOooO().mo18091oOooOoOooO(3, bundle2);
    }
}
