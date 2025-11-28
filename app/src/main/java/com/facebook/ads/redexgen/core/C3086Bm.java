package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.exoplayer.scheduler.Requirements;

/* renamed from: com.facebook.ads.redexgen.X.Bm */
/* loaded from: assets/audience_network.dex */
public class C3086Bm implements Parcelable.Creator<Requirements> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final Requirements createFromParcel(Parcel parcel) {
        return new Requirements(parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final Requirements[] newArray(int i) {
        return new Requirements[i];
    }
}
