package com.facebook.ads.redexgen.core;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class F4 extends QC<C3171Ev> {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public AbstractC3647Xm A04;
    public InterfaceC3648Xn A05;
    public String A06;
    public List<C3884cn> A07;
    public boolean A08;
    public final SparseBooleanArray A09 = new SparseBooleanArray();
    public final AbstractC4192hy A0A;
    public final SF A0B;
    public final C3917dL A0C;
    public final US A0D;
    public final XH A0E;
    public final FH A0F;
    public final C3990eX A0G;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public F4(C3917dL c3917dL, List<C3884cn> list, AbstractC4192hy abstractC4192hy, US us, SF sf, C3990eX c3990eX, XH xh, InterfaceC3648Xn interfaceC3648Xn, String str, int i, int i2, int i3, int i4, FH fh, AbstractC3647Xm abstractC3647Xm) {
        this.A0C = c3917dL;
        this.A0D = us;
        this.A0B = sf;
        this.A0G = c3990eX;
        this.A0E = xh;
        this.A05 = interfaceC3648Xn;
        this.A0A = abstractC4192hy;
        this.A07 = list;
        this.A00 = i;
        this.A03 = i4;
        this.A06 = str;
        this.A01 = i3;
        this.A02 = i2;
        this.A0F = fh;
        this.A04 = abstractC3647Xm;
    }

    @Override // com.facebook.ads.redexgen.core.QC
    /* renamed from: A00 */
    public final C3171Ev A0F(ViewGroup viewGroup, int i) {
        return new C3171Ev(AbstractC3814bf.A00(new C3754ah(this.A0C, this.A0D, this.A05, this.A0A, null, this.A0G, this.A0E).A0R(this.A04).A0W(), this.A03, this.A06, this.A0F), this.A09, this.A0G, this.A00, this.A01, this.A02, this.A07.size(), this.A0C, this.A0A.A21());
    }

    @Override // com.facebook.ads.redexgen.core.QC
    /* renamed from: A01 */
    public final void A0K(C3171Ev c3171Ev, int i) {
        c3171Ev.A0q(this.A07.get(i), this.A0D, this.A0B, this.A0E, this.A06);
        if (!this.A08 && i == 0) {
            c3171Ev.AIV();
            this.A08 = true;
        }
    }

    @Override // com.facebook.ads.redexgen.core.QC
    public final int A0B() {
        return this.A07.size();
    }
}
