package com.facebook.ads.redexgen.core;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class LE extends QC<FD> {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC3648Xn A03;
    public C3990eX A04;
    public String A05;
    public List<C3884cn> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC4192hy A08;
    public final SF A09;
    public final C3917dL A0A;
    public final US A0B;
    public final C3460Qc A0C;
    public final XH A0D;
    public final C29505s A0E;
    public final C3120Cw A0F;

    public LE(C3917dL c3917dL, List<C3884cn> list, AbstractC4192hy abstractC4192hy, US us, C3460Qc c3460Qc, InterfaceC3648Xn interfaceC3648Xn, String str, C29505s c29505s, C3120Cw c3120Cw) {
        this.A0A = c3917dL;
        this.A0B = us;
        this.A0C = c3460Qc;
        this.A09 = c3460Qc.A11();
        this.A04 = c3460Qc.A1B();
        this.A0D = c3460Qc.A1A();
        this.A03 = interfaceC3648Xn;
        this.A08 = abstractC4192hy;
        this.A06 = list;
        this.A05 = str;
        this.A0E = c29505s;
        this.A0F = c3120Cw;
    }

    @Override // com.facebook.ads.redexgen.core.QC
    /* renamed from: A00 */
    public final FD A0F(ViewGroup viewGroup, int i) {
        return new FD(AbstractC3718a6.A00(new C3754ah(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0T(this.A0F).A0O(this.A0C).A0W(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A, this.A08.A21());
    }

    @Override // com.facebook.ads.redexgen.core.QC
    /* renamed from: A01 */
    public final void A0K(FD fd, int i) {
        C3884cn c3884cn = this.A06.get(i);
        fd.A0q(this.A04);
        fd.A0p(c3884cn, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.core.QC
    public final int A0B() {
        return this.A06.size();
    }

    public final void A0O(int i, int i2, int i3) {
        boolean needsUpdate = i != this.A00;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        if (needsUpdate) {
            A0G();
        }
    }

    public final void A0P(C3990eX c3990eX) {
        this.A04 = c3990eX;
    }
}
