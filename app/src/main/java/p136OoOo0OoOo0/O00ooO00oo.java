package p136OoOo0OoOo0;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import p268oOOooOOo.InterfaceC6524oOooOoOooO;

/* renamed from: OoOo0ɨOoOo0ഌɨ.O00ooťO00ooӂť */
/* loaded from: classes5.dex */
public final class O00ooO00oo {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final O000oO000o f3868oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final InterfaceC6524oOooOoOooO.oOooooOooo f3869oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final AppMeasurementSdk f3870oOooooOooo;

    public O00ooO00oo(AppMeasurementSdk appMeasurementSdk, InterfaceC6524oOooOoOooO.oOooooOooo oooooooooo) {
        this.f3869oOooOoOooO = oooooooooo;
        this.f3870oOooooOooo = appMeasurementSdk;
        O000oO000o o000oO000o = new O000oO000o(this);
        this.f3868oOoOoOoO = o000oO000o;
        appMeasurementSdk.registerOnMeasurementEventListener(o000oO000o);
    }

    /* renamed from: oOooOęoOooOၑę */
    public final /* synthetic */ InterfaceC6524oOooOoOooO.oOooooOooo m3237oOooOoOooO() {
        return this.f3869oOooOoOooO;
    }
}
