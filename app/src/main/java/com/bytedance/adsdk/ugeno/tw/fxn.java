package com.bytedance.adsdk.ugeno.tw;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public abstract class fxn implements Parcelable {
    private final Parcelable kg;
    public static final fxn fxn = new fxn() { // from class: com.bytedance.adsdk.ugeno.tw.fxn.1
    };
    public static final Parcelable.Creator<fxn> CREATOR = new Parcelable.ClassLoaderCreator<fxn>() { // from class: com.bytedance.adsdk.ugeno.tw.fxn.2
        @Override // android.os.Parcelable.Creator
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public fxn createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public fxn createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return fxn.fxn;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public fxn[] newArray(int i) {
            return new fxn[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Parcelable fxn() {
        return this.kg;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.kg, i);
    }

    private fxn() {
        this.kg = null;
    }

    public fxn(Parcelable parcelable) {
        if (parcelable != null) {
            this.kg = parcelable == fxn ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public fxn(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.kg = parcelable == null ? fxn : parcelable;
    }
}
