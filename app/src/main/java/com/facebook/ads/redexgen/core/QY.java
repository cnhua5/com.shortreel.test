package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$SavedState;

/* loaded from: assets/audience_network.dex */
public class QY implements Parcelable.ClassLoaderCreator<RecyclerView$SavedState> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final RecyclerView$SavedState createFromParcel(Parcel parcel) {
        return new RecyclerView$SavedState(parcel, null);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    /* renamed from: A01 */
    public final RecyclerView$SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new RecyclerView$SavedState(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A02 */
    public final RecyclerView$SavedState[] newArray(int i) {
        return new RecyclerView$SavedState[i];
    }
}
