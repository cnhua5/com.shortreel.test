package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.emsg.EventMessage;

/* loaded from: assets/audience_network.dex */
public class HN implements Parcelable.Creator<EventMessage> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final EventMessage createFromParcel(Parcel parcel) {
        return new EventMessage(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final EventMessage[] newArray(int i) {
        return new EventMessage[i];
    }
}
