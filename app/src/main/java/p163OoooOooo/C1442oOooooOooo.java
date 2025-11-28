package p163OoooOooo;

import android.graphics.Bitmap;
import p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p126OoO0OOoO0O.oOOoooOOoo;

/* renamed from: OoooƝOoooैƝ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1442oOooooOooo implements InterfaceC1189oOooOoOooO.InterfaceC0033oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOOoooOOoo f4714oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC1233oOooooOooo f4715oOooooOooo;

    public C1442oOooooOooo(oOOoooOOoo oooooooooo, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        this.f4714oOooOoOooO = oooooooooo;
        this.f4715oOooooOooo = interfaceC1233oOooooOooo;
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO.InterfaceC0033oOooOoOooO
    /* renamed from: O000oŠO000o͗Š */
    public void mo2590O000oO000o(byte[] bArr) {
        InterfaceC1233oOooooOooo interfaceC1233oOooooOooo = this.f4715oOooooOooo;
        if (interfaceC1233oOooooOooo == null) {
            return;
        }
        interfaceC1233oOooooOooo.put(bArr);
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO.InterfaceC0033oOooOoOooO
    /* renamed from: O00ooťO00ooӂť */
    public void mo2591O00ooO00oo(int[] iArr) {
        InterfaceC1233oOooooOooo interfaceC1233oOooooOooo = this.f4715oOooooOooo;
        if (interfaceC1233oOooooOooo == null) {
            return;
        }
        interfaceC1233oOooooOooo.put(iArr);
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO.InterfaceC0033oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public int[] mo2592oOOoooOOoo(int i) {
        InterfaceC1233oOooooOooo interfaceC1233oOooooOooo = this.f4715oOooooOooo;
        return interfaceC1233oOooooOooo == null ? new int[i] : (int[]) interfaceC1233oOooooOooo.mo2864oOoOoOoO(i, int[].class);
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO.InterfaceC0033oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo2593oOoOoOoO(Bitmap bitmap) {
        this.f4714oOooOoOooO.mo2833oOoOoOoO(bitmap);
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO.InterfaceC0033oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public byte[] mo2594oOooOoOooO(int i) {
        InterfaceC1233oOooooOooo interfaceC1233oOooooOooo = this.f4715oOooooOooo;
        return interfaceC1233oOooooOooo == null ? new byte[i] : (byte[]) interfaceC1233oOooooOooo.mo2864oOoOoOoO(i, byte[].class);
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO.InterfaceC0033oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public Bitmap mo2595oOooooOooo(int i, int i2, Bitmap.Config config) {
        return this.f4714oOooOoOooO.mo2831O000oO000o(i, i2, config);
    }
}
