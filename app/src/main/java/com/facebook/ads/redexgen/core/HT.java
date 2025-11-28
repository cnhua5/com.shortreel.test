package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.icy.IcyHeaders;

/* loaded from: assets/audience_network.dex */
public class HT implements Parcelable.Creator<IcyHeaders> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final IcyHeaders createFromParcel(Parcel parcel) {
        return new IcyHeaders(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final IcyHeaders[] newArray(int i) {
        return new IcyHeaders[i];
    }
}
