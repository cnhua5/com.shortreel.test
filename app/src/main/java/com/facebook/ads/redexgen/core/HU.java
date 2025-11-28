package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.icy.IcyInfo;

/* loaded from: assets/audience_network.dex */
public class HU implements Parcelable.Creator<IcyInfo> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final IcyInfo createFromParcel(Parcel parcel) {
        return new IcyInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final IcyInfo[] newArray(int i) {
        return new IcyInfo[i];
    }
}
