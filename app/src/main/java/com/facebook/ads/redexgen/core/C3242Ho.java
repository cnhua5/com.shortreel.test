package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.mp4.SlowMotionData;

/* renamed from: com.facebook.ads.redexgen.X.Ho */
/* loaded from: assets/audience_network.dex */
public class C3242Ho implements Parcelable.Creator<SlowMotionData.Segment> {
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final SlowMotionData.Segment createFromParcel(Parcel parcel) {
        return new SlowMotionData.Segment(parcel.readLong(), parcel.readLong(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final SlowMotionData.Segment[] newArray(int i) {
        return new SlowMotionData.Segment[i];
    }
}
