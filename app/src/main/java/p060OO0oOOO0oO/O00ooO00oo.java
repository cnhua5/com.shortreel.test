package p060OO0oOOO0oO;

import kotlin.UByte;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OO0oOȶOO0oOګȶ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f1596oOooOoOooO = new C6454Oo0oOOo0oO(8);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f1597oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long m1254oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        int i = 0;
        interfaceC1313O0o0OO0o0O.peekFully(this.f1596oOooOoOooO.m17486O000oO000o(), 0, 1);
        int i2 = this.f1596oOooOoOooO.m17486O000oO000o()[0] & UByte.MAX_VALUE;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        interfaceC1313O0o0OO0o0O.peekFully(this.f1596oOooOoOooO.m17486O000oO000o(), 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f1596oOooOoOooO.m17486O000oO000o()[i] & UByte.MAX_VALUE) + (i5 << 8);
        }
        this.f1597oOooooOooo += i4 + 1;
        return i5;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m1255oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        long length = interfaceC1313O0o0OO0o0O.getLength();
        long j = 1024;
        if (length != -1 && length <= 1024) {
            j = length;
        }
        int i = (int) j;
        interfaceC1313O0o0OO0o0O.peekFully(this.f1596oOooOoOooO.m17486O000oO000o(), 0, 4);
        long jM17517Ooo0OOoo0O = this.f1596oOooOoOooO.m17517Ooo0OOoo0O();
        this.f1597oOooooOooo = 4;
        while (jM17517Ooo0OOoo0O != 440786851) {
            int i2 = this.f1597oOooooOooo + 1;
            this.f1597oOooooOooo = i2;
            if (i2 == i) {
                return false;
            }
            interfaceC1313O0o0OO0o0O.peekFully(this.f1596oOooOoOooO.m17486O000oO000o(), 0, 1);
            jM17517Ooo0OOoo0O = ((jM17517Ooo0OOoo0O << 8) & (-256)) | (this.f1596oOooOoOooO.m17486O000oO000o()[0] & UByte.MAX_VALUE);
        }
        long jM1254oOooOoOooO = m1254oOooOoOooO(interfaceC1313O0o0OO0o0O);
        long j2 = this.f1597oOooooOooo;
        if (jM1254oOooOoOooO != Long.MIN_VALUE && (length == -1 || j2 + jM1254oOooOoOooO < length)) {
            while (true) {
                int i3 = this.f1597oOooooOooo;
                long j3 = j2 + jM1254oOooOoOooO;
                if (i3 < j3) {
                    if (m1254oOooOoOooO(interfaceC1313O0o0OO0o0O) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jM1254oOooOoOooO2 = m1254oOooOoOooO(interfaceC1313O0o0OO0o0O);
                    if (jM1254oOooOoOooO2 < 0 || jM1254oOooOoOooO2 > 2147483647L) {
                        break;
                    }
                    if (jM1254oOooOoOooO2 != 0) {
                        int i4 = (int) jM1254oOooOoOooO2;
                        interfaceC1313O0o0OO0o0O.advancePeekPosition(i4);
                        this.f1597oOooooOooo += i4;
                    }
                } else if (i3 == j3) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
