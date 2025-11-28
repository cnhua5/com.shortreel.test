package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.GeobFrame;

/* renamed from: com.facebook.ads.redexgen.X.Hb */
/* loaded from: assets/audience_network.dex */
public class C3229Hb implements Parcelable.Creator<GeobFrame> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final GeobFrame createFromParcel(Parcel parcel) {
        return new GeobFrame(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final GeobFrame[] newArray(int i) {
        return new GeobFrame[i];
    }
}
