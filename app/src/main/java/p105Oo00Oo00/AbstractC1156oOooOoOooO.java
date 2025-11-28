package p105Oo00Oo00;

import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;

/* renamed from: Oo00ΝOo00॔Ν.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC1156oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final DataSetObservable f2789oOooOoOooO = new DataSetObservable();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m2214O000oO000o() {
        this.f2789oOooOoOooO.notifyChanged();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m2215O00ooO00oo(DataSetObserver dataSetObserver) {
        this.f2789oOooOoOooO.registerObserver(dataSetObserver);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m2216O0O0oO0O0o(DataSetObserver dataSetObserver) {
        this.f2789oOooOoOooO.unregisterObserver(dataSetObserver);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public float m2217oOOoooOOoo(Context context, int i) {
        return 1.0f;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public abstract oOOoooOOoo mo2218oOoOoOoO(Context context, int i);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public abstract int mo2219oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public abstract oOoOoOoO mo2220oOooooOooo(Context context);
}
