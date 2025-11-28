package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.UrlLinkFrame;

/* renamed from: com.facebook.ads.redexgen.X.Hi */
/* loaded from: assets/audience_network.dex */
public class C3236Hi implements Parcelable.Creator<UrlLinkFrame> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final UrlLinkFrame createFromParcel(Parcel parcel) {
        return new UrlLinkFrame(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final UrlLinkFrame[] newArray(int i) {
        return new UrlLinkFrame[i];
    }
}
