package com.facebook.ads.redexgen.core;

import android.os.Bundle;

/* renamed from: com.facebook.ads.redexgen.X.oi */
/* loaded from: assets/audience_network.dex */
public final class C4585oi implements C1S {
    public final C4589om A00;

    @Deprecated
    public final C30409r A01;
    public final C4587ok A02;
    public final C2Q A03;

    @Deprecated
    public final C4586oj A04;
    public final C4583og A05;
    public final String A06;
    public static String[] A07 = {"wAM8vtdO0lmHfSdh0aX8JSKdnwpCp9D2", "", "J6SB4ddL0FfEeVIHYuGnUGetWM2QRdUO", "0HTq7SjPEUFdYYph8tikUta3pLjb69Rn", "wGA6vSFg01QHk42FD2L8p637KRkqAXcn", "9eG6h6QaFREs2gWO0", "Z5vutuZNVsi2rK7c87KXUNl8wBJYnGEL", "V2BGt2aUfGoyLxnwwGFsOMeTNor3H3xe"};
    public static final C4585oi A09 = new C2I().A05();
    public static final C1R<C4585oi> A08 = new C1R() { // from class: com.facebook.ads.redexgen.X.oo
        @Override // com.facebook.ads.redexgen.core.C1R
        public final C1S A6X(Bundle bundle) {
            return C4585oi.A00(bundle);
        }
    };

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C4585oi A00(Bundle bundle) {
        String str = (String) C3M.A01(bundle.getString(A02(0), ""));
        Bundle bundle2 = bundle.getBundle(A02(1));
        C4587ok c4587ok = bundle2 == null ? C4587ok.A07 : (C4587ok) C4587ok.A06.A6X(bundle2);
        Bundle bundle3 = bundle.getBundle(A02(2));
        C4583og c4583og = bundle3 == null ? C4583og.A0Z : (C4583og) C4583og.A0Y.A6X(bundle3);
        Bundle bundle4 = bundle.getBundle(A02(3));
        return new C4585oi(str, bundle4 == null ? C30409r.A00 : (C30409r) C4589om.A05.A6X(bundle4), null, c4587ok, c4583og);
    }

    public C4585oi(String str, C30409r c30409r, C4586oj c4586oj, C4587ok c4587ok, C4583og c4583og) {
        this.A06 = str;
        this.A03 = c4586oj;
        this.A04 = c4586oj;
        this.A02 = c4587ok;
        this.A05 = c4583og;
        this.A00 = c30409r;
        this.A01 = c30409r;
    }

    public /* synthetic */ C4585oi(String str, C30409r c30409r, C4586oj c4586oj, C4587ok c4587ok, C4583og c4583og, C2F c2f) {
        this(str, c30409r, c4586oj, c4587ok, c4583og);
    }

    public static String A02(int i) {
        return Integer.toString(i, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4585oi)) {
            return false;
        }
        C4585oi c4585oi = (C4585oi) obj;
        if (AbstractC29064a.A1E(this.A06, c4585oi.A06)) {
            C4589om c4589om = this.A00;
            C4589om c4589om2 = c4585oi.A00;
            String[] strArr = A07;
            if (strArr[7].charAt(22) != strArr[2].charAt(22)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[7] = "WE1TlvFnuMEFfhCqOSZQGPel0cAOxnij";
            strArr2[2] = "QIjSvgjDyRqWUwkha5pDZVewjWBdao8T";
            if (c4589om.equals(c4589om2) && AbstractC29064a.A1E(this.A03, c4585oi.A03) && AbstractC29064a.A1E(this.A02, c4585oi.A02) && AbstractC29064a.A1E(this.A05, c4585oi.A05)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A06.hashCode();
        int i = result * 31;
        int result2 = this.A03 != null ? this.A03.hashCode() : 0;
        int iHashCode = (((i + result2) * 31) + this.A02.hashCode()) * 31;
        C4589om c4589om = this.A00;
        String[] strArr = A07;
        String str = strArr[4];
        String str2 = strArr[3];
        int iCharAt = str.charAt(31);
        int result3 = str2.charAt(31);
        if (iCharAt != result3) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[7] = "oKnJE1KY80M0C2djBAWfSHeSjkObNKTB";
        strArr2[2] = "bdrBBUaZbF1SVnsIGw0ZL6eMFfyDgZAn";
        int result4 = c4589om.hashCode();
        return ((iHashCode + result4) * 31) + this.A05.hashCode();
    }
}
