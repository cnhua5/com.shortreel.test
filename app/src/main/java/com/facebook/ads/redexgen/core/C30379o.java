package com.facebook.ads.redexgen.core;

import android.os.Bundle;

/* renamed from: com.facebook.ads.redexgen.X.9o */
/* loaded from: assets/audience_network.dex */
public final class C30379o extends AbstractC4572oU {
    public final boolean A00;
    public final boolean A01;
    public static final String A04 = AbstractC29064a.A0h(1);
    public static final String A03 = AbstractC29064a.A0h(2);
    public static final C1R<C30379o> A02 = new C1R() { // from class: com.facebook.ads.redexgen.X.oS
        @Override // com.facebook.ads.redexgen.core.C1R
        public final C1S A6X(Bundle bundle) {
            return C30379o.A00(bundle);
        }
    };

    public C30379o() {
        this.A01 = false;
        this.A00 = false;
    }

    public C30379o(boolean z) {
        this.A01 = true;
        this.A00 = z;
    }

    public static C30379o A00(Bundle bundle) {
        boolean rated = bundle.getInt(AbstractC4572oU.A02, -1) == 3;
        C3M.A07(rated);
        boolean rated2 = bundle.getBoolean(A04, false);
        if (rated2) {
            return new C30379o(bundle.getBoolean(A03, false));
        }
        return new C30379o();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C30379o)) {
            return false;
        }
        C30379o c30379o = (C30379o) obj;
        return this.A00 == c30379o.A00 && this.A01 == c30379o.A01;
    }

    public final int hashCode() {
        return BX.A00(Boolean.valueOf(this.A01), Boolean.valueOf(this.A00));
    }
}
