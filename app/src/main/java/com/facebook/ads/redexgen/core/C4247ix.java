package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.ix */
/* loaded from: assets/audience_network.dex */
public final class C4247ix implements InterfaceC29284w {
    public static String[] A08 = {"FmqEYLEjOBovlIuvu7xTusZ6GIuR3pge", "QeU0DUuOAkxor0HSqOzEAO6P6r4bp110", "WNDsEfwHyCZVTn6rYNycLV5FNYvDeUGR", "", "9kl6sBOZXnbWpCxdvxnR8wYz13jzyZGc", "QdIGCZBZzwjOBdbigrYBFiKU6cV", "ZYM92CzuhlmQLmzBChoRToTytAMTrYW0", "W1yocJmlBB3ILJesLtmFt5l7ilHzoTT3"};
    public int A00;
    public int A01;
    public InterfaceC29254t A02;
    public InterfaceC29284w A04;
    public InterfaceC3344Ln A05;
    public boolean A07;
    public InterfaceC29284w A03 = new C4525nh();
    public InterfaceC3353Lw A06 = InterfaceC3353Lw.A00;

    @Override // com.facebook.ads.redexgen.core.InterfaceC29284w
    /* renamed from: A00 */
    public final C7S A5A() {
        return A01(this.A04 != null ? this.A04.A5A() : null, this.A00, this.A01);
    }

    private C7S A01(InterfaceC4529nl interfaceC4529nl, int i, int i2) {
        C4248iy c4248iyA59;
        InterfaceC3344Ln interfaceC3344Ln = (InterfaceC3344Ln) C3M.A01(this.A05);
        if (this.A07 || interfaceC4529nl == null) {
            c4248iyA59 = null;
        } else if (this.A02 != null) {
            InterfaceC29254t interfaceC29254t = this.A02;
            String[] strArr = A08;
            if (strArr[6].charAt(29) == strArr[7].charAt(29)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "BsDku37cs2h0edzjFuAGMntAOCTwp5qB";
            strArr2[1] = "0s0KxP1bBIf3QxkhX8XEl0TpXhOFUtvY";
            c4248iyA59 = interfaceC29254t.A59();
        } else {
            c4248iyA59 = new C4249iz().A00(interfaceC3344Ln).A59();
        }
        return new C7S(interfaceC3344Ln, interfaceC4529nl, this.A03.A5A(), c4248iyA59, this.A06, i, null, i2, null);
    }

    public final AnonymousClass31 A02() {
        return null;
    }

    public final C4247ix A03(int i) {
        this.A00 = i;
        return this;
    }

    public final C4247ix A04(InterfaceC29284w interfaceC29284w) {
        this.A03 = interfaceC29284w;
        return this;
    }

    public final C4247ix A05(InterfaceC29284w interfaceC29284w) {
        this.A04 = interfaceC29284w;
        return this;
    }

    public final C4247ix A06(InterfaceC3344Ln interfaceC3344Ln) {
        this.A05 = interfaceC3344Ln;
        return this;
    }

    public final C7S A07() {
        return A01(this.A04 != null ? this.A04.A5A() : null, this.A00 | 1, -1000);
    }
}
