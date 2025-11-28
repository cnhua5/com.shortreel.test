package com.google.android.exoplayer2.offline;

import android.os.Parcel;
import android.os.Parcelable;
import com.thinkup.core.common.n.mo;

/* loaded from: classes4.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f11312O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f11313O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int f11314O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f11315oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.offline.StreamKey$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public StreamKey[] newArray(int i) {
            return new StreamKey[i];
        }
    }

    public StreamKey(int i, int i2, int i3) {
        this.f11315oOOoooOOoo = i;
        this.f11312O000oO000o = i2;
        this.f11313O00ooO00oo = i3;
        this.f11314O0O0oO0O0o = i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StreamKey.class == obj.getClass()) {
            StreamKey streamKey = (StreamKey) obj;
            if (this.f11315oOOoooOOoo == streamKey.f11315oOOoooOOoo && this.f11312O000oO000o == streamKey.f11312O000oO000o && this.f11313O00ooO00oo == streamKey.f11313O00ooO00oo) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f11315oOOoooOOoo * 31) + this.f11312O000oO000o) * 31) + this.f11313O00ooO00oo;
    }

    @Override // java.lang.Comparable
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(StreamKey streamKey) {
        int i = this.f11315oOOoooOOoo - streamKey.f11315oOOoooOOoo;
        if (i != 0) {
            return i;
        }
        int i2 = this.f11312O000oO000o - streamKey.f11312O000oO000o;
        return i2 == 0 ? this.f11313O00ooO00oo - streamKey.f11313O00ooO00oo : i2;
    }

    public String toString() {
        return this.f11315oOOoooOOoo + mo.on0 + this.f11312O000oO000o + mo.on0 + this.f11313O00ooO00oo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f11315oOOoooOOoo);
        parcel.writeInt(this.f11312O000oO000o);
        parcel.writeInt(this.f11313O00ooO00oo);
    }

    public StreamKey(Parcel parcel) {
        this.f11315oOOoooOOoo = parcel.readInt();
        this.f11312O000oO000o = parcel.readInt();
        int i = parcel.readInt();
        this.f11313O00ooO00oo = i;
        this.f11314O0O0oO0O0o = i;
    }
}
