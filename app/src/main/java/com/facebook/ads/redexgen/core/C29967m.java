package com.facebook.ads.redexgen.core;

import android.media.metrics.LogSessionId;
import java.util.Objects;

/* renamed from: com.facebook.ads.redexgen.X.7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C29967m {
    public static final C29967m A03;
    public final String A00;
    public final C29957l A01;
    public final Object A02;

    static {
        C29967m c29967m;
        if (AbstractC29064a.A02 < 31) {
            c29967m = new C29967m("");
        } else {
            c29967m = new C29967m(C29957l.A01, "");
        }
        A03 = c29967m;
    }

    public C29967m(C29957l c29957l, String str) {
        this.A01 = c29957l;
        this.A00 = str;
        this.A02 = new Object();
    }

    public C29967m(String str) {
        C3M.A08(AbstractC29064a.A02 < 31);
        this.A00 = str;
        this.A01 = null;
        this.A02 = new Object();
    }

    public final LogSessionId A00() {
        return ((C29957l) C3M.A01(this.A01)).A00;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C29967m)) {
            return false;
        }
        C29967m c29967m = (C29967m) obj;
        if (Objects.equals(this.A00, c29967m.A00) && Objects.equals(this.A01, c29967m.A01) && Objects.equals(this.A02, c29967m.A02)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.A00, this.A01, this.A02);
    }
}
