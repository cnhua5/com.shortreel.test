package p140OoOoOoOo;

import com.google.android.exoplayer2.metadata.Metadata;
import java.io.EOFException;
import p076OOOoOOOo.C1095oOooooOooo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OoOoȮOoOoՏȮ.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Oo00oOo00o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f4090oOooOoOooO = new C6454Oo0oOOo0oO(10);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Metadata m3434oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1095oOooooOooo.oOooOoOooO oooooooooo) throws Throwable {
        Metadata metadataM1599O000oO000o = null;
        int i = 0;
        while (true) {
            try {
                interfaceC1313O0o0OO0o0O.peekFully(this.f4090oOooOoOooO.m17486O000oO000o(), 0, 10);
                this.f4090oOooOoOooO.m17528o00O0o00O0(0);
                if (this.f4090oOooOoOooO.m17518Ooo0oOoo0o() != 4801587) {
                    break;
                }
                this.f4090oOooOoOooO.m17530o00Oo00O(3);
                int iM17513OoOoOOoOoO = this.f4090oOooOoOooO.m17513OoOoOOoOoO();
                int i2 = iM17513OoOoOOoOoO + 10;
                if (metadataM1599O000oO000o == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f4090oOooOoOooO.m17486O000oO000o(), 0, bArr, 0, 10);
                    interfaceC1313O0o0OO0o0O.peekFully(bArr, 10, iM17513OoOoOOoOoO);
                    metadataM1599O000oO000o = new C1095oOooooOooo(oooooooooo).m1599O000oO000o(bArr, i2);
                } else {
                    interfaceC1313O0o0OO0o0O.advancePeekPosition(iM17513OoOoOOoOoO);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        interfaceC1313O0o0OO0o0O.advancePeekPosition(i);
        return metadataM1599O000oO000o;
    }
}
