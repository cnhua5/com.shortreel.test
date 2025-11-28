package com.tencent.mmkv;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class ParcelableMMKV implements Parcelable {
    public static final Parcelable.Creator<ParcelableMMKV> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š */
    public int f15079O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public int f15080O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public String f15081O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş */
    public final String f15082oOOoooOOoo;

    /* renamed from: com.tencent.mmkv.ParcelableMMKV$oOooOęoOooOၑę */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę */
        public ParcelableMMKV createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            Parcelable.Creator creator = ParcelFileDescriptor.CREATOR;
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) creator.createFromParcel(parcel);
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) creator.createFromParcel(parcel);
            String string2 = parcel.readString();
            if (parcelFileDescriptor == null || parcelFileDescriptor2 == null) {
                return null;
            }
            return new ParcelableMMKV(string, parcelFileDescriptor.detachFd(), parcelFileDescriptor2.detachFd(), string2, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ */
        public ParcelableMMKV[] newArray(int i) {
            return new ParcelableMMKV[i];
        }
    }

    public /* synthetic */ ParcelableMMKV(String str, int i, int i2, String str2, oOooOoOooO oooooooooo) {
        this(str, i, i2, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 1;
    }

    /* renamed from: oOooOęoOooOၑę */
    public MMKV m13297oOooOoOooO() {
        int i;
        int i2 = this.f15079O000oO000o;
        if (i2 < 0 || (i = this.f15080O00ooO00oo) < 0) {
            return null;
        }
        return MMKV.m13273Oo0OOOo0OO(this.f15082oOOoooOOoo, i2, i, this.f15081O0O0oO0O0o);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) throws IOException {
        try {
            parcel.writeString(this.f15082oOOoooOOoo);
            ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(this.f15079O000oO000o);
            ParcelFileDescriptor parcelFileDescriptorFromFd2 = ParcelFileDescriptor.fromFd(this.f15080O00ooO00oo);
            int i2 = i | 1;
            parcelFileDescriptorFromFd.writeToParcel(parcel, i2);
            parcelFileDescriptorFromFd2.writeToParcel(parcel, i2);
            String str = this.f15081O0O0oO0O0o;
            if (str != null) {
                parcel.writeString(str);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ParcelableMMKV(MMKV mmkv) {
        this.f15079O000oO000o = -1;
        this.f15080O00ooO00oo = -1;
        this.f15081O0O0oO0O0o = null;
        this.f15082oOOoooOOoo = mmkv.mmapID();
        this.f15079O000oO000o = mmkv.ashmemFD();
        this.f15080O00ooO00oo = mmkv.ashmemMetaFD();
        this.f15081O0O0oO0O0o = mmkv.cryptKey();
    }

    public ParcelableMMKV(String str, int i, int i2, String str2) {
        this.f15082oOOoooOOoo = str;
        this.f15079O000oO000o = i;
        this.f15080O00ooO00oo = i2;
        this.f15081O0O0oO0O0o = str2;
    }
}
