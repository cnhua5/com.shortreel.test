package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.scte35.SpliceNullCommand;

/* renamed from: com.facebook.ads.redexgen.X.Hw */
/* loaded from: assets/audience_network.dex */
public class C3249Hw implements Parcelable.Creator<SpliceNullCommand> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final SpliceNullCommand createFromParcel(Parcel parcel) {
        return new SpliceNullCommand();
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final SpliceNullCommand[] newArray(int i) {
        return new SpliceNullCommand[i];
    }
}
