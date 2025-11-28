package com.facebook.ads.redexgen.core;

import android.os.Bundle;

/* renamed from: com.facebook.ads.redexgen.X.9s */
/* loaded from: assets/audience_network.dex */
public final class C30419s extends AbstractC4572oU {
    public final boolean A00;
    public final boolean A01;
    public static final String A04 = AbstractC29064a.A0h(1);
    public static final String A03 = AbstractC29064a.A0h(2);
    public static final C1R<C30419s> A02 = new C1R() { // from class: com.facebook.ads.redexgen.X.op
        @Override // com.facebook.ads.redexgen.core.C1R
        public final C1S A6X(Bundle bundle) {
            return C30419s.A00(bundle);
        }
    };

    public C30419s() {
        this.A01 = false;
        this.A00 = false;
    }

    public C30419s(boolean z) {
        this.A01 = true;
        this.A00 = z;
    }

    public static C30419s A00(Bundle bundle) {
        boolean isRated = bundle.getInt(AbstractC4572oU.A02, -1) == 0;
        C3M.A07(isRated);
        boolean isRated2 = bundle.getBoolean(A04, false);
        if (isRated2) {
            return new C30419s(bundle.getBoolean(A03, false));
        }
        return new C30419s();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C30419s)) {
            return false;
        }
        C30419s c30419s = (C30419s) obj;
        return this.A00 == c30419s.A00 && this.A01 == c30419s.A01;
    }

    public final int hashCode() {
        return BX.A00(Boolean.valueOf(this.A01), Boolean.valueOf(this.A00));
    }
}
