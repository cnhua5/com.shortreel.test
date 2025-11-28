package p140OoOoOoOo;

import p048O0oO0o.AbstractC1027oOooooOooo;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OoOoȮOoOoՏȮ.OoO0oƋOoO0oǯƋ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1324OoO0oOoO0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f4107O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f4108O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f4109O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long f4110oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f4111oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final byte[] f4112oOooOoOooO = new byte[10];

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f4113oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m3440oOOoooOOoo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        if (this.f4113oOooooOooo) {
            return;
        }
        interfaceC1313O0o0OO0o0O.peekFully(this.f4112oOooOoOooO, 0, 10);
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        if (AbstractC1027oOooooOooo.m1066O0OooO0Ooo(this.f4112oOooOoOooO) == 0) {
            return;
        }
        this.f4113oOooooOooo = true;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m3441oOoOoOoO(InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0, long j, int i, int i2, int i3, InterfaceC1325OoO0OoO0.oOooOoOooO oooooooooo) {
        AbstractC6466oOooOoOooO.m17696O0OOoO0OOo(this.f4109O0O0oO0O0o <= i2 + i3, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f4113oOooooOooo) {
            int i4 = this.f4111oOoOoOoO;
            int i5 = i4 + 1;
            this.f4111oOoOoOoO = i5;
            if (i4 == 0) {
                this.f4110oOOoooOOoo = j;
                this.f4107O000oO000o = i;
                this.f4108O00ooO00oo = 0;
            }
            this.f4108O00ooO00oo += i2;
            this.f4109O0O0oO0O0o = i3;
            if (i5 >= 16) {
                m3442oOooOoOooO(interfaceC1325OoO0OoO0, oooooooooo);
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m3442oOooOoOooO(InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0, InterfaceC1325OoO0OoO0.oOooOoOooO oooooooooo) {
        if (this.f4111oOoOoOoO > 0) {
            interfaceC1325OoO0OoO0.mo3390oOOoooOOoo(this.f4110oOOoooOOoo, this.f4107O000oO000o, this.f4108O00ooO00oo, this.f4109O0O0oO0O0o, oooooooooo);
            this.f4111oOoOoOoO = 0;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m3443oOooooOooo() {
        this.f4113oOooooOooo = false;
        this.f4111oOoOoOoO = 0;
    }
}
