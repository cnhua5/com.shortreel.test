package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.InternalFrame;

/* renamed from: com.facebook.ads.redexgen.X.He */
/* loaded from: assets/audience_network.dex */
public class C3232He implements Parcelable.Creator<InternalFrame> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final InternalFrame createFromParcel(Parcel parcel) {
        return new InternalFrame(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final InternalFrame[] newArray(int i) {
        return new InternalFrame[i];
    }
}
