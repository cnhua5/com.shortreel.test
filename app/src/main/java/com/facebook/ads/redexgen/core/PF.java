package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.androidx.support.v4.view.ViewPager$SavedState;

/* loaded from: assets/audience_network.dex */
public class PF implements Parcelable.ClassLoaderCreator<ViewPager$SavedState> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final ViewPager$SavedState createFromParcel(Parcel parcel) {
        return new ViewPager$SavedState(parcel, null);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    /* renamed from: A01 */
    public final ViewPager$SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new ViewPager$SavedState(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A02 */
    public final ViewPager$SavedState[] newArray(int i) {
        return new ViewPager$SavedState[i];
    }
}
