package p136OoOo0OoOo0;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashSet;
import java.util.Set;
import p268oOOooOOo.InterfaceC6524oOooOoOooO;

/* renamed from: OoOo0ɨOoOo0ഌɨ.oOOooşoOOooವş */
/* loaded from: classes5.dex */
public final class oOOoooOOoo {

    /* renamed from: oOOooşoOOooವş */
    public final oOoOoOoO f3871oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final AppMeasurementSdk f3872oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Set f3873oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final InterfaceC6524oOooOoOooO.oOooooOooo f3874oOooooOooo;

    public oOOoooOOoo(AppMeasurementSdk appMeasurementSdk, InterfaceC6524oOooOoOooO.oOooooOooo oooooooooo) {
        this.f3874oOooooOooo = oooooooooo;
        this.f3872oOoOoOoO = appMeasurementSdk;
        oOoOoOoO oooooooo = new oOoOoOoO(this);
        this.f3871oOOoooOOoo = oooooooo;
        appMeasurementSdk.registerOnMeasurementEventListener(oooooooo);
        this.f3873oOooOoOooO = new HashSet();
    }

    /* renamed from: oOooOęoOooOၑę */
    public final /* synthetic */ InterfaceC6524oOooOoOooO.oOooooOooo m3238oOooOoOooO() {
        return this.f3874oOooooOooo;
    }
}
