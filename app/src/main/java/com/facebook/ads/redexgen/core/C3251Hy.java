package com.facebook.ads.redexgen.core;

import android.os.Parcel;

/* renamed from: com.facebook.ads.redexgen.X.Hy */
/* loaded from: assets/audience_network.dex */
public final class C3251Hy {
    public final int A00;
    public final long A01;

    public C3251Hy(int i, long j) {
        this.A00 = i;
        this.A01 = j;
    }

    public /* synthetic */ C3251Hy(int i, long j, C3250Hx c3250Hx) {
        this(i, j);
    }

    public static C3251Hy A00(Parcel parcel) {
        return new C3251Hy(parcel.readInt(), parcel.readLong());
    }

    public void A02(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A01);
    }
}
