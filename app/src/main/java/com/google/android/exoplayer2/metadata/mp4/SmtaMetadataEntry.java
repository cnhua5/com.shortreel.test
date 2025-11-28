package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.primitives.oOoOoOoO;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* loaded from: classes4.dex */
public final class SmtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<SmtaMetadataEntry> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f10657O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final float f10658oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SmtaMetadataEntry createFromParcel(Parcel parcel) {
            return new SmtaMetadataEntry(parcel, (oOooOoOooO) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SmtaMetadataEntry[] newArray(int i) {
            return new SmtaMetadataEntry[i];
        }
    }

    public /* synthetic */ SmtaMetadataEntry(Parcel parcel, oOooOoOooO oooooooooo) {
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
        if (obj != null && SmtaMetadataEntry.class == obj.getClass()) {
            SmtaMetadataEntry smtaMetadataEntry = (SmtaMetadataEntry) obj;
            if (this.f10658oOOoooOOoo == smtaMetadataEntry.f10658oOOoooOOoo && this.f10657O000oO000o == smtaMetadataEntry.f10657O000oO000o) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + oOoOoOoO.m11198oOooOoOooO(this.f10658oOOoooOOoo)) * 31) + this.f10657O000oO000o;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f10658oOOoooOOoo + ", svcTemporalLayerCount=" + this.f10657O000oO000o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f10658oOOoooOOoo);
        parcel.writeInt(this.f10657O000oO000o);
    }

    public SmtaMetadataEntry(float f, int i) {
        this.f10658oOOoooOOoo = f;
        this.f10657O000oO000o = i;
    }

    public SmtaMetadataEntry(Parcel parcel) {
        this.f10658oOOoooOOoo = parcel.readFloat();
        this.f10657O000oO000o = parcel.readInt();
    }
}
