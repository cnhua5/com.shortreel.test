package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.flac.PictureFrame;

/* loaded from: assets/audience_network.dex */
public class HQ implements Parcelable.Creator<PictureFrame> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final PictureFrame createFromParcel(Parcel parcel) {
        return new PictureFrame(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final PictureFrame[] newArray(int i) {
        return new PictureFrame[i];
    }
}
