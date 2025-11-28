package p147Ooo0OOoo0O;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p127OoO0oOoO0o.OOo0OOo0;

/* renamed from: Ooo0OƗOoo0OઘƗ.OoO0OƌOoO0Oҏƌ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class OoO0OOoO0O implements InterfaceC1193O0OooO0Ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0ooO0oo f4305oOooOoOooO;

    public OoO0OOoO0O(O0ooO0oo o0ooO0oo) {
        this.f4305oOooOoOooO = o0ooO0oo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean m3614O000oO000o(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo2634oOooooOooo(ParcelFileDescriptor parcelFileDescriptor, O0OOoO0OOo o0OOoO0OOo) {
        return m3614O000oO000o(parcelFileDescriptor) && this.f4305oOooOoOooO.m3571O0oOOO0oOO(parcelFileDescriptor);
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public OOo0OOo0 mo2633oOooOoOooO(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        return this.f4305oOooOoOooO.m3567O000oO000o(parcelFileDescriptor, i, i2, o0OOoO0OOo);
    }
}
