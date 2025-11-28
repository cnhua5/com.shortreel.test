package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.MlltFrame;

/* renamed from: com.facebook.ads.redexgen.X.Hf */
/* loaded from: assets/audience_network.dex */
public class C3233Hf implements Parcelable.Creator<MlltFrame> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final MlltFrame createFromParcel(Parcel parcel) {
        return new MlltFrame(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final MlltFrame[] newArray(int i) {
        return new MlltFrame[i];
    }
}
