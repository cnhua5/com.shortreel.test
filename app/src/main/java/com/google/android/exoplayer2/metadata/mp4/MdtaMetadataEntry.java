package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final byte[] f10643O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f10644O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int f10645O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f10646oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MdtaMetadataEntry createFromParcel(Parcel parcel) {
            return new MdtaMetadataEntry(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MdtaMetadataEntry[] newArray(int i) {
            return new MdtaMetadataEntry[i];
        }
    }

    public /* synthetic */ MdtaMetadataEntry(Parcel parcel, oOooOoOooO oooooooooo) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MdtaMetadataEntry.class == obj.getClass()) {
            MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
            if (this.f10646oOOoooOOoo.equals(mdtaMetadataEntry.f10646oOOoooOOoo) && Arrays.equals(this.f10643O000oO000o, mdtaMetadataEntry.f10643O000oO000o) && this.f10644O00ooO00oo == mdtaMetadataEntry.f10644O00ooO00oo && this.f10645O0O0oO0O0o == mdtaMetadataEntry.f10645O0O0oO0O0o) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10646oOOoooOOoo.hashCode()) * 31) + Arrays.hashCode(this.f10643O000oO000o)) * 31) + this.f10644O00ooO00oo) * 31) + this.f10645O0O0oO0O0o;
    }

    public String toString() {
        return "mdta: key=" + this.f10646oOOoooOOoo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10646oOOoooOOoo);
        parcel.writeByteArray(this.f10643O000oO000o);
        parcel.writeInt(this.f10644O00ooO00oo);
        parcel.writeInt(this.f10645O0O0oO0O0o);
    }

    public MdtaMetadataEntry(String str, byte[] bArr, int i, int i2) {
        this.f10646oOOoooOOoo = str;
        this.f10643O000oO000o = bArr;
        this.f10644O00ooO00oo = i;
        this.f10645O0O0oO0O0o = i2;
    }

    public MdtaMetadataEntry(Parcel parcel) {
        this.f10646oOOoooOOoo = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10643O000oO000o = (byte[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createByteArray());
        this.f10644O00ooO00oo = parcel.readInt();
        this.f10645O0O0oO0O0o = parcel.readInt();
    }
}
