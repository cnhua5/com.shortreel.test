package com.facebook.ads.redexgen.core;

/* loaded from: assets/audience_network.dex */
public final class E0 implements Comparable<E0> {
    public final boolean A00;
    public final boolean A01;

    public E0(C4594or c4594or, int i) {
        this.A00 = (c4594or.A0H & 1) != 0;
        this.A01 = AnonymousClass92.A0S(i, false);
    }

    @Override // java.lang.Comparable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(E0 e0) {
        return AbstractC4425m4.A01().A09(this.A01, e0.A01).A09(this.A00, e0.A00).A05();
    }
}
