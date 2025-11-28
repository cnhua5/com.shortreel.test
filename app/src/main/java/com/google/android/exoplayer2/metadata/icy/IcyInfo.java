package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C4870oO00ooO00o;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10601O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f10602O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final byte[] f10603oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.metadata.icy.IcyInfo$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IcyInfo createFromParcel(Parcel parcel) {
            return new IcyInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IcyInfo[] newArray(int i) {
            return new IcyInfo[i];
        }
    }

    public IcyInfo(byte[] bArr, String str, String str2) {
        this.f10603oOOoooOOoo = bArr;
        this.f10601O000oO000o = str;
        this.f10602O00ooO00oo = str2;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo8879O0Oo0O0Oo0(C4870oO00ooO00o.C4871oOooooOooo c4871oOooooOooo) {
        String str = this.f10601O000oO000o;
        if (str != null) {
            c4871oOooooOooo.m9411o0o0o0o0(str);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f10603oOOoooOOoo, ((IcyInfo) obj).f10603oOOoooOOoo);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f10603oOOoooOOoo);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f10601O000oO000o, this.f10602O00ooO00oo, Integer.valueOf(this.f10603oOOoooOOoo.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.f10603oOOoooOOoo);
        parcel.writeString(this.f10601O000oO000o);
        parcel.writeString(this.f10602O00ooO00oo);
    }

    public IcyInfo(Parcel parcel) {
        this.f10603oOOoooOOoo = (byte[]) AbstractC6466oOooOoOooO.m17693O000oO000o(parcel.createByteArray());
        this.f10601O000oO000o = parcel.readString();
        this.f10602O00ooO00oo = parcel.readString();
    }
}
