package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.mp4.SlowMotionData;
import java.util.ArrayList;

/* renamed from: com.facebook.ads.redexgen.X.Hm */
/* loaded from: assets/audience_network.dex */
public class C3240Hm implements Parcelable.Creator<SlowMotionData> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final SlowMotionData createFromParcel(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, SlowMotionData.Segment.class.getClassLoader());
        return new SlowMotionData(arrayList);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final SlowMotionData[] newArray(int i) {
        return new SlowMotionData[i];
    }
}
